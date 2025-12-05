package repository;

import model.Curso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoRepository {

    private final Connection connection;

    public CursoRepository(Connection connection) {
        this.connection = connection;
    }

    // Crear un curso
    public boolean crear(Curso curso) throws SQLException {
        String sql = "INSERT INTO curso (nombre, descripcion, id_categoria) VALUES (?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, curso.getNombre());
            ps.setString(2, curso.getDescripcion());
            ps.setInt(3, curso.getIdCategoria());
            return ps.executeUpdate() > 0;
        }
    }

    // Listar cursos
    public List<Curso> listar() throws SQLException {
        List<Curso> lista = new ArrayList<>();
        String sql = "SELECT id_curso, nombre, descripcion, id_categoria FROM curso";

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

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

        return lista;
    }

    // Buscar por id
    public Curso buscarPorId(int id) throws SQLException {
        String sql = "SELECT id_curso, nombre, descripcion, id_categoria FROM curso WHERE id_curso = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Curso(
                            rs.getInt("id_curso"),
                            rs.getString("nombre"),
                            rs.getString("descripcion"),
                            rs.getInt("id_categoria")
                    );
                }
            }
        }

        return null;
    }

    // Actualizar curso
    public boolean actualizar(Curso curso) throws SQLException {
        String sql = "UPDATE curso SET nombre = ?, descripcion = ?, id_categoria = ? WHERE id_curso = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, curso.getNombre());
            ps.setString(2, curso.getDescripcion());
            ps.setInt(3, curso.getIdCategoria());
            ps.setInt(4, curso.getIdCurso());
            return ps.executeUpdate() > 0;
        }
    }

    // Eliminar curso
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM curso WHERE id_curso = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
