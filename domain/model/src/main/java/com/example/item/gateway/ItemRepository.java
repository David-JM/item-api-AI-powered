package com.example.item.gateway;

import com.example.item.Item;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ItemRepository {
    Mono<Item> findById(String id);

    Flux<Item> findByCategory(String category);
}
