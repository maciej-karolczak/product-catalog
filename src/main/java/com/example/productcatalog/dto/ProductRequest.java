package com.example.productcatalog.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductRequest {
    private String name;
    private String description;
    private Long producerId;

    private List<ProductAttributeRequest> attributes;
}