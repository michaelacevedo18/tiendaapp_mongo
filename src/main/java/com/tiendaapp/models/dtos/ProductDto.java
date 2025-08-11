package com.tiendaapp.models.dtos;

import com.tiendaapp.models.Category;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDto {
    private String id;
    private String name;
    private Double price;
    private Integer stock;
    private Category category;
}
