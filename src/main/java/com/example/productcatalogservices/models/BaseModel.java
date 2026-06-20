package com.example.productcatalogservices.models;

import lombok.Getter;
import lombok.Setter;

import javax.xml.crypto.Data;

@Setter
@Getter
public abstract class BaseModel {
    private long id;
    private Data createdAt;
    private  Data lastUpdatedAt;
    private State state;
}
