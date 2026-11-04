package com.example.order_management.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.order_management.beans.ProductBean;

@Repository 
public interface ProductRepository extends JpaRepository<ProductBean, Integer> {

    List<ProductBean> findAll();
    Optional<ProductBean> findById(Integer id);
    Optional<ProductBean> findByName(String name);
    
}
