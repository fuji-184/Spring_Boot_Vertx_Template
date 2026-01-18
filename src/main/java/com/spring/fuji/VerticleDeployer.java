package com.spring.fuji;

import io.vertx.core.Vertx;
import io.vertx.core.DeploymentOptions;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class VerticleDeployer {

    private final Vertx vertx;

    public VerticleDeployer(Vertx vertx) {
        this.vertx = vertx;
    }

    @PostConstruct
    void deploy() {
        vertx.deployVerticle(
            HttpVerticle.class.getName(),
            new DeploymentOptions().setInstances(8)
        );
    }
}
