package service;

import model.Categoria;
import repository.CategoriaRepository;

import java.sql.SQLException;
import java.util.List;

public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    // Crear categoría
    public boolean crear(Categoria categoria) throws SQLException {
        return categoriaRepository.crear(categoria);
    }

    // Listar categorías
    public List<Categoria> listar() throws SQLException {
        return categoriaRepository.listar();
    }

    // Buscar por ID
    public Categoria buscarPorId(int id) throws SQLException {
        return categoriaRepository.buscarPorId(id);
    }

    // Buscar por nombre
    public Categoria buscarPorNombre(String nombre) throws SQLException {
        return categoriaRepository.buscarPorNombre(nombre);
    }

    // Actualizar categoría
    public boolean actualizar(Categoria categoria) throws SQLException {
        return categoriaRepository.actualizar(categoria);
    }

    // Eliminar categoría
    public boolean eliminar(int id) throws SQLException {
        return categoriaRepository.eliminar(id);
    }
}
