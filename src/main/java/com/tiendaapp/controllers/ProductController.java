package com.tiendaapp.controllers;

import com.tiendaapp.models.Product;
import com.tiendaapp.models.dtos.ProductDto;
import com.tiendaapp.services.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public List<ProductDto> getAllProducts() {
        return productService.findAllWithCategory();
    }

    @PostMapping
    public Product createProduct(@Valid @RequestBody Product product) {
        System.out.println(product);
        return productService.save(product);
    }

    //@GetMapping
    //public List<Product> getAllProducts() {
        //   return productService.findAll();
        //}
}
