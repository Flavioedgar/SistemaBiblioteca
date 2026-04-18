package SistemaBiblioteca.Persistencia;

import SistemaBiblioteca.Dominio.*;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoRepositorio implements IRepositorio<Emprestimo> {

    @Override
    public void salvar(Emprestimo e) {
        String sql = "INSERT INTO emprestimos (livro_id, cliente_id, data_emprestimo, status) VALUES (?, ?, ?, ?)";
        try (Connection con = FabricaConexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, e.getLivro().getId());
            ps.setInt(2, e.getCliente().getId());
            ps.setDate(3, Date.valueOf(e.getDataEmprestimo()));
            ps.setString(4, e.getStatus().name());
            ps.executeUpdate();
            System.out.println("✅ Empréstimo registrado!");
        } catch (SQLException ex) {
            System.out.println("Erro ao salvar empréstimo: " + ex.getMessage());
        }
    }

    @Override
    public void atualizar(Emprestimo e) {
        String sql = "UPDATE emprestimos SET data_devolucao=?, status=? WHERE id=?";
        try (Connection con = FabricaConexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, e.getDataDevolucao() != null ? Date.valueOf(e.getDataDevolucao()) : null);
            ps.setString(2, e.getStatus().name());
            ps.setInt(3, e.getId());
            ps.executeUpdate();
            System.out.println("✅ Empréstimo atualizado!");
        } catch (SQLException ex) {
            System.out.println("Erro ao atualizar empréstimo: " + ex.getMessage());
        }
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM emprestimos WHERE id=?";
        try (Connection con = FabricaConexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao deletar empréstimo: " + e.getMessage());
        }
    }

    @Override
    public Emprestimo buscarPorId(int id) {
        String sql = "SELECT e.*, l.titulo, l.autor, c.nome FROM emprestimos e " +
                "JOIN livros l ON e.livro_id = l.id " +
                "JOIN clientes c ON e.cliente_id = c.id WHERE e.id=?";
        try (Connection con = FabricaConexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapearEmprestimo(rs);
        } catch (SQLException e) {
            System.out.println("Erro ao buscar empréstimo: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Emprestimo> listarTodos() {
        List<Emprestimo> lista = new ArrayList<>();
        String sql = "SELECT e.*, l.titulo, l.autor, c.nome FROM emprestimos e " +
                "JOIN livros l ON e.livro_id = l.id " +
                "JOIN clientes c ON e.cliente_id = c.id";
        try (Connection con = FabricaConexao.getConexao();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(mapearEmprestimo(rs));
        } catch (SQLException e) {
            System.out.println("Erro ao listar empréstimos: " + e.getMessage());
        }
        return lista;
    }

    private Emprestimo mapearEmprestimo(ResultSet rs) throws SQLException {
        Livro livro = new Livro();
        livro.setId(rs.getInt("livro_id"));
        livro.setTitulo(rs.getString("titulo"));
        livro.setAutor(rs.getString("autor"));

        Cliente cliente = new Cliente();
        cliente.setId(rs.getInt("cliente_id"));
        cliente.setNome(rs.getString("nome"));

        Emprestimo e = new Emprestimo();
        e.setId(rs.getInt("id"));
        e.setLivro(livro);
        e.setCliente(cliente);
        e.setDataEmprestimo(rs.getDate("data_emprestimo").toLocalDate());
        Date dev = rs.getDate("data_devolucao");
        if (dev != null) e.setDataDevolucao(dev.toLocalDate());
        e.setStatus(StatusEmprestimo.valueOf(rs.getString("status")));
        return e;
    }
}