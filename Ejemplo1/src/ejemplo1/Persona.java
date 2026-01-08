/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemplo1;

/**
 *
 * @author carlo
 */
//atributos de clase
public class Persona {

    private int dpi;
    private String nombre1;
    private String nombre2;
    private String apellido1;
    private String apellido2;
    private int telefono;
    private int edad;
    private String genero;
    private String direccion;
    private String correo;
    private boolean escasado;

//constructor vacio - nunca se usa
    public Persona() {
    }
//constructor modificable

    public Persona(int dpi, String nombre1, String nombre2, String apellido1, String apellido2,
            int telefono, int edad, String genero, String direccion, String correo, boolean escasado) {
        this.dpi = dpi;
        this.nombre1 = nombre1;
        this.nombre2 = nombre2;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.telefono = telefono;
        this.edad = edad;
        this.genero = genero;
        this.direccion = direccion;
        this.correo = correo;
        this.escasado = escasado;

    }
//GETTERS

    public int getDpi() {
        return dpi;
    }

    public String getNombre1() {
        return nombre1;
    }

    public String getNombre2() {
        return nombre2;
    }

    public String getApellido1() {
        return apellido1;
    }

    public String getApellido2() {
        return apellido2;
    }

    public int getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public boolean getescasado() {
        return escasado;
    }

    public int getEdad() {
        return edad;
    }

    public String getGenero() {
        return genero;
    }

    public String getDireccion() {
        return direccion;
    }

//SETTERS
    public void setDpi(int dpi) {
        this.dpi = dpi;
    }

    public void setNombre1(String nombre1) {
        this.nombre1 = nombre1;
    }

    public void setNombre2(String nombre2) {
        this.nombre2 = nombre2;
    }

    public void setApellido1(String apellido1) {
        this.apellido1 = apellido1;
    }

    public void setApellido2(String apellido2) {
        this.apellido2 = apellido2;

    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setescasado(boolean escasado) {
        this.escasado = escasado;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

}
