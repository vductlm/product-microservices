package com.ductlmse.microservice.core.composite.controller;

import com.ductlmse.microservices.api.core.event.Event;
import com.ductlmse.microservices.api.core.product.IProductController;
import com.ductlmse.microservices.api.core.product.Product;
import com.ductlmse.microservices.api.core.recommendation.Recommendation;
import com.ductlmse.microservices.api.core.recommendation.RecommendationService;
import com.ductlmse.microservices.api.core.review.Review;
import com.ductlmse.microservices.api.core.review.ReviewService;
import com.ductlmse.microservices.utils.services.ServiceUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Scheduler;

import java.util.logging.Level;

@Slf4j
@Component
@RequiredArgsConstructor
public class ProductCompositeIntegrate implements IProductController, RecommendationService, ReviewService {

    private final RestTemplate restTemplate;
//    private final WebClient webClient;
    private final ServiceUtils serviceUtils;
    private final StreamBridge streamBridge;

    private final Scheduler publishEventScheduler;



    @Value("${app.product-service.host}")
    private String productServiceUrl;
    @Value("${app.product-service.port}")
    private int productServicePort;

    @Value("${app.recommendation-service.host}")
    private String recommendationServiceUrl;
    @Value("${app.recommendation-service.port}")
    private int recommendationServicePort;

    @Value("${app.review-service.host}")
    private String reviewServiceServiceUrl;
    @Value("${app.review-service.port}")
    private int reviewServicePort;

    private final WebClient webClient = WebClient.builder().build();


    private Product getProductDetails(int productId) {
        String url = "http://%s/products/%d".formatted(this.productServiceUrl, productId);
        return this.restTemplate.getForObject(url, Product.class);
    }

    public Flux<Recommendation> getRecommendations(int productId) {
        String url = "http://%s/recommendation?productId=%d".formatted(this.recommendationServiceUrl, productId);


        return webClient.get()
                .uri(url)
                .retrieve()
                .bodyToFlux(Recommendation.class)
                .log(log.getName(), Level.INFO)
                .onErrorResume(
                        WebClientResponseException.class,
                        _ -> Flux.empty());

    }

    public Flux<Review> getReviews(int productId) {
//        String url = "http://%s/review?productId=%d".formatted(this.reviewServiceUrl, productId);
//        return this.restTemplate.exchange(url, HttpMethod.GET, null, new
//                ParameterizedTypeReference<List<Review>>() {
//                }).getBody();
        return Flux.empty();
    }

    @Override
    public Mono<Product> getProduct(int productId) {
        String url = this.productServiceUrl + "/products/%d".formatted(productId);

//        return values -> createProductAggregate(
//                (Product) values[0],
//                (List<Recommendation>) values[1],
//                (List<Review>) values[2],
//                serviceUtils.getServiceAddress(),
//                this.
//        )

//        return this.webClient.get()
//                .uri(url).retrieve().bodyToMono(Product.class)
//                .log(log.getName(), Level.INFO)
//                .onErrorMap(WebClientResponseException.class,
//                        ex -> handleException(er)
//                );
        return null;
    }

    @Override
    public Mono<Product> createProduct(Product product) {

        return Mono.fromCallable(() -> {
            sendMessage("products-out-0", new Event<>(Event.Type.CREATE, product.getProductId(), product));
            return product;
        }).subscribeOn(this.publishEventScheduler);
    }

    @Override
    public Mono<Integer> deleteProduct(int productId) {
        return null;
    }

    private void sendMessage(String bindingName, Event event) {
        log.info(bindingName + ": " + event);
        Message<Event> partitionKey = MessageBuilder.withPayload(event)
                .setHeader("partitionKey", event.getEventType())
                .build();
        streamBridge.send(bindingName, partitionKey);
    }

}
