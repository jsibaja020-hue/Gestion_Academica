package modelo;

public class Usuario {
    private int idUsuario;
    private int idPersona;
    private String nombreUsuario;
    private String contrasena;
    private String rol;
    private boolean primerAcceso;
    private String preguntaSeguridad;
    private String respuestaSeguridad;

    public Usuario() {}

    public Usuario(int idUsuario, int idPersona, String nombreUsuario, String contrasena,
                   String rol, boolean primerAcceso) {
        this.idUsuario = idUsuario;
        this.idPersona = idPersona;
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
        this.rol = rol;
        this.primerAcceso = primerAcceso;
    }

    public Usuario(int idUsuario, int idPersona, String nombreUsuario, String contrasena,
                   String rol, boolean primerAcceso, String preguntaSeguridad, String respuestaSeguridad) {
        this.idUsuario = idUsuario;
        this.idPersona = idPersona;
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
        this.rol = rol;
        this.primerAcceso = primerAcceso;
        this.preguntaSeguridad = preguntaSeguridad;
        this.respuestaSeguridad = respuestaSeguridad;
    }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public int getIdPersona() { return idPersona; }
    public void setIdPersona(int idPersona) { this.idPersona = idPersona; }

    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public boolean isPrimerAcceso() { return primerAcceso; }
    public void setPrimerAcceso(boolean primerAcceso) { this.primerAcceso = primerAcceso; }

    public String getPreguntaSeguridad() { return preguntaSeguridad; }
    public void setPreguntaSeguridad(String preguntaSeguridad) { this.preguntaSeguridad = preguntaSeguridad; }

    public String getRespuestaSeguridad() { return respuestaSeguridad; }
    public void setRespuestaSeguridad(String respuestaSeguridad) { this.respuestaSeguridad = respuestaSeguridad; }

    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", nombreUsuario='" + nombreUsuario + '\'' +
                ", rol='" + rol + '\'' +
                ", primerAcceso=" + primerAcceso +
                '}';
    }
}