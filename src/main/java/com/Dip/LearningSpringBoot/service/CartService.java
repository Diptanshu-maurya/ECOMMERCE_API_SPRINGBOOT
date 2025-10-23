package com.Dip.LearningSpringBoot.service;

import com.Dip.LearningSpringBoot.dto.CartItemDTO;
import com.Dip.LearningSpringBoot.dto.ProductDTO;
import com.Dip.LearningSpringBoot.entity.*;
import com.Dip.LearningSpringBoot.repository.*;
import com.Dip.LearningSpringBoot.security.UserPrinciple;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class CartService {
    private ProductRepository productRepository;
    private CartItemRepository cartItemRepository;
    private CartRepository cartRepository;
    private CustomerRepository customerRepository;
    private UserRepository userRepository;

    @Autowired
    public CartService(ProductRepository productRepository, CartItemRepository cartItemRepository, CartRepository cartRepository,CustomerRepository customerRepository,UserRepository userRepository) {
        this.productRepository = productRepository;
        this.cartItemRepository = cartItemRepository;
        this.cartRepository = cartRepository;
        this.customerRepository=customerRepository;
        this.userRepository=userRepository;
    }

    public String addProductToTheCart(Long id){
        System.out.println("inside cartservice");
        Product product=productRepository.findById(id).orElseThrow( ()-> new RuntimeException("product does not exits") );
        CartItem cartItem=new CartItem();
        cartItem.setQuantity(1); //default
        cartItem.setProduct(product);
        UserPrinciple userPrinciple = (UserPrinciple) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user= userRepository.findByUsername(userPrinciple.getUsername()).orElseThrow();
       // System.out.println("user"+user);
        Customer customer=customerRepository.findByUser(user).orElseThrow();
      //  System.out.println("customer"+customer);
        Cart cart = cartRepository.findByCustomer(customer).orElseGet(() -> {
            Cart newCart = new Cart();
            newCart.setCustomer(customer);
            return cartRepository.save(newCart);
        });
      //  Cart cart=cartRepository.findByCustomer(customer).orElseThrow(()->new RuntimeException("cart not found"));
     //   List<CartItem> cartItems=cart.getCartItems();
        cartItem.setCart(cart);
        cart.getCartItems().add(cartItem);

//        cartItems.add(cartItem);
//        cartItem.setCart(cart);
//        cart.setCartItems(cartItems);

        //cartItemRepository.save(cartItem);
       // System.out.println("cartItem"+cartItems);
        //cartRepository.save(cart);
        cartRepository.save(cart);
        cartItemRepository.save(cartItem);
        customer.setCart(cart);     //maintain bidirectional consistency
       // customerRepository.save(customer);

         return "Product added into cart successfully";


    }
    public String removeProductFromTheCart(Long id){
        Product product=productRepository.findById(id).orElseThrow( ()->new RuntimeException("Product does not exits") );

        UserPrinciple userPrinciple = (UserPrinciple) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user= userRepository.findByUsername(userPrinciple.getUsername()).orElseThrow();
        Customer customer=customerRepository.findByUser(user).orElseThrow();

        Cart cart=cartRepository.findByCustomer(customer).orElseThrow();

        CartItem itemToRemove = cart.getCartItems().stream()
                .filter(ci -> ci.getProduct().getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found in cart"));

        cart.getCartItems().remove(itemToRemove);
        cartItemRepository.delete(itemToRemove);
        customer.setCart(cart);

        cartRepository.save(cart);




        return "Product deleted from the cart successfully";


    }
    public List<CartItemDTO> getAllCartItems(){
        UserPrinciple userPrinciple = (UserPrinciple) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user= userRepository.findByUsername(userPrinciple.getUsername()).orElseThrow();
        Customer customer=customerRepository.findById(user.getId()).orElseThrow();
        Cart cart=cartRepository.findByCustomer(customer).orElseThrow();
        List<CartItem> cartItems=cart.getCartItems();
        List<CartItemDTO> list=new ArrayList<>();
          for(CartItem cartItem:cartItems){
              Product p=cartItem.getProduct();
              ProductDTO productDTO=new ProductDTO(
                        p.getId(),
                        p.getName(),
                        p.getDescription(),
                        p.getPrice(),
                        p.getCategory().getId()
              );
              CartItemDTO cartItemDTO=new CartItemDTO(
                      cartItem.getId(),
                      productDTO,
                      cartItem.getQuantity()
              );
              list.add(cartItemDTO);

          }
          return list;



    }
}
