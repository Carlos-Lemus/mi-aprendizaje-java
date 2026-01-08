package listarraylist;

public class Personas {

    private String nombre;
    private int dpi;
    private int edad;

    public Personas(String nombre, int dpi, int edad) {
        this.nombre = nombre;
        this.dpi = dpi;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDpi() {
        return dpi;
    }

    public void setDpi(int dpi) {
        this.dpi = dpi;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    
}
