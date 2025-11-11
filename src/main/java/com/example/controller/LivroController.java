package com.example.controller;

import com.example.model.Livro;
import com.example.repo.LivroRepo;
import java.util.List;

public class LivroController {

    private LivroRepo repo = new LivroRepo();

    public void salvar(Livro livro) {
        repo.salvar(livro);
    }

    public Livro buscar(Long id) {
        return repo.buscar(id);
    }

    public List<Livro> listar() {
        return repo.listar();
    }

    public void remover(Long id) {
        repo.remover(id);
    }
}
