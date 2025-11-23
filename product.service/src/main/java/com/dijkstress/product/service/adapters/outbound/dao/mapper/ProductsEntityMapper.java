package com.dijkstress.product.service.adapters.outbound.dao.mapper;

import com.dijkstress.product.service.adapters.outbound.dao.entity.ProductEntity;
import com.dijkstress.product.service.domain.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductsEntityMapper {
    public Product toDomain(ProductEntity productEntity){
        Product product = new Product();
        product.setId(productEntity.getId());
        product.setName(productEntity.getName());
        product.setPrice(productEntity.getPrice());
        return product;
    }

    public ProductEntity toEntity(Product product){
        ProductEntity entity = new ProductEntity();
        entity.setId(product.getId());
        entity.setName(product.getName());
        entity.setPrice(product.getPrice());
        return entity;
    }
}
