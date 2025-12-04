package com.example.testejwt.dto;

import lombok.Data; // Se você estiver usando Lombok

@Data // Gera getters, setters, toString, etc., se usando Lombok
public class RegisterRequest {
    
    private String username;
    private String password;

    // Se você NÃO estiver usando Lombok, adicione manualmente:
    /*
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
    // ... e os setters se necessário, ou use os construtores
    */
}
