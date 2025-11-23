package com.dijkstress.product.service.adapters.inbound.rest.controller;

import com.dijkstress.product.service.application.port.inbound.ProductsUseCasePort;

import com.dijkstress.product.service.domain.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductsController {

    private final ProductsUseCasePort productsUseCasePort;

    @GetMapping
    public List<Product> getAllProducts(){
        return productsUseCasePort.getAllProducts();
    }

    @PostMapping
    public Product create(@RequestBody Product product){
        return productsUseCasePort.createProduct(product);
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return productsUseCasePort.getProductById(id);
    }
}
