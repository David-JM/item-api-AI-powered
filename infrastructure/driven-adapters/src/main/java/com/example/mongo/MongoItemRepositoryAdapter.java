package com.example.mongo;

import com.example.item.gateway.ItemRepository;
import com.example.item.Item;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Repository
@Profile("test")
@RequiredArgsConstructor
public class MongoItemRepositoryAdapter implements ItemRepository {
    private final MongoDataRepository mongoDataRepository;

    @Override
    public Mono<Item> findById(String id) {
        return mongoDataRepository.findById(id).map(ItemDocument::toDomain);
    }

    @Override
    public Flux<Item> findByCategory(String category) {
        return mongoDataRepository.findByCategory(category).map(ItemDocument::toDomain);
    }
}

@Configuration
@Profile("test")
class MongoDataSeeder {
    private static final Logger log = LoggerFactory.getLogger(MongoDataSeeder.class);

    @Bean
    CommandLineRunner initDatabase(MongoDataRepository mongoDataRepository) {
        return args -> {
            List<ItemDocument> items = List.of(
                    new ItemDocument("1", "Laptop", "High-performance laptop", "Electronics", 1200.00),
                    new ItemDocument("2", "Keyboard", "Mechanical keyboard", "Electronics", 150.00),
                    new ItemDocument("3", "Mouse", "Wireless gaming mouse", "Electronics", 80.00),
                    new ItemDocument("4", "Desk Chair", "Ergonomic office chair", "Furniture", 350.00),
                    new ItemDocument("5", "Monitor", "4K UHD Monitor", "Electronics", 750.00),
                    new ItemDocument("6", "Desk", "Standing desk", "Furniture", 500.00)
            );
            mongoDataRepository.deleteAll()
                    .thenMany(Flux.fromIterable(items))
                    .flatMap(mongoDataRepository::save)
                    .doOnComplete(() -> log.info("Database has been seeded"))
                    .blockLast();
        };
    }
}
