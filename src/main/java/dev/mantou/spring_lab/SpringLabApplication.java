package dev.mantou.spring_lab;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class SpringLabApplication {

  public static void main(String[] args) {
    SpringApplication.run(SpringLabApplication.class, args);
  }
}
