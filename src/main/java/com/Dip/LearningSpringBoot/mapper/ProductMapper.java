package com.Dip.LearningSpringBoot.mapper;

import com.Dip.LearningSpringBoot.dto.ProductDTO;
import com.Dip.LearningSpringBoot.entity.Category;
import com.Dip.LearningSpringBoot.entity.Product;

public class ProductMapper {

    //entity to DTO
    public static ProductDTO toProductDTO(Product product){
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory().getId()

        );
    }
    // dto to entity

    public static Product toProduct(ProductDTO productDTO, Category category){
        Product product=new Product();
      //  product.getId(productDTO.getId());
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);

        return product;
    }
}
