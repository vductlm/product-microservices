package com.ductlmse.microservices.core.product.service;

import com.ductlmse.microservices.api.composite.product.ProductAggregate;
import com.ductlmse.microservices.api.core.product.Product;
import com.ductlmse.microservices.api.core.product.IProductController;
import com.ductlmse.microservices.core.product.repositories.entities.ProductEntity;
import com.ductlmse.microservices.core.product.repositories.repository.ProductRepository;
import com.ductlmse.microservices.utils.services.ServiceUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.resource.NoResourceFoundException;
import reactor.core.publisher.Mono;

import java.util.DuplicateFormatFlagsException;
import java.util.logging.Level;

@Slf4j
@RestController
@RequiredArgsConstructor
public class ProductControllerImpl implements IProductController {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final ServiceUtils serviceUtils;


    @Override
    public Mono<Product> getProduct(int productId) {

        if (productId < 1) {
            throw new IllegalArgumentException("productId must be greater than 0");
        }

        return this.productRepository
                .findProductById(productId)
                .switchIfEmpty(Mono.error(new NoResourceFoundException("There no for productId: " + productId)))
                .log(log.getName(), Level.FINE)
                .map(this.productMapper::entityToApi);

    }

    @Override
    public Mono<Product> createProduct(ProductAggregate product) {
        ProductEntity productEntity = productMapper.apiToEntity(product);
        return productRepository.save(productEntity)
                .log(log.getName(), Level.FINE).log(log.getName(), Level.FINE)
                .onErrorMap(
                        DuplicateFormatFlagsException.class,
                        ex -> new IllegalArgumentException("Duplicate format flag: " + ex.getLocalizedMessage()))
                .map(this.productMapper::entityToApi);
    }

    @Override
    public Mono<Integer> deleteProduct(int productId) {
        return Mono.just(productId);
    }


}
