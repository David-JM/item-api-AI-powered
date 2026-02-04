package com.example;

import com.example.exception.ItemNotFoundException;
import com.example.item.Item;
import com.example.item.gateway.ItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ItemUseCaseTest {

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemUseCase itemUseCase;

    private Item item1;
    private Item item2;

    @BeforeEach
    void setUp() {
        item1 = new Item("1", "Laptop", "MSI Katana Intel core i7", "Electronics", 1200.00);
        item2 = new Item("2", "Keyboard", "Xpg Mechanic US", "Electronics", 150.00);
    }

    @Test
    void getItemById_found() {
        when(itemRepository.findById("1")).thenReturn(Mono.just(item1));

        StepVerifier.create(itemUseCase.getItemById("1"))
                .expectNext(item1)
                .verifyComplete();

        verify(itemRepository, times(1)).findById("1");
    }

    @Test
    void getItemById_notFound() {
        when(itemRepository.findById("3")).thenReturn(Mono.empty());

        StepVerifier.create(itemUseCase.getItemById("3"))
                .expectError(ItemNotFoundException.class)
                .verify();

        verify(itemRepository, times(1)).findById("3");
    }

    @Test
    void getRelatedItems_found() {
        when(itemRepository.findById("1")).thenReturn(Mono.just(item1));
        when(itemRepository.findByCategory("Electronics")).thenReturn(Flux.just(item1, item2));

        StepVerifier.create(itemUseCase.getRelatedItems("1"))
                .expectNext(item2)
                .verifyComplete();

        verify(itemRepository, times(1)).findById("1");
        verify(itemRepository, times(1)).findByCategory("Electronics");
    }

    @Test
    void getRelatedItems_itemNotFound() {
        when(itemRepository.findById("3")).thenReturn(Mono.empty());

        StepVerifier.create(itemUseCase.getRelatedItems("3"))
                .expectError(ItemNotFoundException.class)
                .verify();

        verify(itemRepository, times(1)).findById("3");
        verify(itemRepository, never()).findByCategory(anyString());
    }
}