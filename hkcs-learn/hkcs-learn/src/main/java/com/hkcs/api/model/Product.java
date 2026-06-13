package com.hkcs.api.model;

import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/*
    This class represents ONE product in our database.

    @Document(collection = "products")
    → Tells MongoDB: store objects of this class in a collection called "products"
    → Think of a "collection" like a table in SQL

    @Data (from Lombok)
    → Auto-generates: getters, setters, toString(), equals(), hashCode()
    → Without Lombok you'd have to write ~50 lines of boilerplate code manually
*/
@Document(collection = "products")
@Data
public class Product {

    /*
        @Id → This field becomes MongoDB's primary key (_id in the database)
        MongoDB auto-generates a unique value like "64f1a2b3c4d5e6f7a8b9c0d1"
        We use String here because MongoDB IDs are hexadecimal strings
    */
    @Id
    private String id;

    private String name;
    private String description;
    private Double price;
    private String category;
    private int stock;

    /*
        These two fields are filled AUTOMATICALLY by Spring when you save/update.
        @EnableMongoAuditing in the main class is what makes this work.
        You never set these manually.
    */
    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;
}
