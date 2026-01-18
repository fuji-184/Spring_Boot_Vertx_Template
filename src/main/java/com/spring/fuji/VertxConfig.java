package com.spring.fuji;

import io.vertx.core.Vertx;
import io.vertx.core.VertxOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class VertxConfig {

    @Bean
    Vertx vertx() {
        VertxOptions options = new VertxOptions()
          .setEventLoopPoolSize(8)
          .setPreferNativeTransport(true)
          .setDisableTCCL(true);
        return Vertx.vertx(options);
    }
}
