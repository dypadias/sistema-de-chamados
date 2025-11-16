package com.portfolio.simulado.sistemadechamados.service;

import com.portfolio.simulado.sistemadechamados.model.Usuario;
import com.portfolio.simulado.sistemadechamados.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder; // Importe o Encoder
import org.springframework.stereotype.Service;

@Service // Diz ao Spring que esta é uma classe de Lógica de Negócio
public class UsuarioService {

    @Autowired // "Injeção de Dependência": O Spring nos dá o Repository
    private UsuarioRepository usuarioRepository;

    @Autowired // O Spring nos dará o Encoder que configuramos (Passo 7)
    private PasswordEncoder passwordEncoder;

    // Lógica de Negócio: Criar um usuário
    public Usuario criarUsuario(Usuario usuario) {
        // REGRA DE NEGÓCIO: Não salvar a senha em texto puro
        String senhaCriptografada = passwordEncoder.encode(usuario.getSenha());
        usuario.setSenha(senhaCriptografada);

        // Salva o usuário no banco (o repository faz a mágica)
        return usuarioRepository.save(usuario);
    }
}