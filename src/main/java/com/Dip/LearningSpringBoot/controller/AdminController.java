package com.Dip.LearningSpringBoot.controller;

import com.Dip.LearningSpringBoot.entity.Customer;
import com.Dip.LearningSpringBoot.entity.Seller;
import com.Dip.LearningSpringBoot.entity.User;
import com.Dip.LearningSpringBoot.repository.CustomerRepository;
import com.Dip.LearningSpringBoot.repository.SellerRepository;
import com.Dip.LearningSpringBoot.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")

public class AdminController {
    private UserRepository userRepository;
    private CustomerRepository customerRepository;
    private SellerRepository sellerRepository;

    public AdminController(UserRepository userRepository,CustomerRepository customerRepository,SellerRepository sellerRepository){
        this.userRepository=userRepository;
        this.customerRepository=customerRepository;
        this.sellerRepository=sellerRepository;
    }


    @PutMapping("/changeRoleToSeller/{id}")
    public String changeRoleToSeller(@PathVariable Long id){

        User user=userRepository.findById(id).orElseThrow();
        Customer customer=customerRepository.findById(id).orElseThrow();
        customerRepository.deleteById(id);
        String role=String.valueOf(user.getRole());
        if(role.equals("SELLER")){

            throw new RuntimeException("User is already a seller");

        }
        user.setRole(User.Role.SELLER);
        User savedUser=userRepository.save(user);

        Seller seller=new Seller();
        seller.setUser(savedUser);
        seller.setAddress(customer.getAddress());
        seller.setEmail(customer.getEmail());
        seller.setPhone(customer.getPhone());
        sellerRepository.save(seller);



        return "Role updated succesfully";

    }
}
