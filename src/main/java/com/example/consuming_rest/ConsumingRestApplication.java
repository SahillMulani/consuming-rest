package com.example.consuming_rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.autoproxy.target.QuickTargetSourceCreator;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.web.client.RestClient;

/*
They want you to modify it so that on startup, your app:

1. Calls the quoters REST API
2. Gets a JSON quote
3. Logs the quote to the console
*/

@SpringBootApplication
public class ConsumingRestApplication {

	private static final Logger log = LoggerFactory.getLogger(ConsumingRestApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(ConsumingRestApplication.class, args);
	}

	@Bean
	/*
	Think of Spring as a big object factory + dependency injector
	@Bean means "Hey Spring, please create this object and manage its lifecycle"
	This tell the return value of this method is a Spring-managed object (a bean).

	What is a bean?
	Bean is a Object that spring creates and manages it for you.
	 */
	@Profile("!test")
	/*
	Beans of type ApplicationRunner are automatically executed when the app starts.
	 */
	public ApplicationRunner run(RestClient.Builder builder){
		/*
		🧩 What is “Dependency Injection” (DI)?

		Dependency Injection = letting a framework give your class the objects it depends on, 
		instead of creating them yourself.
		 */
		RestClient restClient = builder.baseUrl("http://localhost:8080").build();
		return args -> {
			Quote quote = restClient
			.get().uri("/api/1")
			.retrieve()
			.body(Quote.class);
		log.info(quote.toString());
		};
	}

}
