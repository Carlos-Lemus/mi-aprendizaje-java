
package crud;


public class Vehiculo {
    private String marca;
    private String placa;
    private int anio;
    private String modelo;
    private String tipo;
    
    public Vehiculo(String marca, String placa, int anio, String modelo, String tipo) {
        this.marca = marca;
        this.placa = placa;
        this.anio = anio;
        this.modelo = modelo;
        this.tipo = tipo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
}
