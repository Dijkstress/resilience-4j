package com.dijkstress.product.service.domain.ports.outgoing;

import com.dijkstress.product.service.domain.model.Product;

public interface ProductRepositoryPort {
    Product save(Product product);
    Product findById(Long id);
}
