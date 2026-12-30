package com.ductlmse.microservices.core.product;


import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
public abstract class MongoDbTestBase {

    @Container
    @ServiceConnection
    protected static MongoDBContainer database = new MongoDBContainer("mongo:8.0.5");

}
