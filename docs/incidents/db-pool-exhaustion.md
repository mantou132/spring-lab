# Database Connection Pool Exhaustion

## 1. 故障描述

模拟 Spring Boot 应用在并发请求下，数据库连接池容量不足，导致请求等待数据库连接并最终超时。

## 2. 实验环境

- Spring Boot
- PostgreSQL
- HikariCP
- Spring Boot Actuator
- Docker Compose

连接池配置：

```properties
spring.datasource.hikari.maximum-pool-size=2
spring.datasource.hikari.connection-timeout=3000
```

测试接口在事务中执行数据库查询，并持有连接 10 秒。

## 3. 故障模拟

同时发送 5 个 HTTP 请求：

```bash
for i in {1..5}; do
  curl -s -w '\nHTTP %{http_code} | %{time_total}s\n' \
    http://localhost:8080/api/users/pool-test &
done
wait
```

预期现象：

- 2 个请求获取数据库连接。
- 其他请求等待连接释放。
- 等待超过 3 秒后，连接获取超时。
- 部分请求失败。

## 4. 监控与诊断

通过 Actuator 观察连接池指标：

```bash
curl http://localhost:8080/actuator/metrics/hikaricp.connections.active

curl http://localhost:8080/actuator/metrics/hikaricp.connections.pending

curl http://localhost:8080/actuator/metrics/hikaricp.connections.timeout

curl http://localhost:8080/actuator/metrics/hikaricp.connections.acquire
```

实验观测结果：

| 指标 | 结果 | 含义 |
|---|---:|---|
| `hikaricp.connections.timeout` | 9 | 累计连接获取超时次数 |
| `hikaricp.connections.acquire` COUNT | 15 | 连接获取计时记录次数 |
| `hikaricp.connections.acquire` TOTAL_TIME | 27.051s | 累计获取连接耗时 |
| `hikaricp.connections.acquire` MAX | 3.005s | 最大连接获取耗时 |

连接获取最大耗时约为 3 秒，与配置的 3000ms 超时时间吻合。

## 5. 根因分析

连接池最大连接数为 2，而并发请求数为 5。

两个请求获取连接后，事务持续占用连接。其他请求无法立即获取连接，只能等待。

超过连接获取超时时间后，HikariCP 抛出连接获取超时异常。

根本原因是连接池容量与连接持有时间无法满足当前并发请求需求。

## 6. 修复方案

恢复连接池配置：

```properties
spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.connection-timeout=3000
```

重新启动应用，再次执行相同的并发请求。

验证结果：

- 5 个请求成功。
- 没有发生本次连接池容量不足导致的获取超时。
- `active` 没有超过连接池上限。
- `pending` 没有持续等待。

## 7. 生产环境排查思路

当 API 请求变慢或出现数据库连接获取超时时：

1. 查看 HikariCP active、idle、pending。
2. 查看连接池最大连接数。
3. 查看连接获取耗时和超时次数。
4. 检查是否存在长事务、慢 SQL 或连接未及时释放。
5. 结合线程栈分析等待数据库连接的业务线程。
6. 根据实际数据库承载能力调整连接池，而不是盲目增大连接数。

## 8. 相关知识

- HikariCP Connection Pool
- Spring Transaction
- JDBC Connection Lifecycle
- Tomcat Thread Pool
- Spring Boot Actuator
- Micrometer Metrics
