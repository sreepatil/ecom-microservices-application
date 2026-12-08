package com.ecom.ecom_application.controller;

import com.ecom.ecom_application.dto.request.ProductRequest;
import com.ecom.ecom_application.dto.response.ProductResponse;
import com.ecom.ecom_application.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class ProductController {

    private final ProductService productService;

    @PostMapping("/products")
    public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductRequest request){
        ProductResponse response = productService.createProduct(request);

        return ResponseEntity.status(201).body(response);
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long id,
                                                         @RequestBody ProductRequest request){
        return productService.updateProduct(id, request)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/products")
    public ResponseEntity<List<ProductResponse>> fetchAllProduct(){
        List<ProductResponse> response = productService.fetchAllProducts();

        return ResponseEntity.status(200).body(response);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductResponse> fetchSingleUser(@PathVariable Long id){
        return productService.fetchSingleProduct(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
        boolean deleted = productService.deleteProduct(id);

        return deleted ? ResponseEntity.status(204).build()
                : ResponseEntity.status(404).build();
    }

    @GetMapping("/products/keyword")
    public ResponseEntity<List<ProductResponse>> searchProduct(@RequestParam String keyword){
        return ResponseEntity.status(200).body(productService.searchProduct(keyword));
    }

}
