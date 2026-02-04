package com.example.persistence;

import com.example.item.gateway.ItemRepository;
import com.example.item.Item;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Repository
@Profile("in-memory")
public class InMemoryItemRepository implements ItemRepository {
    private final Map<String, Item> itemMap = new HashMap<>();

    @PostConstruct
    public void init() {
        itemMap.put("1", new Item("1", "Laptop", "High-performance laptop", "Electronics", 1200.00));
        itemMap.put("2", new Item("2", "Keyboard", "Mechanical keyboard", "Electronics", 150.00));
        itemMap.put("3", new Item("3", "Mouse", "Wireless gaming mouse", "Electronics", 80.00));
        itemMap.put("4", new Item("4", "Desk Chair", "Ergonomic office chair", "Furniture", 350.00));
        itemMap.put("5", new Item("5", "Monitor", "4K UHD Monitor", "Electronics", 750.00));
        itemMap.put("6", new Item("6", "Desk", "Standing desk", "Furniture", 500.00));
    }

    @Override
    public Mono<Item> findById(String id) {
        return Mono.justOrEmpty(itemMap.get(id));
    }

    @Override
    public Flux<Item> findByCategory(String category) {
        return Flux.fromIterable(itemMap.values())
                .filter(item -> item.getCategory().equalsIgnoreCase(category));
    }
}
