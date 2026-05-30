package com.ductlmse.microservice.core.review;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

@SpringBootApplication
public class ReviewServiceApplication {

	@Value("${app.threadPoolSize:10}")
	private int threadPoolSize;

	@Value("${app.taskQueuePoolSize:100}")
	private int taskQueueSize;

	public static void main(String[] args) {
		SpringApplication.run(ReviewServiceApplication.class, args);
	}


	@Bean
	public Scheduler scheduler() {
		return Schedulers.newBoundedElastic(threadPoolSize, taskQueueSize, "jdbc-pool");
	}
}
