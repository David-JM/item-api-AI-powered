package com.example.config;

import com.example.item.Item;
import io.swagger.v3.core.converter.ModelConverters;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.responses.ApiResponses;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.Paths;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.media.ArraySchema;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        Components components = new Components();

        // 📦 Registrar automáticamente el schema de Item (y cualquier otro que desees)
        ModelConverters.getInstance()
                .readAll(Item.class)
                .forEach(components::addSchemas);

        // --- Definición de operaciones ---
        Operation getItemById = new Operation()
                .operationId("getItemById")
                .summary("Obtener un item por ID")
                .addParametersItem(new Parameter()
                        .name("id")
                        .description("Identificador del item")
                        .required(true)
                        .in("path"))
                .responses(new ApiResponses()
                        .addApiResponse("200", new ApiResponse()
                                .description("Item encontrado")
                                .content(new Content()
                                        .addMediaType("application/json",
                                                new MediaType()
                                                        .schema(new Schema<>().$ref("#/components/schemas/Item")))))
                        .addApiResponse("404", new ApiResponse().description("Item no encontrado")));

        Operation getRelatedItems = new Operation()
                .operationId("getRelatedItems")
                .summary("Obtener items relacionados")
                .addParametersItem(new Parameter()
                        .name("id")
                        .description("Identificador del item")
                        .required(true)
                        .in("path"))
                .responses(new ApiResponses()
                        .addApiResponse("200", new ApiResponse()
                                .description("Lista de items relacionados")
                                .content(new Content()
                                        .addMediaType("application/json",
                                                new MediaType()
                                                        .schema(new ArraySchema()
                                                                .items(new Schema<>().$ref("#/components/schemas/Item")))))));

        // --- Agregar los endpoints al OpenAPI ---
        Paths paths = new Paths()
                .addPathItem("/api/v1/items/{id}", new PathItem().get(getItemById))
                .addPathItem("/api/v1/items/{id}/related", new PathItem().get(getRelatedItems));

        return new OpenAPI()
                .info(new Info()
                        .title("Item API - WebFlux Functional Routes")
                        .version("1.0.1")
                        .description("API for managing items - generated automatically"))
                .components(components)
                .paths(paths);
    }
}
