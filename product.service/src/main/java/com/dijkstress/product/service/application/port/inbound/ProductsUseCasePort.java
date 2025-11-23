package com.dijkstress.product.service.application.port.inbound;

import com.dijkstress.product.service.domain.model.Product;

import java.util.List;

public interface ProductsUseCasePort {
    Product createProduct(Product product);
    Product getProductById(Long id);
    List<Product> getAllProducts();
}
