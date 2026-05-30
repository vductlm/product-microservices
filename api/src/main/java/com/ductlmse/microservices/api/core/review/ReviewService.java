package com.ductlmse.microservices.api.core.review;

import reactor.core.publisher.Flux;

public interface ReviewService {

    Flux<Review> getReviews(int productId);

}
