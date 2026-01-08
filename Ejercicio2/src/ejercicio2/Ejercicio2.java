/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2;
//crear la clase vehiculo con los mismos atributos de la tarea, agregar sus getters y setters y su constructor
//Crear un objeto vehiculo con valores iniciales del constructor
//Imprimir en pantalla esos valores iniciales
//Cambiar la marca del vehiculo, año, kilometraje, 
/**
 *
 * @author carlo
 */
public class Ejercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     
        //vehiculo original - objeto creado
        Vehiculo vehiculo1 = new Vehiculo("Toyota", "Raize", 2024, "Negro", 335, 11111, false);
        String marca = vehiculo1.getMarca();
        String modelo = vehiculo1.getModelo();
        int año = vehiculo1.getAño();
        String color = vehiculo1.getColor();
        int placa = vehiculo1.getPlaca();
        int kilometraje = vehiculo1.getKilometraje();
        boolean esautomatico = vehiculo1.getEsautomatico();
        
        //imprimir en pantalla vehiculo original
       System.out.println("marca="+marca);
       System.out.println("modelo="+modelo);
       System.out.println("año="+año);
       System.out.println("modelo="+modelo);
       System.out.println("placa="+placa);
       System.out.println("kilometraje="+kilometraje);
       System.out.println("esautomatico="+esautomatico);
       
       //cambiar vehiculo e imprimirlo en pantalla - operaciones con el objeto
        vehiculo1.setMarca("Honda");
        marca=vehiculo1.getMarca();
        System.out.println("Marca="+marca);
        vehiculo1.setAño(2022);
        año=vehiculo1.getAño();
        System.out.println("Año="+año);
        vehiculo1.setKilometraje(22222);
        kilometraje=vehiculo1.getKilometraje();
        System.out.println("Kilometraje="+kilometraje);
        
        
        
        
        
        
    }
    
}
