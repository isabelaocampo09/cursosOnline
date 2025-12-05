package service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import model.Curso;
import model.Categoria;
import repository.CursoRepository;
import repository.CategoriaRepository;

public class CursoService {

    private CursoRepository cursoRepository;
    private CategoriaRepository categoriaRepository;

    public CursoService(Connection connection) {
        this.cursoRepository = new CursoRepository(connection);
        this.categoriaRepository = new CategoriaRepository(connection);
    }

    //Crear un curso con sus validaciones
    public boolean crearCurso(Curso curso) throws SQLException {

        //1: nombre
        if (curso.getNombre() == null || curso.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre del curso es obligatorio.");
        }

        //2: categoría
        if (curso.getIdCategoria() <= 0) {
            throw new IllegalArgumentException("El curso debe tener una categoría válida.");
        }

        //3: verificar q la categoría exista
        Categoria categoria = categoriaRepository.buscarPorId(curso.getIdCategoria());
        if (categoria == null) {
            throw new IllegalArgumentException("La categoría asignada no existe.");
        }

        return cursoRepository.crear(curso);
    }

    //Listar los cursos
    public List<Curso> listar() throws SQLException {
        return cursoRepository.listar();
    }

    //Buscar por id
    public Curso buscarPorId(int id) throws SQLException {
        Curso curso = cursoRepository.buscarPorId(id);

        if (curso == null) {
            throw new IllegalArgumentException("No existe un curso con el ID: " + id);
        }

        return curso;
    }

    //Actualizar el curso
    public boolean actualizar(Curso curso) throws SQLException {

        //Validar q el curso exista
        Curso cursoActual = cursoRepository.buscarPorId(curso.getIdCurso());
        if (cursoActual == null) {
            throw new IllegalArgumentException("El curso que deseas actualizar no existe.");
        }

        //Validar q la categoría existente
        Categoria categoria = categoriaRepository.buscarPorId(curso.getIdCategoria());
        if (categoria == null) {
            throw new IllegalArgumentException("La categoría asignada no existe.");
        }

        //Validar el nombre
        if (curso.getNombre() == null || curso.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre del curso es obligatorio.");
        }

        return cursoRepository.actualizar(curso);
    }

    //Eliminar el curso
    public boolean eliminar(int id) throws SQLException {

        //Validar la existencia
        Curso curso = cursoRepository.buscarPorId(id);
        if (curso == null) {
            throw new IllegalArgumentException("No existe un curso con el ID: " + id);
        }

        return cursoRepository.eliminar(id);
    }
}
