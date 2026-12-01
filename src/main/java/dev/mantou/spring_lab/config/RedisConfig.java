package dev.mantou.spring_lab.config;

import dev.mantou.spring_lab.dto.response.UserResponse;
import java.time.Duration;
import java.util.Map;
import org.springframework.cache.annotation.CachingConfigurer;
import org.springframework.cache.interceptor.CacheErrorHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;

@Configuration
public class RedisConfig implements CachingConfigurer {

  private final RedisCacheErrorHandler errorHandler;

  public RedisConfig(RedisCacheErrorHandler errorHandler) {
    this.errorHandler = errorHandler;
  }

  @Override
  public CacheErrorHandler errorHandler() {
    return errorHandler;
  }

  @Bean
  public RedisCacheManager cacheManager(
    RedisConnectionFactory connectionFactory
  ) {
    RedisCacheConfiguration usersConfig =
      RedisCacheConfiguration.defaultCacheConfig()
        .entryTtl(Duration.ofMinutes(10))
        .serializeValuesWith(
          RedisSerializationContext.SerializationPair.fromSerializer(
            new JacksonJsonRedisSerializer<>(UserResponse.class)
          )
        );

    return RedisCacheManager.builder(connectionFactory)
      .withInitialCacheConfigurations(Map.of("users", usersConfig))
      .build();
  }
}
