package com.example.productcatalogservices.Controllers;

import com.example.productcatalogservices.dtos.ProductDto;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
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
    public ProductDto getProductById(@PathVariable Long id,@PathVariable String name){
        ProductDto productDto = new ProductDto();
        productDto.setId(id);
        productDto.setName(name);
        return productDto;
    }

    @PostMapping
    public ProductDto createProduct(@RequestBody ProductDto productDto){
        return productDto;
    }
}
