package com.hkcs.api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/*
    WHY DO WE NEED THIS CLASS?

    You might think: "we already have the Product class, why create another one?"

    Good question. Here's the reason:

    The Product class has fields like `id`, `createdAt`, `updatedAt` that
    come from the DATABASE. The user sending a request shouldn't be providing those.

    So we use ProductRequest for INCOMING data (what the user sends us)
    and Product for what we actually store in MongoDB.

    This separation is called the DTO pattern (Data Transfer Object).
    It's a very common pattern in real projects.

    The @NotBlank, @Min etc. are VALIDATION rules.
    If someone sends a request without a name, Spring automatically
    rejects it and sends back a 400 error. We don't have to write that logic.
*/
@Data
public class ProductRequest {

    @NotBlank(message = "Please provide a product name")
    private String name;

    // description is optional, so no @NotBlank here
    private String description;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", message = "Price can't be negative")
    private Double price;

    @NotBlank(message = "Category is required")
    private String category;

    @NotNull(message = "Stock quantity is required")
    @Min(value = 0, message = "Stock can't be negative")
    private Integer stock;
}
