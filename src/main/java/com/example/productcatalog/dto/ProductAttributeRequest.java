package com.example.productcatalog.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductAttributeRequest {
    private String name;
    private String value;
}