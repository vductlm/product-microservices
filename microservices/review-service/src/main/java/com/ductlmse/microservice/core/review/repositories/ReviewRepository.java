package com.ductlmse.microservice.core.review.repositories;

import com.ductlmse.microservices.api.core.review.Review;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends ReactiveCrudRepository<Review, Integer> {

    @Query("""
            SELECT r FROM ReviewEntity r WHERE r.productId = :productId
            """)
    List<ReviewEntity> findByProductId(int productId);

}
