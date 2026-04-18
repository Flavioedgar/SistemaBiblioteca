package SistemaBiblioteca.Dominio;

import java.time.LocalDate;

public class Emprestimo {
    private int id;
    private Livro livro;
    private Cliente cliente;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    private StatusEmprestimo status;

    public Emprestimo() {}

    public Emprestimo(Livro livro, Cliente cliente, LocalDate dataEmprestimo) {
        this.livro = livro;
        this.cliente = cliente;
        this.dataEmprestimo = dataEmprestimo;
        this.status = StatusEmprestimo.ATIVO;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Livro getLivro() { return livro; }
    public void setLivro(Livro livro) { this.livro = livro; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDate dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }

    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public void setDataDevolucao(LocalDate dataDevolucao) { this.dataDevolucao = dataDevolucao; }

    public StatusEmprestimo getStatus() { return status; }
    public void setStatus(StatusEmprestimo status) { this.status = status; }

    @Override
    public String toString() {
        return "[ID: " + id + "] Livro: " + livro.getTitulo() +
                " | Cliente: " + cliente.getNome() +
                " | Empréstimo: " + dataEmprestimo +
                " | Devolução: " + (dataDevolucao != null ? dataDevolucao : "Pendente") +
                " | Status: " + status;
    }
}