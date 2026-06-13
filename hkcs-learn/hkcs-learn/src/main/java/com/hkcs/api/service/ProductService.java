package com.hkcs.api.service;

import com.hkcs.api.dto.ProductRequest;
import com.hkcs.api.model.Product;
import com.hkcs.api.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/*
    WHY DO WE HAVE A SERVICE LAYER?

    We could put all this logic directly in the Controller, but that gets messy fast.
    The Service layer is where the actual "business logic" lives.

    Think of it like a restaurant:
      Controller = waiter (takes your order, brings food back)
      Service    = chef (does the actual cooking / decision making)
      Repository = fridge/pantry (stores and retrieves ingredients/data)

    @Service → tells Spring this is a service bean (Spring will manage its lifecycle)

    @RequiredArgsConstructor (Lombok) → generates a constructor for all `final` fields.
    This is how Spring injects ProductRepository into this class (constructor injection).
    It's better than @Autowired because it makes the class easier to test.
*/
@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repo;

    // ─── CREATE ───────────────────────────────────────────────
    public Product createProduct(ProductRequest req) {
        // before saving, check if a product with this name already exists
        if (repo.existsByNameIgnoreCase(req.getName())) {
            throw new IllegalArgumentException("A product named '" + req.getName() + "' already exists.");
        }

        // build a Product object from the incoming request data
        Product p = new Product();
        p.setName(req.getName());
        p.setDescription(req.getDescription());
        p.setPrice(req.getPrice());
        p.setCategory(req.getCategory());
        p.setStock(req.getStock());

        // save() either inserts (if no id) or updates (if id exists)
        return repo.save(p);
    }

    // ─── READ ALL ─────────────────────────────────────────────
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // ─── READ ONE ─────────────────────────────────────────────
    public Product getById(String id) {
        // findById returns Optional<Product>, so we handle the "not found" case
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("No product found with id: " + id));
    }

    // ─── UPDATE ───────────────────────────────────────────────
    public Product updateProduct(String id, ProductRequest req) {
        // first fetch the existing product (throws if not found)
        Product existing = getById(id);

        // update the fields with new values from the request
        existing.setName(req.getName());
        existing.setDescription(req.getDescription());
        existing.setPrice(req.getPrice());
        existing.setCategory(req.getCategory());
        existing.setStock(req.getStock());

        // saving an object that already has an id = UPDATE, not INSERT
        return repo.save(existing);
    }

    // ─── DELETE ───────────────────────────────────────────────
    public void deleteProduct(String id) {
        // check it exists first so we can give a meaningful error if not
        Product p = getById(id);
        repo.delete(p);
    }

    // ─── FILTER BY CATEGORY ───────────────────────────────────
    public List<Product> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    // ─── SEARCH BY NAME ───────────────────────────────────────
    public List<Product> searchByName(String keyword) {
        return repo.findByNameContainingIgnoreCase(keyword);
    }
}
