package com.example;

import com.example.controller.LivroController;
import com.example.controller.UsuarioController;
import com.example.model.Livro;
import com.example.model.Usuario;

import javax.swing.*;
import java.text.SimpleDateFormat;

public class Main {

    private static LivroController livroController = new LivroController();
    private static UsuarioController usuarioController = new UsuarioController();

    public static void main(String[] args) {

        String[] opcoes = {
                "Cadastrar Livro",
                "Cadastrar Usuário",
                "Sair"
        };

        int opcao = 0;

        while (opcao != 2) {

            opcao = JOptionPane.showOptionDialog(
                    null,
                    "Escolha uma opção:",
                    "Teste de Salvamento",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opcoes,
                    opcoes[0]
            );

            switch (opcao) {
                case 0:
                    salvarLivro();
                    break;

                case 1:
                    salvarUsuario();
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Encerrando...");
                    return;
            }
        }
    }

    private static void salvarLivro() {
        try {
            String titulo = JOptionPane.showInputDialog("Título:");
            String tema = JOptionPane.showInputDialog("Tema:");
            String autor = JOptionPane.showInputDialog("Autor:");
            String isbn = JOptionPane.showInputDialog("ISBN:");
            String dt = JOptionPane.showInputDialog("Data Publicação (dd/MM/yyyy):");
            String qtd = JOptionPane.showInputDialog("Quantidade:");

            Livro l = new Livro();
            l.setTitulo(titulo);
            l.setTema(tema);
            l.setAutor(autor);
            l.setIsbn(isbn);

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            l.setDataPublicacao(sdf.parse(dt));

            l.setQuantidade(Integer.parseInt(qtd));
  

            JOptionPane.showMessageDialog(null, "Livro salvo!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        }
    }


    private static void salvarUsuario() {
        try {
            String nome = JOptionPane.showInputDialog("Nome:");
            String sexo = JOptionPane.showInputDialog("Sexo:");
            String celular = JOptionPane.showInputDialog("Celular:");
            String email = JOptionPane.showInputDialog("Email:");

            Usuario u = new Usuario();
            u.setNome(nome);
            u.setSexo(sexo);
            u.setCelular(celular);
            u.setEmail(email);

            usuarioController.salvar(u);

            JOptionPane.showMessageDialog(null, "Usuário salvo!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage());
        }
    }
}
