package com.example.controller;

import com.example.model.Usuario;
import com.example.repo.UsuarioRepo;
import java.util.List;

public class UsuarioController {

    private UsuarioRepo repo = new UsuarioRepo();

    public void salvar(Usuario usuario) {
        repo.salvar(usuario);
    }

    public Usuario buscar(Long id) {
        return repo.buscar(id);
    }

    public List<Usuario> listar() {
        return repo.listar();
    }

    public void remover(Long id) {
        repo.remover(id);
    }
}
