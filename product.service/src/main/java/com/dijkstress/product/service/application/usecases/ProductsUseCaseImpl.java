package com.dijkstress.product.service.application.usecases;

import com.dijkstress.product.service.application.port.inbound.ProductsUseCasePort;
import com.dijkstress.product.service.application.port.outbound.dao.ProductRepositoryPort;
import com.dijkstress.product.service.domain.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductsUseCaseImpl implements ProductsUseCasePort {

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
    public List<Product> getAllProducts() {
        return productRepositoryPort.findAll();
    }
}
