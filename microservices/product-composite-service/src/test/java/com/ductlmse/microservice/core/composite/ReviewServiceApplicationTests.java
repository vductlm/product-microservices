package com.ductlmse.microservice.core.composite;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;

import java.util.List;

@SpringBootTest
class ReviewServiceApplicationTests {


    @Autowired
    private ListableBeanFactory listableBeanFactory;

	@Test
	void nonBlockUnitTest() {
		List<Integer> list = Flux.just(1, 2, 3, 5)
				.filter(n -> n % 2 == 0)
				.map(n -> n * 2)
				.log()
				.collectList().block();
		Assertions.assertThat(list).containsExactly(4);
	}

	@Test
	void contextLoads() {
	}

}
