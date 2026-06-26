package com.example.productcatalogservices.dtos;

import com.example.productcatalogservices.models.Category;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDto {
    private Long id;
    private String name;
    private String description;
    private  Double price;
    private  String imgUrl;
    private Category category;
}
