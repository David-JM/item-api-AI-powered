package com.example.mongo;

import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
@Profile("!in-memory")
public interface MongoDataRepository extends ReactiveMongoRepository<ItemDocument, String> {
    Flux<ItemDocument> findByCategory(String category);
}
