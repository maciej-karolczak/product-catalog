package com.example.productcatalog.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ProductAttributeDTO {
    private Long id;
    private String name;
    private String value;
}