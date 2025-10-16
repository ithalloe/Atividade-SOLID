package livraria;

import livraria.model.*;
import livraria.repository.*;
import livraria.service.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        LivroRepository livroRepo = new LivroRepository();
        VendaRepository vendaRepo = new VendaRepository();

        LivroService livroService = new LivroService(livroRepo);
        VendaService vendaService = new VendaService(vendaRepo);

        livroService.cadastrarLivro(new Livro("Java para Iniciantes", "Ana Silva", 89.90));
        livroService.cadastrarLivro(new Livro("POO com Java", "Carlos Souza", 99.00));

        System.out.println("=== Livros disponíveis ===");
        for (Livro l : livroService.listarLivros()) {
            System.out.println(l);
        }

        Cliente cliente = new Cliente("João", "joao@email.com");

        vendaService.realizarVenda(cliente, Arrays.asList(
                livroService.listarLivros().get(0),
                livroService.listarLivros().get(1)
        ));

        System.out.println("\n=== Vendas realizadas ===");
        for (Venda v : vendaService.listarVendas()) {
            System.out.println(v);
        }
    }
}
