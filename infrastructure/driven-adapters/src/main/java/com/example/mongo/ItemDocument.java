package com.example.mongo;

import com.example.item.Item;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document("items")
public class ItemDocument {

    @Id
    private String id;
    private String name;
    private String description;
    private String category;
    private double price;

    public static ItemDocument fromDomain(Item item) {
        return new ItemDocument(item.getId(), item.getName(), item.getDescription(), item.getCategory(), item.getPrice());
    }

    public Item toDomain() {
        return new Item(this.id, this.name, this.description, this.category, this.price);
    }
}
