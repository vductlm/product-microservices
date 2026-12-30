package com.ductlmse.microservices.core.product.config;


import com.ductlmse.microservices.api.core.event.Event;
import com.ductlmse.microservices.api.core.exception.EventProcessingException;
import com.ductlmse.microservices.api.core.product.Product;
import com.ductlmse.microservices.api.core.product.IProductController;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
@RequiredArgsConstructor
public class MessageProcessorConfig {
    private final IProductController productService;

    @Bean
    public Consumer<Event<Integer, Product>> messageProcessor() {
        return event -> {
            switch (event.getEventType()) {
                case CREATE:
                    Product product = event.getData();
                    productService.createProduct(product).block();
                    break;
                case DELETE:
                    int productId = event.getKey();
                    this.productService.deleteProduct(productId).block();
                    break;
                default:
                    String errMsg = """
                            Incorrect event type: %s, expected: CREATE or DELETE
                            """.formatted(event.getEventType());
                    throw new EventProcessingException(errMsg);
            }
        };
    }

}
