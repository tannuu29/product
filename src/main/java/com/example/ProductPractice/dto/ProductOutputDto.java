package com.example.ProductPractice.dto;

import lombok.Data;

@Data
public class ProductOutputDto {
    private Long id;
    private String proName;
    private String proPrice;
    private String proMfg;
    private String proExp;
    private String proDescription;
}
