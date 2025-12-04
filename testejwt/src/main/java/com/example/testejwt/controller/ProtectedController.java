package com.example.testejwt.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//ProtectedController.java
@RestController
@RequestMapping("/api/products") // Rota protegida
public class ProtectedController {

 @GetMapping
 public String getProducts() {
     return "Lista de produtos (Acesso liberado via JWT)";
 }
}
