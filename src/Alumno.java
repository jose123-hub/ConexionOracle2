public class Alumno {
    private int id_alumno;
    private String nombres;
    private String apellidos;
    private String grado;

    public Alumno(int id_alumno, String nombres, String apellidos, String grado) {
        this.id_alumno = id_alumno;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.grado = grado;
    }
    public int getId_alumno() {
        return id_alumno;
    }
    public String getNombres() {
        return nombres;
    }
    public String getApellidos() {
        return apellidos;
    }
    public String getGrado() {
        return grado;
    }
}