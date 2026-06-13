package com.hkcs.api.controller;

import com.hkcs.api.dto.ProductRequest;
import com.hkcs.api.model.Product;
import com.hkcs.api.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
    The Controller is the "entry point" for all HTTP requests.
    It receives the request, calls the service, and sends back a response.

    @RestController
    → Combines @Controller + @ResponseBody
    → Means: every method returns data (JSON), not a view/HTML page

    @RequestMapping("/api/products")
    → All endpoints in this class start with /api/products
    → So a @GetMapping("/{id}") becomes GET /api/products/{id}

    @RequiredArgsConstructor → injects ProductService via constructor (same as before)

    ResponseEntity<T>
    → Lets us control BOTH the response body AND the HTTP status code
    → Example: ResponseEntity.status(201).body(product)
    → Without it we can only return a body, not control the status code
*/
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    /*
        POST /api/products
        Creates a new product.

        @RequestBody → Spring reads the JSON from the request body and converts it to ProductRequest
        @Valid → triggers the validation annotations on ProductRequest (@NotBlank etc.)
                 If validation fails, Spring returns a 400 error automatically
    */
    @PostMapping
    public ResponseEntity<Product> create(@Valid @RequestBody ProductRequest request) {
        Product created = productService.createProduct(request);
        // 201 Created is more accurate than 200 OK for a new resource
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /*
        GET /api/products
        Returns all products.
    */
    @GetMapping
    public ResponseEntity<List<Product>> getAll() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    /*
        GET /api/products/{id}
        Returns one product by its MongoDB id.

        @PathVariable → extracts the {id} part from the URL
        Example: GET /api/products/64f1a2b3... → id = "64f1a2b3..."
    */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getOne(@PathVariable String id) {
        return ResponseEntity.ok(productService.getById(id));
    }

    /*
        PUT /api/products/{id}
        Updates an existing product. Replaces all fields with the new values.
    */
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(
            @PathVariable String id,
            @Valid @RequestBody ProductRequest request) {

        return ResponseEntity.ok(productService.updateProduct(id, request));
    }

    /*
        DELETE /api/products/{id}
        Deletes a product. Returns 204 No Content (successful but nothing to return).
    */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build(); // 204
    }

    /*
        GET /api/products/category/Electronics
        Filter products by category.
    */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> byCategory(@PathVariable String category) {
        return ResponseEntity.ok(productService.getByCategory(category));
    }

    /*
        GET /api/products/search?name=laptop
        Search products by name keyword.

        @RequestParam → reads the ?name=... query parameter from the URL
    */
    @GetMapping("/search")
    public ResponseEntity<List<Product>> search(@RequestParam String name) {
        return ResponseEntity.ok(productService.searchByName(name));
    }
}
