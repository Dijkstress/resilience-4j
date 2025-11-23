package com.dijkstress.product.service.application.service;

import com.dijkstress.product.service.domain.model.Product;
import com.dijkstress.product.service.domain.ports.incoming.ProductServices;
import com.dijkstress.product.service.domain.ports.outgoing.ProductRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService  implements ProductServices {

    private final ProductRepositoryPort productRepositoryPort;

    @Override
    public Product createProduct(Product product) {
        return productRepositoryPort.save(product);
    }

    @Override
    public Product getProductById(Long id) {
         return productRepositoryPort.findById(id);
    }

    @Override
    public Product getAllProducts() {
        return null;
    }


}
