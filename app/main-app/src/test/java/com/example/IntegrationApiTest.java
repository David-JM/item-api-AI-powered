package com.example;

import com.example.item.Item;
import org.junit.jupiter.api.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = MainApplication.class)
@AutoConfigureWebTestClient
@ActiveProfiles("test")
class IntegrationApiTest {

    private static final Logger log = LoggerFactory.getLogger(IntegrationApiTest.class);

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void shouldReturnItemById() {
        String itemId = "1";

        webTestClient.get()
                .uri("/api/v1/items/{id}", itemId)
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType("application/json")
                .expectBody(Item.class)
                .value(item -> {
                    log.info("Item retornado: {}", item);
                    assertThat(item).isNotNull();
                });
    }

    @Test
    void shouldReturnRelatedItems() {
        String itemId = "2";

        webTestClient.get()
                .uri("/api/v1/items/{id}/related", itemId)
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType("application/json");
    }
}
