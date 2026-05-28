package com.shoppi.store.service;

import org.springframework.stereotype.Service;

import com.shoppi.store.dto.MessageResponseDTO;
import com.shoppi.store.dto.RegisterRequestDTO;
import com.shoppi.store.entity.Users;
import com.shoppi.store.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    
    private final UserRepository userRepository;


    public MessageResponseDTO createUser(RegisterRequestDTO request){

        MessageResponseDTO response = new MessageResponseDTO();

        response.setMessage("Usuario creado correctamente");


        Users user = new Users();
        user.setName(request.getName());
        user.setLastname(request.getLastName());
        user.setAge(request.getAge());
        userRepository.save(user);


        return response;
    }
}
