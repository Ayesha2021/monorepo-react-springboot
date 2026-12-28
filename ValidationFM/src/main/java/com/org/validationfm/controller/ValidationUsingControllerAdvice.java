package com.org.validationfm.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;


@RestController 
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"}) 
//@RequestMapping("/users") 
public class ValidationUsingControllerAdvice{

 @GetMapping("/user")
 public String getMethodName() {
     return "Default Reposne";
 }
 
 public String postMethodName(@RequestBody String entity) {
     
     
     return "Get Request from User Validation Controller";
 }
 
 @PostMapping("/createuser")
 public ResponseEntity<Map<String,String>>createUser(@Valid @RequestBody UserRequest request){
       Map<String, String> response = Map.of(
            "message", "User created successfully",
            "name", request.name(),
            "email", request.email()
        );
         return ResponseEntity.status(HttpStatus.CREATED).body(response);

}


}