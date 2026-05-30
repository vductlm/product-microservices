package com.ductlmse.microservices.core.product;

import com.ductlmse.microservices.core.product.repositories.entities.ProductEntity;
import com.ductlmse.microservices.core.product.repositories.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;
import reactor.test.StepVerifier;

@DataMongoTest
public class PersistenceTests extends MongoDbTestBase {
    @Autowired
    private ProductRepository productRepository;

    @BeforeEach
    void setUp() {
        productRepository.deleteAll();
        ProductEntity product = new ProductEntity(1, "n", 1);
        productRepository.save(product);
    }

    @Test
    void findProductUnitTest() {
        final ProductEntity product = this.productRepository.findById(1).block();

        StepVerifier.create(this.productRepository.findById(1))
                .expectNextMatches(it -> areProductEqual(it, product))
                .verifyComplete();

    }

    private boolean areProductEqual(ProductEntity expectedEntity, ProductEntity actualEntity) {
        return
                (expectedEntity.getId().equals(actualEntity.getId()))
                        && (expectedEntity.getVersion() == actualEntity.getVersion())
                        && (expectedEntity.getProductId() == actualEntity.getProductId())
                        && (expectedEntity.getName().equals(actualEntity.getName()))
                        && (expectedEntity.getWeight() == actualEntity.getWeight());
    }

    @Test
    void create() {
        ProductEntity product = new ProductEntity(2, "n", 2);
        ProductEntity newEntity = productRepository.save(product).block();
        ProductEntity existedProduct = productRepository.findById(1).block();

    }
}
