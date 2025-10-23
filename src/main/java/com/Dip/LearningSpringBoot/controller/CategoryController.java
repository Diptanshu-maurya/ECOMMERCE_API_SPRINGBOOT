package com.Dip.LearningSpringBoot.controller;

import com.Dip.LearningSpringBoot.dto.CategoryDTO;
import com.Dip.LearningSpringBoot.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private CategoryService categoryService;



    public CategoryController(CategoryService categoryService){
        this.categoryService=categoryService;
    }
    @GetMapping
    public List<CategoryDTO> getAllCategory(){

        return categoryService.getAllCategory();
    }
    @GetMapping("/{id}")
    public CategoryDTO getCategoryById(@PathVariable Long id){

        return categoryService.getCategoryById(id);
    }

    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @PostMapping
    public ResponseEntity<?> createCategory(@RequestBody CategoryDTO categoryDTO){
       // System.out.println("categoryDTO"+categoryDTO.getName());
        return  new ResponseEntity<>(categoryService.createCategory(categoryDTO),HttpStatus.CREATED);

//        try{
//            CategoryDTO savedCategoryDTO=categoryService.createCategory(categoryDTO);
//            return ResponseEntity.status(HttpStatus.CONFLICT).body(savedCategoryDTO);
//
//
//        }catch (CategoryAlreadyExists ex){
//            return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
//
//        }







    }
    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @DeleteMapping("/{id}")
    public String deleteCategoryById(@PathVariable Long id){
        return categoryService.deleteCategoryById(id);
    }



}
