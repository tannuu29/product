package com.example.ProductPractice.service;

import com.example.ProductPractice.dto.ProductInputDto;
import com.example.ProductPractice.dto.ProductOutputDto;
import com.example.ProductPractice.entity.Product;
import com.example.ProductPractice.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepo productRepo;

    public ProductOutputDto getProduct(Long id){
        Product product = productRepo.findById(id).orElse(null);
        ProductOutputDto productOutputDto = new ProductOutputDto();
        productOutputDto.setId(product.getId());
        productOutputDto.setProName(product.getProName());
        productOutputDto.setProMfg(product.getProMfg());
        productOutputDto.setProExp(product.getProExp());
        productOutputDto.setProDescription(product.getProDescription());
        return productOutputDto;
    }

    public List<ProductOutputDto> getAllProducts(){
        List<Product> products = productRepo.findAll();
        List<ProductOutputDto> productOutputDtos = new ArrayList<>();
        for(Product product : products){
            ProductOutputDto productOutputDto = new ProductOutputDto();
            productOutputDto.setId(product.getId());
            productOutputDto.setProName(product.getProName());
            productOutputDto.setProPrice(product.getProPrice());
            productOutputDto.setProMfg(product.getProMfg());
            productOutputDto.setProExp(product.getProExp());
            productOutputDto.setProDescription(product.getProDescription());
            productOutputDtos.add(productOutputDto);
        }
        return productOutputDtos;
    }

    public ProductOutputDto addProduct(ProductInputDto productInputDto){
        Product product = new Product();
        ProductOutputDto productOutputDto = new ProductOutputDto();

        product.setProName(productInputDto.getProName());
        product.setProPrice(productInputDto.getProPrice());
        product.setProMfg(productInputDto.getProMfg());
        product.setProExp(productInputDto.getProExp());
        product.setProDescription(productInputDto.getProDescription());
        product = productRepo.save(product);

        productOutputDto.setProName(product.getProName());
        productOutputDto.setProPrice(product.getProPrice());
        productOutputDto.setProMfg(product.getProMfg());
        productOutputDto.setProExp(product.getProExp());
        productOutputDto.setProDescription(product.getProDescription());
        System.out.println("service");
        return productOutputDto;
    }

    public ProductOutputDto updateProduct(Long id, ProductInputDto productInputDto){
        Product product = productRepo.findById(id).orElse(null);
        ProductOutputDto productOutputDto = new ProductOutputDto();

        product.setId(id);
        product.setProName(productInputDto.getProName());
        product.setProPrice(productInputDto.getProPrice());
        product.setProMfg(productInputDto.getProMfg());
        product.setProExp(productInputDto.getProExp());
        product.setProDescription(productInputDto.getProDescription());
        product = productRepo.save(product);

        productOutputDto.setId(product.getId());
        productOutputDto.setProName(product.getProName());
        productOutputDto.setProPrice(product.getProPrice());
        productOutputDto.setProMfg(product.getProMfg());
        productOutputDto.setProExp(product.getProExp());
        productOutputDto.setProDescription(product.getProDescription());

        return productOutputDto;
    }

    public String removeProduct(Long id){
        Product product = productRepo.findById(id).orElse(null);
        productRepo.deleteById(id);
        return "Product "+ product.getProName() + " is succesfully deleted.";
    }
}
