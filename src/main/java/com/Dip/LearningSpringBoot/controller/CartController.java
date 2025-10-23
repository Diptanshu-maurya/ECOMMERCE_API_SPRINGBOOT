package com.Dip.LearningSpringBoot.controller;

import com.Dip.LearningSpringBoot.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

     private CartService cartService;

     public CartController(CartService cartService){
         this.cartService=cartService;
     }
     @PutMapping("/addToCart/{id}")
     public String addProductToTheCart(@PathVariable Long id){
         System.out.println("inside cartcontroller");
           return cartService.addProductToTheCart(id);
     }

    @DeleteMapping("/removeFromCart/{id}")
    public String removeProductFromTheCart(@PathVariable Long id){
        return cartService.removeProductFromTheCart(id);
    }

    @GetMapping("/getAllProductFromTheCart")
    public ResponseEntity<?> getAllProductFromTheCart(){

         return ResponseEntity.ok().body(cartService.getAllCartItems());
    }



}
