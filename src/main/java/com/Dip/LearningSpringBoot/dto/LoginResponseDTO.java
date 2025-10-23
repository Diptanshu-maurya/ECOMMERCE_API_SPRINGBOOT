package com.Dip.LearningSpringBoot.dto;


import jakarta.persistence.Entity;


public class LoginResponseDTO {

    private String jwt;
    private String username;


    public LoginResponseDTO(String jwt, String username) {
        this.jwt = jwt;
        this.username = username;
    }

    public LoginResponseDTO() {
    }

    public String getJwt() {
        return jwt;
    }

    public void setJwt(String jwt) {
        this.jwt = jwt;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }


}
