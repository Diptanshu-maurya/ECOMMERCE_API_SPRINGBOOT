package com.Dip.LearningSpringBoot.service;

import com.Dip.LearningSpringBoot.dto.CategoryDTO;
import com.Dip.LearningSpringBoot.entity.Category;
import com.Dip.LearningSpringBoot.exception.CategoryAlreadyExists;
import com.Dip.LearningSpringBoot.exception.CategoryNotFound;
import com.Dip.LearningSpringBoot.mapper.CategoryMapper;
import com.Dip.LearningSpringBoot.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    //create category
    public CategoryDTO createCategory(CategoryDTO categoryDTO){

        Optional<Category> optionalCategory =categoryRepository.findByName(categoryDTO.getName());
        if(optionalCategory.isPresent()){
            throw  new CategoryAlreadyExists("Category: "+ categoryDTO.getName() +" already exists");
        }

       Category category=CategoryMapper.toCategory((categoryDTO));

       category=categoryRepository.save(category);

       return CategoryMapper.toCategoryDTO((category));



    }
    public List<CategoryDTO> getAllCategory(){
        List<Category> categoryList=categoryRepository.findAll();
        System.out.println("categorylist"+categoryList);
        List<CategoryDTO> categoryDTOList=new ArrayList<>();
        for(Category category:categoryList){
            categoryDTOList.add(CategoryMapper.toCategoryDTO(category));
        }

        return categoryDTOList;
    }
    public CategoryDTO getCategoryById(Long id){
       Category category= categoryRepository.findById(id)
               .orElseThrow( ()-> new CategoryNotFound("Category not found") );

       return CategoryMapper.toCategoryDTO(category);
    }
    public String deleteCategoryById(Long id){

        Category category= categoryRepository.findById(id)
                .orElseThrow( ()-> new CategoryNotFound("Category not found") );

        categoryRepository.deleteById(id);



        return "Category" +id + "deleted successfully";

    }
}
