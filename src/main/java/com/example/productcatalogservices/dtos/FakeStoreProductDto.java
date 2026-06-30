package com.example.productcatalogservices.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FakeStoreProductDto {
    private  String title;
    private Long id;
    private String description;
    private  Double price;
    private  String image;
    private String category;
}
