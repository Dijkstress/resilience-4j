package com.dijkstress.product.service.domain.ports.incoming;

import com.dijkstress.product.service.domain.model.Product;

public interface ProductServices {
    Product createProduct(Product product);
    Product getProductById(Long id);
    Product getAllProducts();
}
