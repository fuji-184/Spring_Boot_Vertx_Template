package com.spring.fuji.model;

import com.julienviet.jsonsergen.Backend;
import com.julienviet.jsonsergen.JsonSerGen;
import io.vertx.codegen.annotations.DataObject;
import io.vertx.core.buffer.Buffer;

import java.util.ArrayList;

  @DataObject
  @JsonSerGen(backends = Backend.DSL_JSON)
  public final class Product {
    private final int id;
    private final String name;
    private final double price;

    public Product(int id, String name, double price){
        this.id = id;
      this.name = name;
        this.price  = price;
    }

public int getId() { return id; }

public String getName() { return name; }

public double getPrice() { return price; }

    public Buffer toJson(){
      return ProductJsonSerializer.toJsonBuffer(this);
    }

 public static Buffer toJson(ArrayList<Product> products) {
    return ProductJsonSerializer.toJsonBuffer(products);
  }
  }

