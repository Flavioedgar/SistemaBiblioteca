package SistemaBiblioteca.Persistencia;

import java.util.List;

public interface IRepositorio<T> {
    void salvar(T objeto);
    void atualizar(T objeto);
    void deletar(int id);
    T buscarPorId(int id);
    List<T> listarTodos();
}