package dev.mantou.spring_lab.config;

import dev.mantou.spring_lab.dto.response.UserResponse;
import java.util.Map;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;

@Configuration
public class RedisConfig {

  @Bean
  public RedisCacheManager cacheManager(
    RedisConnectionFactory connectionFactory
  ) {
    RedisCacheConfiguration usersConfig =
      RedisCacheConfiguration.defaultCacheConfig().serializeValuesWith(
        RedisSerializationContext.SerializationPair.fromSerializer(
          new JacksonJsonRedisSerializer<>(UserResponse.class)
        )
      );

    return RedisCacheManager.builder(connectionFactory)
      .withInitialCacheConfigurations(Map.of("users", usersConfig))
      .build();
  }
}
