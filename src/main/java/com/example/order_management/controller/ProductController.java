package com.example.order_management.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.order_management.beans.ProductBean;
import com.example.order_management.service.ProductService;
import com.example.order_management.utils.BaseUtils;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping(value="/products")
    public ResponseEntity<?> getAllProducts() {
        try{
            List<ProductBean> products = service.findAll();
            
            return ResponseEntity.ok(BaseUtils.createSuccessResponse("Produtos listados com sucesso", products));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(BaseUtils.createErrorResponse("Erro ao listar produtos: " + e.getMessage()));
        }
    }

    @PostMapping(value="/products")
    public ResponseEntity<?> createProduct(@Valid @RequestBody ProductBean product) {
        try {
            if (product.getName() == null || product.getName().trim().isEmpty()) {
                return ResponseEntity.badRequest().body(BaseUtils.createErrorResponse("O nome do produto é obrigatorio"));
            }

            ProductBean productBean = service.save(product);

            return ResponseEntity.ok(BaseUtils.createSuccessResponse("Sucesso ao criar novo produto", productBean));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(BaseUtils.createErrorResponse("Erro ao criar produto: " + e.getMessage()));
        }
    }
    
    @GetMapping(value="/products/id/{id}")
    public ResponseEntity<?> getProductById(@PathVariable Integer id) {
        try{
            ProductBean product = service.findById(id).orElse(null);
            
            return ResponseEntity.ok(BaseUtils.createSuccessResponse("Produto retornado com sucesso", product));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(BaseUtils.createErrorResponse("Erro ao retornar produto: " + e.getMessage()));
        }
    }

    @GetMapping(value="/products/name/{name}")
    public ResponseEntity<?> getProductByName(@PathVariable String name) {
        try{
            ProductBean product = service.findByName(name).orElse(null);
            
            return ResponseEntity.ok(BaseUtils.createSuccessResponse("Produto retornado com sucesso", product));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(BaseUtils.createErrorResponse("Erro ao retornar produto: " + e.getMessage()));
        }
    }

    @PutMapping(value="/products/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody ProductBean product) {
        try{
            ProductBean productBean = service.update(id, product);
            return ResponseEntity.ok(BaseUtils.createSuccessResponse("Sucesso ao atualizar produto", productBean));
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(BaseUtils.createErrorResponse("Erro ao atualizar produto:" + e.getMessage()));
        }
    }

    @DeleteMapping(value="/products/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Integer id) {
        try {
            if (!service.existsById(id)) {
                return ResponseEntity.notFound().build();
            }

            service.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro ao deletar product" + e.getMessage());
        }
    }

}
