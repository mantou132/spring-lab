# Spring Lab

一个用于实践 Java 后端开发、Spring Boot 应用运维与生产环境故障诊断的工程项目。

项目从一个 Spring Boot REST API 服务开始，逐步完善数据库、缓存、容器化部署、运行监控、故障模拟和自动化运维能力。

目标不仅是实现业务功能，还要覆盖服务从开发、部署、运行到监控和故障排查的完整生命周期。

## 项目目标

- **Java 后端开发**：掌握 Spring Boot、Spring Data JPA、事务、缓存、数据验证和异常处理。
- **服务部署与运维**：实践 Docker、Docker Compose、服务依赖管理、健康检查和数据持久化。
- **可观测性建设**：建立应用指标、JVM 指标、结构化日志和运行状态监控。
- **故障诊断**：通过 JVM 诊断工具、GC 日志、Heap Dump 和线程栈分析定位运行问题。
- **自动化运维**：使用 Python 编写服务检查、数据备份和运行状态检测脚本。

## 技术栈

| 类别 | 技术 |
| --- | --- |
| 语言 | Java |
| 后端框架 | Spring Boot |
| 数据访问 | Spring Data JPA、Hibernate |
| 数据库 | PostgreSQL |
| 缓存 | Redis |
| 构建工具 | Maven |
| 容器化 | Docker、Docker Compose |
| JVM 诊断 | jcmd、jstat、JVM GC Logs、Heap Dump、Eclipse MAT |
| 监控计划 | Spring Boot Actuator、Prometheus、Grafana |
| 自动化计划 | Python |

## 系统架构

```text
                 Client
                    |
                    v
              Spring Boot
                    |
          +---------+---------+
          |         |         |
          v         v         v
      PostgreSQL  Redis    Actuator
                              |
                              v
                         Prometheus
                              |
                              v
                           Grafana

          Docker Compose
          管理应用及依赖服务
```

## 已实现功能

### Spring Boot API

- RESTful API 设计
- Controller、Service、Repository 分层
- JPA Entity 与 DTO 分离
- Bean Validation 请求参数校验
- 全局异常处理
- 数据库唯一约束与业务层重复数据检查
- 基于游标的分页查询
- CRUD 接口

### 数据库与缓存

- PostgreSQL 数据库集成
- Spring Data JPA 数据访问
- Redis 缓存集成
- `@Cacheable` 缓存查询结果
- `@CacheEvict` 在数据更新和删除时清理缓存
- 数据库事务管理

### Docker 部署

- 使用 Dockerfile 构建 Spring Boot 镜像
- 使用 Docker Compose 编排应用、PostgreSQL 和 Redis
- 配置容器健康检查与服务启动依赖
- 使用环境变量管理部署配置
- 使用 Docker Named Volume 持久化 PostgreSQL 数据
- 验证容器重建后的数据持久性

### JVM 诊断与排障实践

- 使用 `jcmd` 查看 JVM Heap 信息和运行参数
- 使用 `jcmd Thread.print` 分析线程状态
- 使用 Eclipse MAT 分析 Heap Dump
- 理解 Shallow Heap、Retained Heap 和 Dominator Tree
- 配置 JVM GC 日志
- 分析 G1 GC Full GC 过程、内存回收情况和暂停时间

## 后续建设计划

### 1. 应用可观测性

- [ ] 集成 Spring Boot Actuator
- [ ] 暴露健康检查和应用运行指标
- [ ] 采集 JVM Heap、GC、线程等指标
- [ ] 采集 HTTP 请求量、响应时间和错误率
- [ ] 采集 HikariCP 数据库连接池指标
- [ ] 集成 Prometheus 进行指标采集
- [ ] 使用 Grafana 建立监控面板

### 2. 日志与问题追踪

- [ ] 统一应用日志格式
- [ ] 引入结构化日志
- [ ] 为 HTTP 请求生成和传递 Request ID
- [ ] 记录关键业务操作和异常上下文
- [ ] 建立常见问题的日志检索与分析方法

### 3. 生产环境配置与可靠性

- [ ] 区分开发环境和生产环境配置
- [ ] 使用 Flyway 管理数据库 Schema 迁移
- [ ] 完善数据库连接池配置
- [ ] 配置合理的连接超时和请求超时
- [ ] 完善应用与依赖服务的健康检查
- [ ] 编写自动化测试

### 4. 故障模拟与诊断

通过主动制造故障，验证监控、日志和诊断工具的有效性。

| 故障场景 | 诊断与处理方向 |
| --- | --- |
| CPU 使用率过高 | 线程分析、热点代码定位 |
| JVM 内存持续增长 | Heap Dump、MAT、GC Roots |
| GC 频繁 | GC 日志、对象分配与回收分析 |
| 数据库连接池耗尽 | HikariCP 指标、连接等待与超时 |
| Redis 不可用 | 依赖服务检查、异常处理与恢复 |
| PostgreSQL 不可用 | 数据库连接、健康检查与服务恢复 |
| API 响应变慢 | HTTP 指标、慢 SQL、线程与调用链分析 |

每个故障场景都保留独立的排障记录，包括：

1. 故障现象
2. 监控指标与日志
3. 排查过程
4. 根因分析
5. 修复方案
6. 修复后的验证结果

### 5. Python 自动化运维

- [ ] HTTP 服务健康检查
- [ ] Docker 容器状态检查
- [ ] 磁盘空间与系统资源检查
- [ ] PostgreSQL 自动备份
- [ ] 数据备份恢复验证
- [ ] 运行状态报告生成

## 项目目录规划

```text
spring-lab/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
├── deploy/
│   └── prometheus/
├── scripts/
│   └── python/
├── docs/
│   ├── architecture.md
│   ├── deployment.md
│   ├── troubleshooting.md
│   └── incidents/
├── Dockerfile
├── compose.yaml
├── .env.example
└── README.md
```

## 项目实践原则

- 尽量使用真实工程场景，而不是单纯堆砌技术示例。
- 优先保证服务可运行、可观

## Redis Cache

The application uses Redis with Spring Cache to cache user data.

### Cache Strategy

- **Read:** Cache Aside. Read from Redis first; on cache miss, load from PostgreSQL and populate Redis.
- **Write:** Update PostgreSQL and evict the corresponding cache entry.
- **TTL:** User cache entries expire after 10 minutes.
- **Fallback:** Redis failures should not prevent normal database-backed reads and writes where possible.

### Cache Consistency

PostgreSQL is the source of truth. Redis is a disposable cache.

Cache invalidation can fail independently of a database transaction. In that case, stale data may remain available until the cache entry expires.

TTL limits the lifetime of stale entries, but does not guarantee immediate consistency.

For systems requiring stronger consistency guarantees, consider reliable asynchronous invalidation using a message queue, Transactional Outbox, or CDC.
