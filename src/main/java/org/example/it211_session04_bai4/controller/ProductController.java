package org.example.it211_session04_bai4.controller;

// Thêm khai báo package của bạn ở đây, ví dụ: package com.yourproject.controller;

import org.example.it211_session04_bai4.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private List<Product> products = new ArrayList<>(List.of(
            new Product("P001", "Laptop Lenovo LOQ 15IAX9I", 1200.0),
            new Product("P002", "Bàn phím cơ Ajazz", 50.0)
    ));


    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable String productId,
            @RequestBody Product updatedProduct) {

        Optional<Product> existingProductOpt = products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();

        if (existingProductOpt.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Cập nhật thất bại: Không tìm thấy sản phẩm có mã " + productId);
        }

        Product existingProduct = existingProductOpt.get();
        existingProduct.setName(updatedProduct.getName());
        existingProduct.setPrice(updatedProduct.getPrice());

        return ResponseEntity.ok(existingProduct);
    }


    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable String productId) {

        Optional<Product> existingProductOpt = products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();

        if (existingProductOpt.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Xóa thất bại: Không tìm thấy sản phẩm có mã " + productId);
        }

        products.remove(existingProductOpt.get());

        return ResponseEntity.ok("Xóa thành công sản phẩm có mã: " + productId);
    }
}
