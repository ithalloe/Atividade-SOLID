package livraria.model;

import java.util.List;

public class Venda {
    private Cliente cliente;
    private List<Livro> livros;

    public Venda(Cliente cliente, List<Livro> livros) {
        this.cliente = cliente;
        this.livros = livros;
    }

    public double getTotal() {
        double total = 0;
        for (Livro l : livros) {
            total += l.getPreco();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Venda para " + cliente.getNome() + " - Total: R$" + getTotal();
    }
}
