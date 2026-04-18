package SistemaBiblioteca.Persistencia;

import SistemaBiblioteca.Dominio.Livro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivroRepositorio implements IRepositorio<Livro> {

    @Override
    public void salvar(Livro livro) {
        String sql = "INSERT INTO livros (titulo, autor, ano, quantidade) VALUES (?, ?, ?, ?)";
        try (Connection con = FabricaConexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, livro.getTitulo());
            ps.setString(2, livro.getAutor());
            ps.setInt(3, livro.getAno());
            ps.setInt(4, livro.getQuantidade());
            ps.executeUpdate();
            System.out.println("✅ Livro cadastrado com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao salvar livro: " + e.getMessage());
        }
    }

    @Override
    public void atualizar(Livro livro) {
        String sql = "UPDATE livros SET titulo=?, autor=?, isbn=?, ano=?, quantidade=? WHERE id=?";
        try (Connection con = FabricaConexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, livro.getTitulo());
            ps.setString(2, livro.getAutor());
            ps.setInt(4, livro.getAno());
            ps.setInt(5, livro.getQuantidade());
            ps.setInt(6, livro.getId());
            ps.executeUpdate();
            System.out.println("✅ Livro atualizado com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar livro: " + e.getMessage());
        }
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM livros WHERE id=?";
        try (Connection con = FabricaConexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✅ Livro removido com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao deletar livro: " + e.getMessage());
        }
    }

    @Override
    public Livro buscarPorId(int id) {
        String sql = "SELECT * FROM livros WHERE id=?";
        try (Connection con = FabricaConexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapearLivro(rs);
        } catch (SQLException e) {
            System.out.println("Erro ao buscar livro: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Livro> listarTodos() {
        List<Livro> livros = new ArrayList<>();
        String sql = "SELECT * FROM livros";
        try (Connection con = FabricaConexao.getConexao();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) livros.add(mapearLivro(rs));
        } catch (SQLException e) {
            System.out.println("Erro ao listar livros: " + e.getMessage());
        }
        return livros;
    }

    private Livro mapearLivro(ResultSet rs) throws SQLException {
        Livro livro = new Livro();
        livro.setId(rs.getInt("id"));
        livro.setTitulo(rs.getString("titulo"));
        livro.setAutor(rs.getString("autor"));
        livro.setAno(rs.getInt("ano"));
        livro.setQuantidade(rs.getInt("quantidade"));
        return livro;
    }
}