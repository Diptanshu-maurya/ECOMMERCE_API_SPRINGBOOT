package com.Dip.LearningSpringBoot.controller;

import com.Dip.LearningSpringBoot.dto.CategoryDTO;
import com.Dip.LearningSpringBoot.dto.ProductDTO;
import com.Dip.LearningSpringBoot.service.CategoryService;
import com.Dip.LearningSpringBoot.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/product")
@AllArgsConstructor
public class ProductController {

    private ProductService productService;
    private CategoryService categoryService;

    @GetMapping
    public List<ProductDTO> getAllProduct(){

        System.out.println("get all product");

        return productService.getAllProduct();
    }
    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable Long id){

        return productService.getProductById(id);

    }
    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @DeleteMapping("/{id}")
    public String deleteProductById(@PathVariable Long id){
       return productService.deleteProductById(id);
    }

    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @PostMapping
    public ResponseEntity<?>  createProduct(@RequestBody ProductDTO productDTO){

//        try{
//            ProductDTO savedProduct = productService.createProduct(productDTO);
//            return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
//
//
//        }catch (Exception ex){
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
//        }
        ProductDTO savedProduct = productService.createProduct(productDTO);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);


    }
    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @PutMapping("/{id}")
    public  ProductDTO updateProduct(@PathVariable Long id,@RequestBody ProductDTO productDTO){
        return productService.updateProduct(id,productDTO);
    }

}
