package modelo;

public class Estudiante extends Persona {
    private String carnet;
    private String fechaNacimiento;

    public Estudiante() {}

    public Estudiante(int id, String nombre, String apellido, String email, String telefono,
                      String direccion,
                      String carnet, String fechaNacimiento) {
        super(id, nombre, apellido, email, telefono, direccion);
        this.carnet = carnet;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getCarnet() { return carnet; }
    public void setCarnet(String carnet) { this.carnet = carnet; }
    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento =
            fechaNacimiento; }
}