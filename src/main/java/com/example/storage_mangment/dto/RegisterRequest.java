package com.example.storage_mangment.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "email not empty")
    @Email(message = "incorect email format")

    private String email;

    @NotBlank(message = "not null")
    @Size(min = 6, message = "more than 6")
    private String password;

}
