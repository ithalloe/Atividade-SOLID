package livraria.service;

import livraria.model.Livro;
import livraria.repository.LivroRepository;
import java.util.List;

public class LivroService {
    private LivroRepository repo;

    public LivroService(LivroRepository repo) {
        this.repo = repo;
    }

    public void cadastrarLivro(Livro livro) {
        repo.adicionar(livro);
    }

    public List<Livro> listarLivros() {
        return repo.listar();
    }
}
