package com.myApp.api_gatway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApiGatewayConfiguration {

    @Bean
    public RouteLocator gatewayRouter(RouteLocatorBuilder builder){

        return builder.routes()
                .route(p -> p.path("/medical-service/**")
                        .uri("lb://medical-service"))
                .route(p -> p.path("/auth-service/**")
                        .uri("lb://auth-service"))
                .build();
    }

}
