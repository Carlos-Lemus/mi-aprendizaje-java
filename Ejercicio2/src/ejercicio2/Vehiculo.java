
package ejercicio2;


//Clase
public class Vehiculo {
//Atributos de clase - como se describe un objeto
    private String marca;
    private String modelo;
    private int año;
    private String color;
    private int placa;
    private int kilometraje;
    private boolean esautomatico;

    //constructor de clase vacio
    public Vehiculo() {
    }
//Constructor de clase
    public Vehiculo(String marca, String modelo, int año, String color, int placa,
            int kilometraje, boolean esautomatico) {
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.color = color;
        this.placa = placa;
        this.kilometraje = kilometraje;
        this.esautomatico = esautomatico;

    }
//Getters
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAño() {
        return año;
    }

    public String getColor() {
        return color;
    }

    public int getPlaca() {
        return placa;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public boolean getEsautomatico() {
        return esautomatico;
    }

//Setters    
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setPlaca(int placa) {
        this.placa = placa;
    }

    public void setKilometraje(int kilometraje) {
        this.kilometraje = kilometraje;
    }

    public void setEsautomatico(boolean esautomatico) {
        this.esautomatico = esautomatico;
    }

}
