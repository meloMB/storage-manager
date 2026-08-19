package com.example.storage_mangment.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponce {


    private String token;
    private String tokenType = "Bearer";

    public AuthResponce(String token){
        this.token = token;
    }
}
