package com.Dip.LearningSpringBoot.dto;

import com.Dip.LearningSpringBoot.entity.Product;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


public class CategoryDTO {

    private Long id;

    public String getName() {
        return name;
    }

    public CategoryDTO(String name, List<ProductDTO> products, Long id) {
        this.name = name;
        this.products = products;
        this.id = id;
    }

    public CategoryDTO() {
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public CategoryDTO(Long id, String name, List<ProductDTO> products) {
        this.id = id;
        this.name = name;
        this.products = products;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<ProductDTO> getProducts() {
        return products;
    }

    public void setProducts(List<ProductDTO> products) {
        this.products = products;
    }

    private String name;
    private List<ProductDTO> products;
}
