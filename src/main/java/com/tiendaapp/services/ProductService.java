package com.tiendaapp.services;

import com.tiendaapp.exceptions.NotFoundException;
import com.tiendaapp.models.Category;
import com.tiendaapp.models.Product;
import com.tiendaapp.models.dtos.ProductDto;
import com.tiendaapp.repository.CategoryRepository;
import com.tiendaapp.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public List<ProductDto> findAllWithCategory() {
        return productRepository.findAll().stream().map(product -> {
            Category category = categoryRepository.findById(product.getCategoryId())
                    .orElse(null);
            return ProductDto.builder()
                    .id(product.getId())
                    .name(product.getName())
                    .price(product.getPrice())
                    .stock(product.getStock())
                    .category(category)
                    .build();
        }).toList();
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }


    public Product save(Product product) {
        if (!categoryRepository.existsById(product.getCategoryId())) {
            throw new NotFoundException("La categoría no existe: " + product.getCategoryId());
        }
        return productRepository.save(product);
    }
}