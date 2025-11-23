package com.dijkstress.product.service.adapters.outbound.dao;

import com.dijkstress.product.service.adapters.outbound.dao.entity.ProductEntity;
import com.dijkstress.product.service.adapters.outbound.dao.jpa.JpaProductRepository;
import com.dijkstress.product.service.adapters.outbound.dao.mapper.ProductsEntityMapper;
import com.dijkstress.product.service.application.port.outbound.dao.ProductRepositoryPort;
import com.dijkstress.product.service.domain.model.Product;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ProductRepositoryAdapter implements ProductRepositoryPort {
    private final JpaProductRepository jpaProductRepository;
    private final ProductsEntityMapper productsEntityMapper;

    @Override
    public Product save(Product product){
        ProductEntity entity = new ProductEntity(
                product.getId(),
                product.getName(),
                product.getPrice()
        );

        ProductEntity saved=jpaProductRepository.save(entity);

        return new Product(
                saved.getId(),
                saved.getName(),
                saved.getPrice()
        );
    }

    @Override
    public Product findById(Long id) {
        ProductEntity entity = jpaProductRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product not found"));

        return new Product(
                entity.getId(),
                entity.getName(),
                entity.getPrice()
        );
    }

    @Override
    public List<Product> findAll() {
        List<ProductEntity> productEntities = jpaProductRepository.findAll();
        return productEntities.stream()
                .map(productsEntityMapper::toDomain)
                .collect(Collectors.toList());
    }

}
