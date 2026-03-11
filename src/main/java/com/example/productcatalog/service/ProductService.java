package com.example.productcatalog.service;

import com.example.productcatalog.dto.*;
import com.example.productcatalog.model.Producer;
import com.example.productcatalog.model.Product;
import com.example.productcatalog.model.ProductAttribute;
import com.example.productcatalog.repository.ProducerRepository;
import com.example.productcatalog.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProducerRepository producerRepository;

    public List<Product> listAllProducts() {
        return productRepository.findAll();
    }

    public ProductResponse mapToProductResponse(Product product) {

        ProducerDTO producerDTO = null;
        if (product.getProducer() != null) {
            producerDTO = new ProducerDTO(
                    product.getProducer().getId(),
                    product.getProducer().getName()
            );
        }

        List<ProductAttributeDTO> attributes = product.getAttributes().stream()
                .map(attr -> new ProductAttributeDTO(
                        attr.getId(),
                        attr.getName(),
                        attr.getValue()
                ))
                .toList();

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                producerDTO,
                attributes
        );
    }

    public ProductResponse createProduct(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());

        ProducerDTO producerDTO = null;
        if (request.getProducerId() != null) {
            Producer producer = producerRepository.findById(request.getProducerId())
                    .orElseThrow(() -> new RuntimeException("Producer not found"));
            product.setProducer(producer);

            producerDTO = new ProducerDTO(producer.getId(), producer.getName());
        }

        if (request.getAttributes() != null) {
            for (ProductAttributeRequest attrReq : request.getAttributes()) {
                ProductAttribute attr = new ProductAttribute();
                attr.setName(attrReq.getName());
                attr.setValue(attrReq.getValue());
                attr.setProduct(product);
                product.getAttributes().add(attr);
            }
        }

        Product savedProduct = productRepository.save(product);

        List<ProductAttributeDTO> attributeDTOs = savedProduct.getAttributes().stream()
                .map(attr -> new ProductAttributeDTO(
                        attr.getId(),
                        attr.getName(),
                        attr.getValue()
                ))
                .toList();

        return new ProductResponse(
                savedProduct.getId(),
                savedProduct.getName(),
                savedProduct.getDescription(),
                producerDTO,
                attributeDTOs
        );
    }

    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(request.getName());
        product.setDescription(request.getDescription());

        ProducerDTO producerDTO = null;
        if (request.getProducerId() != null) {
            Producer producer = producerRepository.findById(request.getProducerId())
                    .orElseThrow(() -> new RuntimeException("Producer not found"));
            product.setProducer(producer);
            producerDTO = new ProducerDTO(producer.getId(), producer.getName());
        }

        product.getAttributes().clear();
        if (request.getAttributes() != null) {
            for (ProductAttributeRequest attrReq : request.getAttributes()) {
                ProductAttribute attr = new ProductAttribute();
                attr.setName(attrReq.getName());
                attr.setValue(attrReq.getValue());
                attr.setProduct(product);
                product.getAttributes().add(attr);
            }
        }

        Product savedProduct = productRepository.save(product);

        List<ProductAttributeDTO> attributeDTOs = savedProduct.getAttributes().stream()
                .map(attr -> new ProductAttributeDTO(
                        attr.getId(),
                        attr.getName(),
                        attr.getValue()
                ))
                .toList();

        return new ProductResponse(
                savedProduct.getId(),
                savedProduct.getName(),
                savedProduct.getDescription(),
                producerDTO,
                attributeDTOs
        );
    }

    public void deleteProduct(Long id) {
        productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        productRepository.deleteById(id);
    }
}
