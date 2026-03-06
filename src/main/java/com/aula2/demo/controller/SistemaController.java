package com.aula2.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class SistemaController {

@GetMapping("/saudacao/Daniel")
public String saudacao(@PathVariable String nome) {
    return "Olá, " + nome + "! Bem-vindo(a) ao Spring Boot!";
}
@GetMapping("/soma/{numero1}/{numero2}")
public int soma(@PathVariable int numero1, @PathVariable int numero2) {
    return numero1 + numero2;
}
@GetMapping("/info")
public String info() {

    String app = "Sistema de Alunos - Aula 2";
    String javaVersion = System.getProperty("java.version");
    LocalDateTime agora = LocalDateTime.now();

    return "Aplicação: " + app +
            "\nJava: " + javaVersion +
            "\nData/Hora: " + agora +
            "\nStatus: Aplicação funcionando!";
}
@GetMapping("/celsius-para-fahrenheit/{celsius}")
public double converter(@PathVariable double celsius) {
    return (celsius * 9/5) + 32;
}
}