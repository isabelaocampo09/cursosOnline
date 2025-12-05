package repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Curso;
import model.Estudiante;

public class MatriculaRepository {

    private final Connection connection;

    public MatriculaRepository(Connection connection) {
        this.connection = connection;
    }

    // Registrar una matrícula
    public boolean matricular(int idEstudiante, int idCurso) throws SQLException {
        String sql = "INSERT INTO estudiantes_cursos (id_estudiante, id_curso) VALUES (?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            ps.setInt(2, idCurso);
            return ps.executeUpdate() > 0;
        }
    }

    // Verificar si ya está matriculado
    public boolean existeMatricula(int idEstudiante, int idCurso) throws SQLException {
        String sql = "SELECT 1 FROM estudiantes_cursos WHERE id_estudiante = ? AND id_curso = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            ps.setInt(2, idCurso);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Listar cursos de un estudiante
    public List<Curso> cursosPorEstudiante(int idEstudiante) throws SQLException {
        List<Curso> lista = new ArrayList<>();

        String sql = """
            SELECT c.id_curso, c.nombre, c.descripcion, c.id_categoria
            FROM curso c
            INNER JOIN estudiantes_cursos ec ON c.id_curso = ec.id_curso
            WHERE ec.id_estudiante = ?
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Curso c = new Curso(
                            rs.getInt("id_curso"),
                            rs.getString("nombre"),
                            rs.getString("descripcion"),
                            rs.getInt("id_categoria")
                    );
                    lista.add(c);
                }
            }
        }
        return lista;
    }

    // Listar estudiantes matriculados a un curso
    public List<Estudiante> estudiantesPorCurso(int idCurso) throws SQLException {
        List<Estudiante> lista = new ArrayList<>();

        String sql = """
            SELECT e.id_estudiante, e.nombre, e.correo, c.nombre AS curso
            FROM estudiante e
            INNER JOIN estudiantes_cursos ec ON e.id_estudiante = ec.id_estudiante
            INNER JOIN curso c ON c.id_curso = ec.id_curso
            WHERE ec.id_curso = ?
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, idCurso);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Estudiante est = new Estudiante(
                            rs.getInt("id_estudiante"),
                            rs.getString("nombre"),
                            rs.getString("correo"),
                            rs.getString("curso")
                    );
                    lista.add(est);
                }
            }
        }

        return lista;
    }

    // Eliminar matrícula
    public boolean eliminar(int idEstudiante, int idCurso) throws SQLException {
        String sql = "DELETE FROM estudiantes_cursos WHERE id_estudiante = ? AND id_curso = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            ps.setInt(2, idCurso);
            return ps.executeUpdate() > 0;
        }
    }
}
