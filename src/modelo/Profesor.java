package modelo;

public class Profesor extends Persona {
    private String especialidad;
    private String titulo;

    public Profesor() {}

    public Profesor(int id, String nombre, String apellido, String email, String telefono,
                    String direccion, String especialidad, String titulo) {
        super(id, nombre, apellido, email, telefono, direccion);
        this.especialidad = especialidad;
        this.titulo = titulo;
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
}