package com.example.handler;

import com.example.ItemUseCase;

import com.example.item.Item;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class ItemHandler {
    private final ItemUseCase itemUseCase;

    public Mono<ServerResponse> getItemById(ServerRequest request) {
        String id = request.pathVariable("id");
        return itemUseCase.getItemById(id).flatMap(item -> ServerResponse.ok().contentType(MediaType.APPLICATION_JSON).bodyValue(item));
    }

    public Mono<ServerResponse> getRelatedItems(ServerRequest request) {
        String id = request.pathVariable("id");
        return ServerResponse.ok().contentType(MediaType.APPLICATION_JSON).body(itemUseCase.getRelatedItems(id), Item.class);
    }
}
