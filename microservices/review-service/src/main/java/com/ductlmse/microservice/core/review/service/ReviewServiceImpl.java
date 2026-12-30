package com.ductlmse.microservice.core.review.service;

import com.ductlmse.microservice.core.review.repositories.ReviewEntity;
import com.ductlmse.microservice.core.review.repositories.ReviewRepository;
import com.ductlmse.microservices.api.core.review.Review;
import com.ductlmse.microservices.api.core.review.ReviewService;
import com.ductlmse.microservices.api.mapper.ReviewMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Scheduler;

import java.util.List;

import static java.util.logging.Level.FINE;

@Slf4j
@RestController
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final Scheduler jdbcScheduler;
    private final ReviewRepository reviewRepository;
    private final ReviewMapper reviewMapper;


    @Override
    public Flux<Review> getReviews(int productId) {

        if (productId < 0) {
            throw new IllegalArgumentException("productId cannot be negative");
        }

        return Mono.fromCallable(() -> internalGetReviews(productId))
                .flatMapMany(Flux::fromIterable)
                .log(log.getName(), FINE)
                .subscribeOn(jdbcScheduler);
    }

    private List<Review> internalGetReviews(int productId) {
        List<ReviewEntity> reviews = this.reviewRepository.findByProductId(productId);
        return List.of();
    }


}
