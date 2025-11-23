package com.dijkstress.product.service.application.port.outbound.dao;

import com.dijkstress.product.service.domain.model.Product;

import java.util.List;

public interface ProductRepositoryPort {
    Product save(Product product);
    Product findById(Long id);
    List<Product> findAll();
}
