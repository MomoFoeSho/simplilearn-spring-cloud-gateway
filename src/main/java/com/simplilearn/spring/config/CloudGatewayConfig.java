package com.simplilearn.spring.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudGatewayConfig {

	@Bean
	RouteLocator gatewwayRouter(RouteLocatorBuilder builder) {
		return builder.routes()
				.route(r -> r.path("/users/**")
						.uri("lb://users-service")).build();

	}

}
