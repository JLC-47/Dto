package com.shoppi.store.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.shoppi.store.dto.MessageResponseDTO;
import com.shoppi.store.dto.RegisterRequestDTO;
import com.shoppi.store.service.UserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    
    private final UserService userService;


    @PostMapping("/create")
    public MessageResponseDTO createUser(@RequestBody RegisterRequestDTO request){
        MessageResponseDTO response = userService.createUser(request);
        return response;
    }
}
