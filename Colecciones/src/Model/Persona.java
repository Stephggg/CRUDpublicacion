package Model;

public class Persona {
    private String nombre;

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getCiff() {
        return ciff;
    }

    public void setCiff(int ciff) {
        this.ciff = ciff;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    private String apellido;
    private int ciff;
}
