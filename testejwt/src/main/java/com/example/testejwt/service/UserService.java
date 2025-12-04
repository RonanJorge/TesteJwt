package com.example.testejwt.service;

import com.example.testejwt.model.User;
import com.example.testejwt.repository.UserRepository; // Supondo o nome do seu repositório
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder; // Importe o PasswordEncoder
import org.springframework.stereotype.Service;

@Service // Garante que a classe seja um Bean do Spring
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // Injeção do BCryptPasswordEncoder

    // 🚨 Este é o método que está faltando no seu UserService 🚨
    public User registerUser(User user) {
        
        // 1. Codifica a senha antes de salvar no banco
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        
        // 2. Salva o novo usuário no banco de dados
        return userRepository.save(user);
    }
    
    // ... outros métodos do UserService ...
}