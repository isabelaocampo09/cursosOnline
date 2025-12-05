package model;

public class Estudiante {

    private int idEstudiante;
    private String nombre;
    private String correo;
    private Curso curso;  // ← ahora es un objeto Curso

    public Estudiante() {}

    // Constructor para listar, buscar
    public Estudiante(int idEstudiante, String nombre, String correo) {
        this.idEstudiante = idEstudiante;
        this.nombre = nombre;
        this.correo = correo;
    }

    // Constructor completo con objeto Curso
    public Estudiante(int idEstudiante, String nombre, String correo, Curso curso) {
        this.idEstudiante = idEstudiante;
        this.nombre = nombre;
        this.correo = correo;
        this.curso = curso;
    }

    // 🔥 ESTE ES EL QUE SOLUCIONA TU ERROR
    public Estudiante(int idEstudiante, String nombre, String correo, String cursoNombre) {
        this.idEstudiante = idEstudiante;
        this.nombre = nombre;
        this.correo = correo;

        this.curso = new Curso();
        this.curso.setNombre(cursoNombre);
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    @Override
    public String toString() {
        return idEstudiante + " | " + nombre + " | " + correo + " | " +
                (curso != null ? curso.getNombre() : "Sin curso");
    }
}
