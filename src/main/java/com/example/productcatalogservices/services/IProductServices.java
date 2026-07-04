package com.example.productcatalogservices.services;

import com.example.productcatalogservices.models.Product;
import java.util.List;
public interface IProductServices {
    Product getProductById(Long id);
    List<Product> getAllProducts();
    Product createProduct(Product product);
    Product replaceProduct(Long id, Product input);
}
