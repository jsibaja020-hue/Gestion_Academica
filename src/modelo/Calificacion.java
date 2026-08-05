package modelo;

public class Calificacion {
    private int idCalificacion;
    private int idMatricula;
    private double nota;
    private int porcentaje;
    private String descripcion;

    public Calificacion() {}

    public Calificacion(int idCalificacion, int idMatricula, double nota, int porcentaje,
                        String descripcion) {
        this.idCalificacion = idCalificacion;
        this.idMatricula = idMatricula;
        this.nota = nota;
        this.porcentaje = porcentaje;
        this.descripcion = descripcion;
    }

    public int getIdCalificacion() { return idCalificacion; }
    public void setIdCalificacion(int idCalificacion) { this.idCalificacion = idCalificacion;
    }
    public int getIdMatricula() { return idMatricula; }
    public void setIdMatricula(int idMatricula) { this.idMatricula = idMatricula; }
    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }
    public int getPorcentaje() { return porcentaje; }
    public void setPorcentaje(int porcentaje) { this.porcentaje = porcentaje; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}