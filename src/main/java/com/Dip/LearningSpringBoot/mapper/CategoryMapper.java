package com.Dip.LearningSpringBoot.mapper;

import com.Dip.LearningSpringBoot.dto.CategoryDTO;
import com.Dip.LearningSpringBoot.dto.ProductDTO;
import com.Dip.LearningSpringBoot.entity.Category;
import com.Dip.LearningSpringBoot.entity.Product;

import java.util.ArrayList;
import java.util.List;

public class CategoryMapper {

    public static Category toCategory(CategoryDTO categoryDTO){
        Category category=new Category();
        category.setName(categoryDTO.getName());
        return category;
    }
    public static CategoryDTO toCategoryDTO(Category category){
        if(category==null){
            return null;
        }
        CategoryDTO categoryDTO=new CategoryDTO();
        categoryDTO.setId(category.getId());
        categoryDTO.setName(category.getName());

        List<Product> products=category.getProducts();
        List<ProductDTO> productDTOList=new ArrayList<>();

            for(Product product:products){
                productDTOList.add(ProductMapper.toProductDTO(product));
            }





       categoryDTO.setProducts(productDTOList);

        return categoryDTO;

    }
}
