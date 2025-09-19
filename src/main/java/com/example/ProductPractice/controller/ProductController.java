package com.example.ProductPractice.controller;

import com.example.ProductPractice.dto.ProductInputDto;
import com.example.ProductPractice.dto.ProductOutputDto;
import com.example.ProductPractice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/all")
    public ResponseEntity<List<ProductOutputDto>> getAllProducts(){
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductOutputDto> getProduct(Long id){
        return ResponseEntity.ok(productService.getProduct(id));
    }

    @PostMapping("/add")
    public ResponseEntity<ProductOutputDto> addProduct(@RequestBody ProductInputDto productInputDto){
        System.out.println("controller");
        return new ResponseEntity<>(productService.addProduct(productInputDto), HttpStatusCode.valueOf(200));
    }

    @PutMapping
    public ResponseEntity<ProductOutputDto> updateProduct(@RequestParam Long id, @RequestBody ProductInputDto productInputDto){
        return new ResponseEntity<>(productService.updateProduct(id,productInputDto), HttpStatusCode.valueOf(200));
    }

    @DeleteMapping
    public String removeProduct(@RequestParam Long id){
        return productService.removeProduct(id);
    }
}
