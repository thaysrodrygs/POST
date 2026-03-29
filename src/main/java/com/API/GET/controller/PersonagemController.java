package com.API.GET.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController // Define que esta classe é um controlador REST para gerenciar rotas
@RequestMapping("/api/v1") // Define o caminho base da URL para este controller
public class PersonagemController {

    // Define o endpoint para o método GET
    @GetMapping("/personagens-favoritos")
    public ResponseEntity<String> buscarPersonagem() {
        // Instancia o RestTemplate para realizar chamadas a APIs externas
        RestTemplate restTemplate = new RestTemplate();
        
        // Define a URL da SWAPI buscando um personagem específico (ID 1)
        String url = "https://swapi.dev/api/people/4/";
        
        // Realiza a requisição GET e armazena o corpo da resposta em uma String
        String resposta = restTemplate.getForObject(url, String.class);
        
        // Retorna a resposta recebida com o status HTTP 200 (OK)
        return ResponseEntity.ok(resposta);
    }
}