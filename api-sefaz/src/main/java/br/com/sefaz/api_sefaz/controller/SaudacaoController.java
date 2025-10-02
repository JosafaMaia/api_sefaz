package br.com.sefaz.api_sefaz.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/saudacao")
public class SaudacaoController {

    @GetMapping
    public String saudar() {
        return "Olá, mundo! Esta é minha primeira API REST com Spring Boot!";
    }
}
