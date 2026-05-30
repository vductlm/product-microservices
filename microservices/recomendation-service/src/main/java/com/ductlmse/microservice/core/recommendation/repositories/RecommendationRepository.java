package com.ductlmse.microservice.core.recommendation.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface RecommendationRepository extends CrudRepository<RecommendationEntity, Long> {
    Flux<RecommendationEntity> findByProductId(Long productId);

}
