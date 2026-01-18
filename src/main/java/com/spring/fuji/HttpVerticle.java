package com.spring.fuji;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.http.HttpServer;
import io.vertx.core.Promise;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.core.http.HttpHeaders;

import com.spring.fuji.model.*;

import java.util.List;
import java.util.ArrayList;

public class HttpVerticle extends AbstractVerticle {

    private HttpServer server;

    @Override
    public void start(Promise<Void> startPromise) {
    vertx.createHttpServer()
        .requestHandler(req -> {

        HttpServerResponse resp = req.response();

        ArrayList<Product> products = new ArrayList<>(10);

        for (int i = 0; i < 10; i++) {
            double price = i * 1000.0;
            products.add(
                new Product(
                    i,
                    "product_" + i,
                    price
                )
            );
        }

            resp.putHeader("content-type", "application/json")
              .end(Product.toJson(products));

            })
        .listen(8080)
        .onSuccess(s -> {
            server = s;
            startPromise.complete();
        })
        .onFailure(startPromise::fail);
    }


    @Override
    public void stop() {
        if (server != null) server.close();
    }
}
