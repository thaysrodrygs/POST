package com.API.GET.controller; // Ajustado para o pacote correto da sua pasta

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/v1")
public class FilmeController {

    @PostMapping("/filmes")
    public ResponseEntity<Object> adicionarFilme(@RequestBody Filme novoFilme) {
        
        // Validação: Se o título for nulo ou vazio, retorna Erro 400 (Bad Request)
        if (novoFilme.getTitulo() == null || novoFilme.getTitulo().isEmpty()) {
            return ResponseEntity.badRequest().body("Erro: O título do filme é obrigatório!");
        }

        // Se estiver tudo certo, retorna o filme criado com Status 201 (Created)
        return ResponseEntity.status(HttpStatus.CREATED).body(novoFilme);
    }
}