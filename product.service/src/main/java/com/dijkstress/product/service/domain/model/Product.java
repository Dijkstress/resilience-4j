package com.dijkstress.product.service.domain.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private  Long id;
    private String name;
    private Double price;
}
