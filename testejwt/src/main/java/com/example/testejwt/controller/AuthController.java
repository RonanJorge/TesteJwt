package com.example.testejwt.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.testejwt.dto.LoginRequest;
import com.example.testejwt.dto.RegisterRequest;
import com.example.testejwt.model.User;
import com.example.testejwt.service.CustomUserDetailsService;
import com.example.testejwt.service.JwtService;
import com.example.testejwt.service.UserService;

import lombok.RequiredArgsConstructor;


// AuthController.java - CÓDIGO CORRIGIDO
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService; // <--- NOVO
    
    // ... endpoint register ...

    // Endpoint para Login
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest loginRequest) {
        
        // 1. Autentica o usuário
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
        );
        
        // 2. Busca o objeto UserDetails autenticado
        final UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequest.getUsername());

        // 3. Gera o JWT, passando o UserDetails
        return jwtService.generateToken(userDetails); // <-- CORRETO
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest registerRequest) {
        // 1. Cria a entidade User a partir do DTO
        User newUser = new User();
        newUser.setUsername(registerRequest.getUsername());
        newUser.setPassword(registerRequest.getPassword()); // A senha será codificada no UserService

        // 2. Salva o usuário no banco (o UserService deve usar o PasswordEncoder aqui)
        userService.registerUser(newUser); // Supondo que você tenha um método registerUser no UserService

        return ResponseEntity.ok("User registered successfully"); // Retorna 200 OK
    }
    
}

