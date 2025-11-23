package com.dijkstress.product.service.adapters.outgoing.persistence;

import com.dijkstress.product.service.domain.model.Product;
import com.dijkstress.product.service.domain.ports.outgoing.ProductRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductRepositoryAdapter implements ProductRepositoryPort {
    private final JpaProductRepository jpaProductRepository;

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

}
