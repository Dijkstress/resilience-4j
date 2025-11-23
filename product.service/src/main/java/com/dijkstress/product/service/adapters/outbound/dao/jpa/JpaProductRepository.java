package com.dijkstress.product.service.adapters.outbound.dao.jpa;

import com.dijkstress.product.service.adapters.outbound.dao.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaProductRepository extends JpaRepository<ProductEntity, Long> {
}
