package com.inventario.controller;

import com.inventario.model.Product;
import com.inventario.service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {


    private final ProductService productService;

    // ✅ POST
    @PostMapping
    public ResponseEntity<Product> createProduct(
            @Valid @RequestBody CreateProductRequest request) {

        Product created = productService.create(
                request.nombre(),
                request.cantidad(),
                request.precio()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // ✅ GET ALL
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.findAll());
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productService.findById(id));
    }

    // ✅ PUT
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody CreateProductRequest request) {

        return ResponseEntity.ok(
                productService.update(
                        id,
                        request.nombre(),
                        request.cantidad(),
                        request.precio()
                )
        );
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }

    public record CreateProductRequest(
            @NotBlank(message = "El nombre no puede estar vacío")
            String nombre,
            Integer cantidad,
            Double precio
    ) {}



}
