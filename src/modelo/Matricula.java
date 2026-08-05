package modelo;

import java.sql.Date;

public class Matricula {
    private int idMatricula;
    private int idEstudiante;
    private int idCurso;
    private Date fechaMatricula;
    private String estado;
    private String nombreEstudiante;
    private String nombreCurso;

    public Matricula() {}

    public Matricula(int idMatricula, int idEstudiante, int idCurso, Date fechaMatricula, String estado) {
        this.idMatricula = idMatricula;
        this.idEstudiante = idEstudiante;
        this.idCurso = idCurso;
        this.fechaMatricula = fechaMatricula;
        this.estado = estado;
    }

    public int getIdMatricula() { return idMatricula; }
    public void setIdMatricula(int idMatricula) { this.idMatricula = idMatricula; }
    public int getIdEstudiante() { return idEstudiante; }
    public void setIdEstudiante(int idEstudiante) { this.idEstudiante = idEstudiante; }
    public int getIdCurso() { return idCurso; }
    public void setIdCurso(int idCurso) { this.idCurso = idCurso; }
    public Date getFechaMatricula() { return fechaMatricula; }
    public void setFechaMatricula(Date fechaMatricula) { this.fechaMatricula = fechaMatricula; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getNombreEstudiante() { return nombreEstudiante; }
    public void setNombreEstudiante(String nombreEstudiante) { this.nombreEstudiante = nombreEstudiante; }
    public String getNombreCurso() { return nombreCurso; }
    public void setNombreCurso(String nombreCurso) { this.nombreCurso = nombreCurso; }
}