package com.Dip.LearningSpringBoot.service;

import com.Dip.LearningSpringBoot.dto.ProductDTO;
import com.Dip.LearningSpringBoot.entity.Category;
import com.Dip.LearningSpringBoot.entity.Product;
import com.Dip.LearningSpringBoot.exception.CategoryNotFound;
import com.Dip.LearningSpringBoot.mapper.ProductMapper;
import com.Dip.LearningSpringBoot.repository.CategoryRepository;
import com.Dip.LearningSpringBoot.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {


    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;
    public ProductService(ProductRepository productRepository,CategoryRepository categoryRepository){
        this.productRepository=productRepository;
        this.categoryRepository=categoryRepository;
    }
    public List<ProductDTO> getAllProduct(){
        List<Product> productList =productRepository.findAll();
        List<ProductDTO> productDTOList=new ArrayList<>();
        for(Product product:productList){
             productDTOList.add( ProductMapper.toProductDTO(product));
        }
        return productDTOList;
    }
    public ProductDTO getProductById(Long id){
        Product product =productRepository.findById(id)
                .orElseThrow( ()->new CategoryNotFound("Product not found") );

        return ProductMapper.toProductDTO(product);
    }
    public String deleteProductById(Long id){

         Product product=productRepository.findById(id)
                 .orElseThrow( ()-> new RuntimeException("Product not found"));


                productRepository.deleteById(id);
                return "product "+id+ " deleted successfully ";
    }

    public ProductDTO createProduct(ProductDTO productDTO){

         // name,desc,price,categoryId
        // check if category available
        Category category=categoryRepository.findById(productDTO.getCategoryId())
                 .orElseThrow( ()-> new CategoryNotFound("Category not found!!") );
        Product product= ProductMapper.toProduct(productDTO,category);

       product= productRepository.save(product);
       return ProductMapper.toProductDTO(product);

    }
    public ProductDTO updateProduct(Long id,ProductDTO productDTO){
        Product product=productRepository.findById(id)
                .orElseThrow( ()-> new RuntimeException("Product not found"));

        Category category=categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow( ()-> new RuntimeException("Category not found") );

        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);

        productRepository.save(product);
        return  ProductMapper.toProductDTO(product);

    }



}
