package com.example.productcatalogservices.Controllers;


import com.example.productcatalogservices.dtos.ProductDto;
import com.example.productcatalogservices.models.Category;
import com.example.productcatalogservices.models.Product;
import com.example.productcatalogservices.services.IProductServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private IProductServices productServices;

    @GetMapping
    public List<ProductDto> getAllProducts(){
        ProductDto productDto = new ProductDto();
        productDto.setId(2L);
        productDto.setName("I phone S6");
        List<ProductDto> productDtoList = new ArrayList<>();
        productDtoList.add(productDto);
        return productDtoList;
    }

    @GetMapping("/{id}/{name}")
    public ProductDto getProductByIdName(@PathVariable Long id,@PathVariable String name){
        ProductDto productDto = new ProductDto();
        productDto.setId(id);
        productDto.setName(name);
        return productDto;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id){
        if(id <= 0){
            return new ResponseEntity<>(null,HttpStatus.BAD_REQUEST);
        }
        Product product = productServices.getProductById(id);
        if(product == null){
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
        ProductDto productDto = from(product);
        return new ResponseEntity<>(productDto,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> replaceProduct(@PathVariable Long id,
                                     @RequestBody ProductDto productDto){
        if(id<=0){
            return new ResponseEntity<>(null,HttpStatus.BAD_REQUEST);
        }
        Product inputProduct = from(productDto);
        Product outputProduct = productServices.replaceProduct(id,inputProduct);
        if(outputProduct == null){
            return  new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        ProductDto response = from(outputProduct);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PostMapping
    public ProductDto createProduct(@RequestBody ProductDto productDto){
        return productDto;
    }

    private ProductDto from(Product product) {
        ProductDto productDto = new ProductDto();
        productDto.setName(product.getName());
        productDto.setId(product.getId());
        productDto.setDescription(product.getDescription());
        productDto.setPrice(product.getPrice());
        productDto.setImgUrl(product.getImgUrl());
        if(product.getCategory() != null) {
            Category categoryDto = new Category();
            categoryDto.setDescription(product.getCategory().getDescription());
            categoryDto.setName(product.getCategory().getName());
            categoryDto.setId(product.getCategory().getId());
            productDto.setCategory(categoryDto);
        }

        return productDto;
    }

    private Product from(ProductDto productDto) {
        Product product = new Product();
        product.setId(productDto.getId());
        product.setName(productDto.getName());
        product.setPrice(productDto.getPrice());
        product.setImgUrl(productDto.getImgUrl());
        product.setDescription(productDto.getDescription());
        if(productDto.getCategory() != null) {
            Category category = new Category();
            category.setName(productDto.getCategory().getName());
            category.setId(productDto.getCategory().getId());
            product.setCategory(category);
        }
        return product;
    }
}
