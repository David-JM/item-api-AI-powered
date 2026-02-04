package com.example;

import com.example.handler.ItemHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class Router {
    private static final String API_V1_PATH = "/api/v1/items";

    @Bean
    public RouterFunction<ServerResponse> itemRoutes(ItemHandler itemHandler) {
        return route(GET(API_V1_PATH + "/{id}"), itemHandler::getItemById)
                .andRoute(GET(API_V1_PATH + "/{id}/related"), itemHandler::getRelatedItems);
    }
}
