package com.example.productcatalogservices.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Product extends BaseModel{
    private String name;
    private String description;
    private  Double price;
    private  String imgUrl;
    private Category category;
    private Boolean isPrimeSaleSpecific;
}
