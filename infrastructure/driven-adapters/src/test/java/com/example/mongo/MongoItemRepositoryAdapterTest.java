package com.example.mongo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MongoItemRepositoryAdapterTest {

    @Mock
    private MongoDataRepository mongoDataRepository;

    @InjectMocks
    private MongoItemRepositoryAdapter adapter;

    @Test
    void findById_ShouldReturnItem() {
        ItemDocument doc = new ItemDocument("1", "Laptop", "MSI Katana Intel core i7", "Tech", 1200.0);
        when(mongoDataRepository.findById("1")).thenReturn(Mono.just(doc));

        StepVerifier.create(adapter.findById("1"))
                .expectNextMatches(item -> item.getName().equals("Laptop"))
                .verifyComplete();

        verify(mongoDataRepository).findById("1");
    }

    @Test
    void findByCategory_ShouldReturnItems() {
        List<ItemDocument> docs = List.of(
                new ItemDocument("1", "Mouse", "Red dragon mmo", "Tech", 20.0),
                new ItemDocument("2", "Keyboard", "Xpg Mechanic US", "Tech", 50.0)
        );
        when(mongoDataRepository.findByCategory("Tech")).thenReturn(Flux.fromIterable(docs));

        StepVerifier.create(adapter.findByCategory("Tech"))
                .expectNextCount(2)
                .verifyComplete();

        verify(mongoDataRepository).findByCategory("Tech");
    }
}
