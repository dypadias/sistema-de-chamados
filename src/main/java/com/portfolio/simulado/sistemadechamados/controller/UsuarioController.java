package com.portfolio.simulado.sistemadechamados.controller;

import com.portfolio.simulado.sistemadechamados.model.Usuario;
import com.portfolio.simulado.sistemadechamados.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // Diz ao Spring que esta é uma API REST
@RequestMapping("/api/usuarios") // Todos os endpoints aqui começarão com /api/usuarios
public class UsuarioController {

    @Autowired // Pede ao Spring pelo nosso Service
    private UsuarioService usuarioService;

    // Endpoint para CRIAR um usuário
    // POST http://localhost:8080/api/usuarios
    @PostMapping
    public ResponseEntity<Usuario> criarUsuario(@RequestBody Usuario usuario) {
        Usuario novoUsuario = usuarioService.criarUsuario(usuario);
        return new ResponseEntity<>(novoUsuario, HttpStatus.CREATED);
    }
}