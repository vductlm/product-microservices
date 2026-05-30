//package com.ductlmse.microservice.core.composite.controller;
//
//
//import com.ductlmse.microservices.api.composite.product.ProductAggregate;
//import com.ductlmse.microservices.api.composite.product.ProductCompositeService;
//import com.ductlmse.microservices.api.core.product.Product;
//import com.ductlmse.microservices.api.core.recommendation.Recommendation;
//import com.ductlmse.microservices.api.core.review.Review;
//import com.ductlmse.microservices.utils.services.ServiceUtils;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//import reactor.core.publisher.Mono;
//
//import java.util.List;
//import java.util.logging.Level;
//
//@Slf4j
//@Service
//@RequiredArgsConstructor
//public class ProductCompositeServiceImpl implements ProductCompositeService {
//
//
//    private final ProductCompositeIntegrate integrate;
//
//    private final ServiceUtils serviceUtils;
//
//    @Override
//    public Mono<ProductAggregate> getProduct(int productId) {
//        return Mono.zip(
//                        values ->
//                                createProduct(
//                                        (Product) values[0],
//                                        (List<Recommendation>) values[1],
//                                        (List<Review>) values[2],
//                                        serviceUtils.getServiceAddress()
//                                ),
//                        integrate.getProduct(productId),
//                        integrate.getRecommendations(productId).colllectList(),
//                        integrate.getReviews(productId).collectList()
//
//                ).doOnError(ex -> log.warn("get Composite Product failed: {}", ex.toString()))
//                .log(log.getName(), Level.FINE);
//    }
//
//    @Override
//    public void createProduct(ProductAggregate product) {
//
//    }
//}
