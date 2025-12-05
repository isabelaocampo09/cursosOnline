import db.Conexion;
import model.Categoria;
import model.Curso;
import model.Estudiante;
import repository.CategoriaRepository;
import repository.CursoRepository;
import repository.EstudianteRepository;
import repository.MatriculaRepository;
import service.CategoriaService;
import service.CursoService;
import service.EstudianteService;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        try (Connection conn = new Conexion().getConnection()) {

            if (conn == null) {
                System.out.println("No se pudo obtener conexión. Verifica la configuración en db.Conexion.");
                return;
            }

            // Repos y services
            CategoriaRepository categoriaRepo = new CategoriaRepository(conn);
            CursoRepository cursoRepo = new CursoRepository(conn);
            EstudianteRepository estudianteRepo = new EstudianteRepository(conn);
            MatriculaRepository matriculaRepo = new MatriculaRepository(conn);

            CategoriaService categoriaService = new CategoriaService(categoriaRepo);
            CursoService cursoService = new CursoService(conn);
            EstudianteService estudianteService = new EstudianteService(conn);

            // Crear la categoría
            try {
                Categoria cat = new Categoria();
                cat.setNombre("programación");
                cat.setDescripcion("Cursos de programación: java, python, etc.");

                boolean okCat = categoriaService.crearCategoria(cat);
                System.out.println("Crear categoría -> " + okCat);
            } catch (IllegalArgumentException | SQLException e) {
                System.out.println("Error creando categoría: " + e.getMessage());
            }

            // Obtener id de la categoría
            int idCategoria = obtenerIdCategoriaPorNombre(categoriaRepo, "programación");
            if (idCategoria <= 0) {
                System.out.println("No se encontró la categoría 'programación'. Abortar flujo.");
            } else {

                // Crear curso
                try {
                    Curso curso = new Curso();
                    curso.setNombre("java desde cero");
                    curso.setDescripcion("Curso de Java básico orientado a objetos.");
                    curso.setIdCategoria(idCategoria);

                    boolean okCurso = cursoService.crearCurso(curso);
                    System.out.println("Crear curso -> " + okCurso);
                } catch (IllegalArgumentException | SQLException e) {
                    System.out.println("Error creando curso: " + e.getMessage());
                }

                // Obtener id del curso recién creado
                int idCurso = obtenerIdCursoPorNombre(cursoRepo, "java desde cero");

                // Crear estudiante con objeto Curso real
                try {
                    Estudiante est = new Estudiante();
                    est.setNombre("María Gómez");
                    est.setCorreo("maria@example.com");

                    // Obtener el curso real desde BD
                    Curso cursoAsignado = cursoRepo.buscarPorId(idCurso);
                    est.setCurso(cursoAsignado);

                    boolean okEst = estudianteService.crearEstudiante(est);
                    System.out.println("Crear estudiante -> " + okEst);
                } catch (IllegalArgumentException | SQLException e) {
                    System.out.println("Error creando estudiante: " + e.getMessage());
                }

                // Obtener id del estudiante
                int idEstudiante = obtenerIdEstudiantePorCorreo(estudianteRepo, "maria@example.com");

                // Matricular
                if (idCurso > 0 && idEstudiante > 0) {
                    try {
                        if (!matriculaRepo.existeMatricula(idEstudiante, idCurso)) {
                            boolean okMat = matriculaRepo.matricular(idEstudiante, idCurso);
                            System.out.println("Matricular estudiante -> " + okMat);
                        } else {
                            System.out.println("El estudiante ya está matriculado.");
                        }

                        // Listar cursos del estudiante
                        System.out.println("\nCursos donde está matriculado el estudiante:");
                        List<Curso> cursos = matriculaRepo.cursosPorEstudiante(idEstudiante);
                        for (Curso c : cursos) {
                            System.out.printf(" - id=%d nombre=%s categoria_id=%d%n",
                                    c.getIdCurso(), c.getNombre(), c.getIdCategoria());
                        }

                    } catch (SQLException ex) {
                        System.out.println("Error en matrícula/listado: " + ex.getMessage());
                    }
                } else {
                    System.out.println("No se encontraron idCurso o idEstudiante.");
                }
            }

            // Listado final
            System.out.println("\n--- resumen final ---");
            try {
                System.out.println("Categorias:");
                for (Categoria c : categoriaRepo.listar()) {
                    System.out.printf(" - id=%d nombre=%s%n", c.getIdCategoria(), c.getNombre());
                }

                System.out.println("Cursos:");
                for (Curso c : cursoRepo.listar()) {
                    System.out.printf(" - id=%d nombre=%s categoria_id=%d%n",
                            c.getIdCurso(), c.getNombre(), c.getIdCategoria());
                }

                System.out.println("Estudiantes:");
                for (Estudiante e : estudianteRepo.listar()) {
                    System.out.printf(" - id=%d nombre=%s correo=%s curso=%s%n",
                            e.getIdEstudiante(), e.getNombre(), e.getCorreo(),
                            (e.getCurso() != null ? e.getCurso().getNombre() : "Sin curso"));
                }
            } catch (SQLException ex) {
                System.out.println("Error listando datos: " + ex.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Error general en main: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static int obtenerIdCategoriaPorNombre(CategoriaRepository repo, String nombre) {
        try {
            for (Categoria c : repo.listar()) {
                if (c.getNombre() != null && c.getNombre().equalsIgnoreCase(nombre)) {
                    return c.getIdCategoria();
                }
            }
        } catch (SQLException e) {
            System.out.println("Error buscando categoría: " + e.getMessage());
        }
        return -1;
    }

    private static int obtenerIdCursoPorNombre(CursoRepository repo, String nombre) {
        try {
            for (Curso c : repo.listar()) {
                if (c.getNombre() != null && c.getNombre().equalsIgnoreCase(nombre)) {
                    return c.getIdCurso();
                }
            }
        } catch (SQLException e) {
            System.out.println("Error buscando curso: " + e.getMessage());
        }
        return -1;
    }

    private static int obtenerIdEstudiantePorCorreo(EstudianteRepository repo, String correo) {
        try {
            for (Estudiante e : repo.listar()) {
                if (e.getCorreo() != null && e.getCorreo().equalsIgnoreCase(correo)) {
                    return e.getIdEstudiante();
                }
            }
        } catch (SQLException e) {
            System.out.println("Error buscando estudiante: " + e.getMessage());
        }
        return -1;
    }
}
