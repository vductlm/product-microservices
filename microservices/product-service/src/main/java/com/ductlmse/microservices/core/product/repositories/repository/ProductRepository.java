package com.ductlmse.microservices.core.product.repositories.repository;

import com.ductlmse.microservices.core.product.repositories.entities.ProductEntity;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface ProductRepository extends
        PagingAndSortingRepository<ProductEntity, Integer>,
        ReactiveCrudRepository<ProductEntity, Integer> {

    Mono<ProductEntity> findProductById(int id);
}
