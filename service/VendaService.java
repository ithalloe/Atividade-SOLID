package livraria.service;

import livraria.model.*;
import livraria.repository.VendaRepository;
import java.util.List;

public class VendaService {
    private VendaRepository repo;

    public VendaService(VendaRepository repo) {
        this.repo = repo;
    }

    public void realizarVenda(Cliente cliente, List<Livro> livros) {
        Venda venda = new Venda(cliente, livros);
        repo.adicionar(venda);
        System.out.println("Venda registrada com sucesso!");
    }

    public List<Venda> listarVendas() {
        return repo.listar();
    }
}
