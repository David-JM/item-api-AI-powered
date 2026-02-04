package com.example;

import com.example.exception.ItemNotFoundException;
import com.example.item.gateway.ItemRepository;
import com.example.util.ApplicationConstants;
import com.example.item.Item;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class ItemUseCase {
    private final ItemRepository itemRepository;

    public Mono<Item> getItemById(String id) {
        var errorMessage = String.format(ApplicationConstants.ITEM_NOT_FOUND_MESSAGE, id);
        return itemRepository.findById(id)
                .switchIfEmpty(Mono.error(new ItemNotFoundException(errorMessage)));
    }

    public Flux<Item> getRelatedItems(String id) {
        var errorMessage = String.format(ApplicationConstants.ITEM_NOT_FOUND_MESSAGE, id);
        return itemRepository.findById(id)
                .switchIfEmpty(Mono.error(new ItemNotFoundException(errorMessage)))
                .flatMapMany(item -> itemRepository.findByCategory(item.getCategory()).filter(relatedItem -> !relatedItem.getId().equals(id)));
    }
}
