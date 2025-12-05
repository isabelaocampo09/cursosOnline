package model;

public class Curso {

    private int idCurso;
    private String nombre;
    private String descripcion;
    private int idCategoria;

    // Constructor COMPLETO (este es el que hace falta)
    public Curso(int idCurso, String nombre, String descripcion, int idCategoria) {
        this.idCurso = idCurso;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.idCategoria = idCategoria;
    }

    // Constructor vacío (para formularios / setters)
    public Curso() {}

    // Constructor solo con ID (útil cuando solo guardas referencia)
    public Curso(int idCurso) {
        this.idCurso = idCurso;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    @Override
    public String toString() {
        return idCurso + " | " + nombre + " | " + descripcion + " | " + idCategoria;
    }
}
