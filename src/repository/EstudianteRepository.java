package repository;

import model.Curso;
import model.Estudiante;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteRepository {

    private final Connection connection;

    public EstudianteRepository(Connection connection) {
        this.connection = connection;
    }

    // Crear estudiante
    public boolean crear(Estudiante estudiante) throws SQLException {
        String sql = "INSERT INTO estudiante (nombre, correo, id_curso) VALUES (?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, estudiante.getNombre());
            ps.setString(2, estudiante.getCorreo());
            ps.setInt(3, estudiante.getCurso().getIdCurso());
            return ps.executeUpdate() > 0;
        }
    }

    // Listar estudiantes
    public List<Estudiante> listar() throws SQLException {
        List<Estudiante> lista = new ArrayList<>();

        String sql = """
            SELECT e.id_estudiante, e.nombre, e.correo,
                   c.id_curso, c.nombre AS curso_nombre,
                   c.descripcion, c.id_categoria
            FROM estudiante e
            LEFT JOIN curso c ON e.id_curso = c.id_curso
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Curso curso = new Curso(
                        rs.getInt("id_curso"),
                        rs.getString("curso_nombre"),
                        rs.getString("descripcion"),
                        rs.getInt("id_categoria")
                );

                Estudiante estudiante = new Estudiante(
                        rs.getInt("id_estudiante"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        curso
                );

                lista.add(estudiante);
            }
        }

        return lista;
    }

    // Buscar por ID
    public Estudiante buscarPorId(int id) throws SQLException {
        String sql = """
            SELECT e.id_estudiante, e.nombre, e.correo,
                   c.id_curso, c.nombre AS curso_nombre,
                   c.descripcion, c.id_categoria
            FROM estudiante e
            LEFT JOIN curso c ON e.id_curso = c.id_curso
            WHERE e.id_estudiante = ?
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {

                    Curso curso = new Curso(
                            rs.getInt("id_curso"),
                            rs.getString("curso_nombre"),
                            rs.getString("descripcion"),
                            rs.getInt("id_categoria")
                    );

                    return new Estudiante(
                            rs.getInt("id_estudiante"),
                            rs.getString("nombre"),
                            rs.getString("correo"),
                            curso
                    );
                }
            }
        }

        return null;
    }

    // Buscar por correo (lo pedía el Service)
    public Estudiante buscarPorCorreo(String correo) throws SQLException {
        String sql = """
            SELECT e.id_estudiante, e.nombre, e.correo,
                   c.id_curso, c.nombre AS curso_nombre,
                   c.descripcion, c.id_categoria
            FROM estudiante e
            LEFT JOIN curso c ON e.id_curso = c.id_curso
            WHERE e.correo = ?
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, correo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {

                    Curso curso = new Curso(
                            rs.getInt("id_curso"),
                            rs.getString("curso_nombre"),
                            rs.getString("descripcion"),
                            rs.getInt("id_categoria")
                    );

                    return new Estudiante(
                            rs.getInt("id_estudiante"),
                            rs.getString("nombre"),
                            rs.getString("correo"),
                            curso
                    );
                }
            }
        }

        return null;
    }

    // Actualizar estudiante
    public boolean actualizar(Estudiante estudiante) throws SQLException {
        String sql = "UPDATE estudiante SET nombre = ?, correo = ?, id_curso = ? WHERE id_estudiante = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, estudiante.getNombre());
            ps.setString(2, estudiante.getCorreo());
            ps.setInt(3, estudiante.getCurso().getIdCurso());
            ps.setInt(4, estudiante.getIdEstudiante());
            return ps.executeUpdate() > 0;
        }
    }

    // Eliminar estudiante
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM estudiante WHERE id_estudiante = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}

