package com.login.service;

import com.login.dto.LoginDTO;
import com.login.dto.RegisterDTO;
import com.login.dto.ResponseDTO;
import org.springframework.stereotype.Service;

@Service
public interface LoginService {
    ResponseDTO registerUser(RegisterDTO registerDTO);

    ResponseDTO loginUser(LoginDTO loginDTO);
}
