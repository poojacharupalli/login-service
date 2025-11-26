package com.login.controller;

import com.login.dto.LoginDTO;
import com.login.dto.RegisterDTO;
import com.login.dto.ResponseDTO;
import com.login.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")

public class LoginController {
    @Autowired
    private LoginService loginService;
    @PostMapping("/register")
public ResponseEntity<ResponseDTO> register(@RequestBody RegisterDTO registerDTO){

        return new ResponseEntity<>(loginService.registerUser(registerDTO), HttpStatus.CREATED);



    }

    @PostMapping("/login")
    public ResponseEntity<ResponseDTO> loginUser(@RequestBody LoginDTO loginDTO){

        return new ResponseEntity<>(loginService.loginUser(loginDTO),HttpStatus.OK);

    }

}
