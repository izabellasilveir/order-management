package com.example.order_management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.order_management.beans.ProductBean;
import com.example.order_management.repository.ProductRepository;

@Service 
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Optional<ProductBean> findById(Integer id) {
        return productRepository.findById(id);        
    }

    public Optional<ProductBean> findByName(String name) {
        return productRepository.findByName(name);        
    }

    public List<ProductBean> findAll() {
        return productRepository.findAll();
    }

    public ProductBean update(Integer id, ProductBean productBean) {
        ProductBean product = productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(productBean.getName());
        product.setPrice(productBean.getPrice());

        return productRepository.save(product);
    }

    public boolean existsById(Integer id) {
        return productRepository.existsById(id);
    }

    public void deleteById(Integer id) {
        productRepository.deleteById(id);
    }

    public ProductBean save(ProductBean product) {
        return productRepository.save(product);
    }
}
