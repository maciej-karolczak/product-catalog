package com.example.productcatalog.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private ProducerDTO producer;
    private List<ProductAttributeDTO> attributes;

}