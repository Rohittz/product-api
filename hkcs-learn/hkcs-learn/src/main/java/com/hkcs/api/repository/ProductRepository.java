package com.hkcs.api.repository;

import com.hkcs.api.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

/*
    This is honestly one of the coolest things about Spring Data.

    By extending MongoRepository<Product, String>, we get these methods FOR FREE
    without writing a single line of implementation:

        save(product)           → INSERT or UPDATE in MongoDB
        findById(id)            → SELECT where _id = ?
        findAll()               → SELECT * FROM products
        deleteById(id)          → DELETE where _id = ?
        existsById(id)          → returns true/false
        count()                 → total number of documents

    The two type parameters mean:
        Product → the class we're storing
        String  → the type of the ID field

    For custom queries, Spring reads the METHOD NAME and figures out the query:
        findByCategory("Electronics") → db.products.find({ category: "Electronics" })
        findByNameContaining("lap")   → finds all names containing "lap"

    This magic is called "Query Derivation" - Spring parses the method name.
    You don't write SQL or MongoDB queries manually.
*/
public interface ProductRepository extends MongoRepository<Product, String> {

    // finds all products where category matches exactly
    List<Product> findByCategory(String category);

    // finds products where name contains the search word (case-insensitive)
    List<Product> findByNameContainingIgnoreCase(String keyword);

    // useful for checking if a product name already exists before saving
    boolean existsByNameIgnoreCase(String name);
}
