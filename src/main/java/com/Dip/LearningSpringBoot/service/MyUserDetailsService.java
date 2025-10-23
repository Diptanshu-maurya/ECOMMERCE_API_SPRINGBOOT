package com.Dip.LearningSpringBoot.service;

import com.Dip.LearningSpringBoot.dto.LoginResponseDTO;
import com.Dip.LearningSpringBoot.dto.SignupRequestDTO;
import com.Dip.LearningSpringBoot.dto.SignupResponseDTO;
import com.Dip.LearningSpringBoot.dto.UserDTO;
import com.Dip.LearningSpringBoot.entity.Customer;
import com.Dip.LearningSpringBoot.entity.User;
import com.Dip.LearningSpringBoot.repository.CustomerRepository;
import com.Dip.LearningSpringBoot.repository.UserRepository;
import com.Dip.LearningSpringBoot.security.AuthUtil;
import com.Dip.LearningSpringBoot.security.JwtUtil;
import com.Dip.LearningSpringBoot.security.UserPrinciple;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class MyUserDetailsService{


    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    private AuthenticationManager authenticationManager;



    private AuthUtil authUtil;

    private CustomerRepository customerRepository;

    @Autowired
    public MyUserDetailsService(UserRepository userRepository,
                                AuthenticationManager authenticationManager,
             AuthUtil authUtil,CustomerRepository customerRepository) {
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;

        this.authUtil=authUtil;
        this.customerRepository=customerRepository;
    }





    public SignupResponseDTO createUser(SignupRequestDTO signupRequestDTO){

//        if (signupRequestDTO.getName() == null || signupRequestDTO.getName().trim().isEmpty()) {
//            throw new IllegalArgumentException("Name is required");
//        }
//
//        if (signupRequestDTO.getEmail() == null || signupRequestDTO.getEmail().trim().isEmpty()) {
//            throw new IllegalArgumentException("Email is required");
//        }
//
//        if (signupRequestDTO.getPassword() == null || signupRequestDTO.getPassword().trim().isEmpty()) {
//            throw new IllegalArgumentException("Password is required");
//        }
         User user=userRepository.findByUsername(signupRequestDTO.getUsername()).orElse(null);
         if(user!=null){
            throw new BadCredentialsException("User Already exits");
         }

         User newUser=new User();
         newUser.setUsername(signupRequestDTO.getUsername());
         newUser.setPassword(passwordEncoder.encode(signupRequestDTO.getPassword()));
         User savedUser=userRepository.save(newUser);
         Customer customer=new Customer();
         customer.setUser(savedUser);
         customer.setAddress(signupRequestDTO.getAddress());
         customer.setEmail(signupRequestDTO.getEmail());
         customer.setPhone(signupRequestDTO.getPhone());

        customerRepository.save(customer);




        //    user.setPassword(new BCryptPasswordEncoder().encode(user.getPassword()));
        return new SignupResponseDTO(savedUser.getId(),savedUser.getUsername(),"Signup Succesful");


    }
    public LoginResponseDTO loginUser(String username ,String password){

        Authentication authentication=authenticationManager.authenticate
                (new UsernamePasswordAuthenticationToken(username,password));

        UserDetails userDetails=(UserDetails) authentication.getPrincipal();

        User user=userRepository.findByUsername(userDetails.getUsername()).orElse(null);


        String token=authUtil.generateAccessToken(user);

//      List<String> roles =authentication.getAuthorities().stream().map(
//               GrantedAuthority::getAuthority).toList();
//
//        String token=jwtUtil.generateToken(userDetails.getUsername(),roles);

        return new LoginResponseDTO(token,userDetails.getUsername());



    }




}
