package com.example.com3AS1.Requests;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
public class SignupRequest {
    @NotBlank(message = "Username cannot be blank")
    @Size(min = 3 , max = 20 ,message = "email must be between 3 and 20 characters")
    String username;

    @NotBlank(message = "Username cannot be blank")
    @Email(message = "Email should be valid")
    @Size(min = 3 , max = 50 ,message = "email must be between 3 and 50 characters")
    String email;

    @NotBlank(message = "Username cannot be blank")
    @Size(min = 6 , max = 100 ,message = "email must be between 6 and 100 characters")
    String password;
    @NotBlank(message = "Confirm Password cannot be blank")
    String confirmpassword;
    
}
