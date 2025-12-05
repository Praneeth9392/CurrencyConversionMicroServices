package com.sathya.spring.jwt.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sathya.spring.jwt.jwtutils.JwtUtils;
import com.sathya.spring.jwt.model.LoginDetails;

@RestController
public class JwtController {

    @PostMapping("/api/v1/login")
    public ResponseEntity<String> loginCheck(@RequestBody LoginDetails details) {

        if (details.getUsername().equals("praneeth") 
                && details.getPassword().equals("Praneeth@123")) {

            String token = JwtUtils.generateToken(details.getUsername());

            return ResponseEntity.status(HttpStatus.OK)
            		.header("Authorization", "Login Successful. Use the token in Authorization header.")  // ✅ Send token in header (correct)
            		.body(token);

        } 
        else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                 .body("Invalid Credentials.");
        }
    }
    
    
    @GetMapping("/greeting")
    public String greeting(){
    	return "after succesfull sucess token valiadtion done";
    }

}
                                                                 