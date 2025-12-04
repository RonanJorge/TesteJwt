package com.example.testejwt.dto;


import lombok.Data; // Importa as anotações do Lombok
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data // Gera Getters, Setters, toString, equals e hashCode
@NoArgsConstructor // Gera o construtor sem argumentos
@AllArgsConstructor // Gera o construtor com todos os argumentos
public class LoginRequest {
    
    private String username;
    private String password;
}