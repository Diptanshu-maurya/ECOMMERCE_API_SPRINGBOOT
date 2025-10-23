package com.Dip.LearningSpringBoot.controller;

import com.Dip.LearningSpringBoot.dto.LoginResponseDTO;
import com.Dip.LearningSpringBoot.dto.SignupRequestDTO;
import com.Dip.LearningSpringBoot.dto.SignupResponseDTO;
import com.Dip.LearningSpringBoot.dto.UserDTO;
import com.Dip.LearningSpringBoot.entity.User;
import com.Dip.LearningSpringBoot.security.JwtUtil;
import com.Dip.LearningSpringBoot.service.MyUserDetailsService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private MyUserDetailsService myUserDetailsService;




    @PostMapping("/register")
    public SignupResponseDTO register( @RequestBody SignupRequestDTO signupRequestDTO){

     //   System.out.println("hye///");

        return myUserDetailsService.createUser(signupRequestDTO);

    }
    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody UserDTO userDTO){
//        System.out.println("user = " + user.getUsername() + ", pass = " + user.getPassword());
//
//        Authentication authentication =authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));

      //  System.out.println("authentication"+authentication);



//        SecurityContextHolder.getContext().setAuthentication(authentication);
//
//        List<String> roles =authentication.getAuthorities().stream().map(
//                GrantedAuthority::getAuthority).toList();
//        //User user1=(User)authentication.getPrincipal();
//
//
//        UserDetails userDetails=(UserDetails)authentication.getPrincipal();
//
//
//    //    UserDetails userDetails =myUserDetailsService.loadUserByUsername(user.getUsername());
//        String token=jwtUtil.generateToken(userDetails.getUsername(),roles);
//        LoginResponseDTO loginResponseDTO=new LoginResponseDTO(token,userDetails.getUsername());
//       return loginResponseDTO;

        return myUserDetailsService.loginUser(userDTO.getUsername(),userDTO.getPassword());



    }
}
