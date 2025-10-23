package com.Dip.LearningSpringBoot.security;

import com.Dip.LearningSpringBoot.entity.User;
import com.Dip.LearningSpringBoot.repository.UserRepository;
import com.Dip.LearningSpringBoot.service.CustomUserDetailService;
import com.Dip.LearningSpringBoot.service.MyUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private UserRepository userRepository;
    private AuthUtil authUtil;
    private CustomUserDetailService customUserDetailService;

    @Autowired
    public JwtAuthFilter(UserRepository userRepository, AuthUtil authUtil, CustomUserDetailService customUserDetailService) {
        this.userRepository = userRepository;
        this.authUtil = authUtil;
        this.customUserDetailService = customUserDetailService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String requestHeader=request.getHeader("Authorization");
        if(requestHeader==null || !requestHeader.startsWith("Bearer ")){
            filterChain.doFilter(request,response);
            return;
        }
        String token=requestHeader.substring(7);
        System.out.println("token:"+token);
        String username=authUtil.getUsernameFromToken(token);

        if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null){
            //User user=userRepository.findByUsername(username).orElseThrow();
            UserDetails userDetails= customUserDetailService.loadUserByUsername(username);
            UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken=
                    new UsernamePasswordAuthenticationToken
                    (userDetails,null, userDetails.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);

        }
        filterChain.doFilter(request,response);


    }
}
