package com.login.service;

import com.login.config.ModelMapperConfig;
import com.login.dto.LoginDTO;
import com.login.dto.RegisterDTO;
import com.login.dto.ResponseDTO;
import com.login.entity.LoginEntity;
import com.login.repository.LoginRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
@Service


public class LoginServiceImpl implements LoginService{

    @Autowired
    private LoginRepository loginRepository;
    @Autowired
    private ModelMapper modelMapper;
    @Override
    public ResponseDTO registerUser(RegisterDTO registerDTO){
        LoginEntity s1 = modelMapper.map(registerDTO,LoginEntity.class);
        s1.setCreatedAt(LocalDate.now());
        return modelMapper.map(loginRepository.save(s1),ResponseDTO.class);

    }

    @Override
    public ResponseDTO loginUser(LoginDTO loginDTO) {
        LoginEntity s2 = loginRepository.findByEmail(loginDTO.getEmail()).
                orElseThrow(()-> new RuntimeException("email not found"));
        if(s2.getPassword().equals(loginDTO.getPassword())){
            return modelMapper.map(s2,ResponseDTO.class);
        }
            throw new RuntimeException("no details found");



    }
}
