package com.dijkstress.product.service.adapters.incoming.controller;

import com.dijkstress.product.service.domain.model.Product;
import com.dijkstress.product.service.domain.ports.incoming.ProductsUseCases;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductsController {
    private final ProductsUseCases productsUseCases;

    @PostMapping
    public Product create(@RequestBody Product product){
        return productsUseCases.createProduct(product);
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return productsUseCases.getProductById(id);
    }
}
