package SistemaBiblioteca.Main;

import SistemaBiblioteca.Dominio.*;
import SistemaBiblioteca.Persistencia.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static LivroRepositorio livroRepo = new LivroRepositorio();
    static ClienteRepositorio clienteRepo = new ClienteRepositorio();
    static EmprestimoRepositorio emprestimoRepo = new EmprestimoRepositorio();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n========== 📚 SISTEMA DE BIBLIOTECA ==========");
            System.out.println("1 - Gerenciar Livros");
            System.out.println("2 - Gerenciar Clientes");
            System.out.println("3 - Gerenciar Empréstimos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            switch (opcao) {
                case 1 -> menuLivros();
                case 2 -> menuClientes();
                case 3 -> menuEmprestimos();
                case 0 -> System.out.println("Até logo! 👋");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    // ─── MENU LIVROS ───────────────────────────────────────────
    static void menuLivros() {
        int op;
        do {
            System.out.println();
            System.out.println("\n--- 📖 LIVROS ---");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Listar todos");
            System.out.println("3 - Atualizar livro");
            System.out.println("4 - Remover livro");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            op = sc.nextInt(); sc.nextLine();
            switch (op) {
                case 1 -> cadastrarLivro();
                case 2 -> listarLivros();
                case 3 -> atualizarLivro();
                case 4 -> deletarLivro();
            }
        } while (op != 0);
    }

    static void cadastrarLivro() {
        System.out.println();
        System.out.print("Título: "); String titulo = sc.nextLine();
        System.out.print("Autor: ");  String autor  = sc.nextLine();
        System.out.print("Ano: ");    int ano        = sc.nextInt();
        System.out.print("Quantidade: "); int qtd   = sc.nextInt(); sc.nextLine();
        livroRepo.salvar(new Livro(titulo, autor, ano, qtd));
    }

    static void listarLivros() {
        List<Livro> livros = livroRepo.listarTodos();
        if (livros.isEmpty()) System.out.println("Nenhum livro cadastrado.");
        else livros.forEach(System.out::println);
    }

    static void atualizarLivro() {
        System.out.println();
        listarLivros();
        System.out.print("ID do livro a atualizar: "); int id = sc.nextInt(); sc.nextLine();
        Livro l = livroRepo.buscarPorId(id);
        if (l == null) { System.out.println("Livro não encontrado."); return; }
        System.out.print("Novo título (" + l.getTitulo() + "): "); l.setTitulo(sc.nextLine());
        System.out.print("Novo autor (" + l.getAutor() + "): ");   l.setAutor(sc.nextLine());
        System.out.print("Nova quantidade (" + l.getQuantidade() + "): "); l.setQuantidade(sc.nextInt()); sc.nextLine();
        livroRepo.atualizar(l);
    }

    static void deletarLivro() {
        System.out.println();
        listarLivros();
        System.out.print("ID do livro a remover: "); int id = sc.nextInt(); sc.nextLine();
        livroRepo.deletar(id);
    }

    // ─── MENU CLIENTES ─────────────────────────────────────────
    static void menuClientes() {
        int op;
        do {
            System.out.println();
            System.out.println("\n--- 👤 CLIENTES ---");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar todos");
            System.out.println("3 - Remover cliente");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            op = sc.nextInt(); sc.nextLine();
            switch (op) {
                case 1 -> cadastrarCliente();
                case 2 -> clienteRepo.listarTodos().forEach(System.out::println);
                case 3 -> { System.out.print("ID: "); clienteRepo.deletar(sc.nextInt()); sc.nextLine(); }
            }
        } while (op != 0);
    }

    static void cadastrarCliente() {
        System.out.println();
        System.out.print("Nome: ");     String nome  = sc.nextLine();
        System.out.print("Email: ");    String email = sc.nextLine();
        System.out.print("Telefone: "); String tel   = sc.nextLine();
        clienteRepo.salvar(new Cliente(nome, email, tel));
    }

    // ─── MENU EMPRÉSTIMOS ──────────────────────────────────────
    static void menuEmprestimos() {
        int op;
        do {
            System.out.println();
            System.out.println("\n--- 🔄 EMPRÉSTIMOS ---");
            System.out.println("1 - Registrar empréstimo");
            System.out.println("2 - Registrar devolução");
            System.out.println("3 - Listar todos");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            op = sc.nextInt(); sc.nextLine();
            switch (op) {
                case 1 -> registrarEmprestimo();
                case 2 -> registrarDevolucao();
                case 3 -> emprestimoRepo.listarTodos().forEach(System.out::println);
            }
        } while (op != 0);
    }

    static void registrarEmprestimo() {
        livroRepo.listarTodos().forEach(System.out::println);
        System.out.print("ID do livro: "); int livroId = sc.nextInt(); sc.nextLine();

        clienteRepo.listarTodos().forEach(System.out::println);
        System.out.print("ID do cliente: "); int clienteId = sc.nextInt(); sc.nextLine();

        Livro livro = livroRepo.buscarPorId(livroId);
        Cliente cliente = clienteRepo.buscarPorId(clienteId);

        if (livro == null || cliente == null) {
            System.out.println("Livro ou cliente inválido."); return;
        }
        if (livro.getQuantidade() <= 0) {
            System.out.println("❌ Livro sem estoque disponível."); return;
        }

        emprestimoRepo.salvar(new Emprestimo(livro, cliente, LocalDate.now()));

        // Diminui o estoque
        livro.setQuantidade(livro.getQuantidade() - 1);
        livroRepo.atualizar(livro);
    }

    static void registrarDevolucao() {
        emprestimoRepo.listarTodos().forEach(System.out::println);
        System.out.print("ID do empréstimo: "); int id = sc.nextInt(); sc.nextLine();
        Emprestimo e = emprestimoRepo.buscarPorId(id);
        if (e == null) { System.out.println("Empréstimo não encontrado."); return; }

        e.setDataDevolucao(LocalDate.now());
        e.setStatus(StatusEmprestimo.DEVOLVIDO);
        emprestimoRepo.atualizar(e);

        // Devolve ao estoque
        Livro livro = livroRepo.buscarPorId(e.getLivro().getId());
        livro.setQuantidade(livro.getQuantidade() + 1);
        livroRepo.atualizar(livro);
        System.out.println("✅ Devolução registrada!");
    }
}