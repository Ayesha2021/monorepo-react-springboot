package com.org.validationfm.controller;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequest(
    @NotBlank(message="Name is Required") 
    String name,

    @NotBlank(message="Provide Valid Email Address.")  
    @Email
    String email
) {

}