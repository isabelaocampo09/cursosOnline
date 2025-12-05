package service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import model.Estudiante;
import repository.EstudianteRepository;

public class EstudianteService {

    private EstudianteRepository estudianteRepository;

    public EstudianteService(Connection connection) {
        this.estudianteRepository = new EstudianteRepository(connection);
    }

    // Registrar estudiante con validaciones
    public boolean crearEstudiante(Estudiante estudiante) throws SQLException {

        // 1: nombre obligatorio
        if (estudiante.getNombre() == null || estudiante.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }

        // 2: correo obligatorio
        if (estudiante.getCorreo() == null || estudiante.getCorreo().isBlank()) {
            throw new IllegalArgumentException("El correo es obligatorio.");
        }

        // 3: curso obligatorio
        if (estudiante.getCurso() == null ||
            estudiante.getCurso().getNombre() == null ||
            estudiante.getCurso().getNombre().isBlank()) {

            throw new IllegalArgumentException("El curso es obligatorio.");
        }

        // 4: correo único
        Estudiante existente = estudianteRepository.buscarPorCorreo(estudiante.getCorreo());
        if (existente != null) {
            throw new IllegalArgumentException("Ya existe un estudiante registrado con ese correo.");
        }

        return estudianteRepository.crear(estudiante);
    }

    // Listar estudiantes
    public List<Estudiante> listar() throws SQLException {
        return estudianteRepository.listar();
    }

    // Buscar estudiante por ID
    public Estudiante buscarPorId(int id) throws SQLException {
        Estudiante estudiante = estudianteRepository.buscarPorId(id);

        if (estudiante == null) {
            throw new IllegalArgumentException("No existe un estudiante con el ID: " + id);
        }

        return estudiante;
    }

    // Actualizar estudiante
    public boolean actualizar(Estudiante estudiante) throws SQLException {

        // validar que exista
        Estudiante existe = estudianteRepository.buscarPorId(estudiante.getIdEstudiante());
        if (existe == null) {
            throw new IllegalArgumentException("El estudiante que deseas actualizar no existe.");
        }

        // Validar nombre
        if (estudiante.getNombre() == null || estudiante.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }

        // Validar correo
        if (estudiante.getCorreo() == null || estudiante.getCorreo().isBlank()) {
            throw new IllegalArgumentException("El correo es obligatorio.");
        }

        // Validar curso
        if (estudiante.getCurso() == null ||
            estudiante.getCurso().getNombre() == null ||
            estudiante.getCurso().getNombre().isBlank()) {

            throw new IllegalArgumentException("El curso es obligatorio.");
        }

        // Validación de correo duplicado
        Estudiante otro = estudianteRepository.buscarPorCorreo(estudiante.getCorreo());
        if (otro != null && otro.getIdEstudiante() != estudiante.getIdEstudiante()) {
            throw new IllegalArgumentException("Ya existe otro estudiante con ese correo.");
        }

        return estudianteRepository.actualizar(estudiante);
    }

    // Eliminar estudiante
    public boolean eliminar(int id) throws SQLException {
        Estudiante estudiante = estudianteRepository.buscarPorId(id);

        if (estudiante == null) {
            throw new IllegalArgumentException("No existe un estudiante con el ID: " + id);
        }

        return estudianteRepository.eliminar(id);
    }
}
