package com.ductlmse.microservices.core.product;


import org.junit.jupiter.api.Test;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
public abstract class MongoDbTestBase {

    @Container
    @ServiceConnection
    private static MongoDBContainer database = new MongoDBContainer("mongo:8.0.5");


    @Test
    void shouldStart() {
        System.out.println(database.getReplicaSetUrl());
    }

}
