
package crud;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;


public class Crud {

    public static void main(String[] args) {
        miAplicacion();
    }
    
    static void miAplicacion(){
        List<Vehiculo> listaVehiculos = new ArrayList<Vehiculo>();
        boolean controlAplicacion = true;
        while(controlAplicacion==true) {
            System.out.println("=== Menu ===");
            System.out.println("1. Registrar nuevo vehiculo");
            System.out.println("2. Eliminar vehiculo por placa");
            System.out.println("3. Editar tipo de vehiculo");
            System.out.println("4. Ver todos los vehiculos registrados");
            System.out.println("5. Salir");
            System.out.print("Ingrese una opcion seleccionando un numero del menu: ");
            
            Scanner opcion = new Scanner(System.in);
            String opcionString = opcion.next();
            switch (opcionString) {
                
                case "1":
                    System.out.println("Ingresar marca:");
                    Scanner marcaIngresado = new Scanner(System.in);
                    String marcaString = marcaIngresado.next();
                    System.out.println("Ingresar placa:");
                    Scanner placaIngresado = new Scanner(System.in);
                    String placaString = placaIngresado.next();
                    System.out.println("Ingresar anio:");
                    Scanner anioIngresado = new Scanner(System.in);
                    int anioInt = Integer.parseInt(anioIngresado.next());
                    System.out.println("Ingresar modelo:");
                    Scanner modeloIngresado = new Scanner(System.in);
                    String modeloString = modeloIngresado.next();
                    System.out.println("Ingresar tipo:");
                    Scanner tipoIngresado = new Scanner(System.in);
                    String tipoString = tipoIngresado.next();
                    
                    break;
                    
                case "2":
                    System.out.println("Ingrese la placa del vehiculo a eliminar");
                    Scanner placaIngresadoEliminar = new Scanner(System.in);
                    
                    boolean seElimino = false;
                    for (int i = 0; i<listaVehiculos.size(); i++){
                        if (listaVehiculos.get(i).getPlaca().equals(placaEliminar)) {
                        listaVehiculos.remove(i);
                        System.out.println("*** Se ha eliminado el vehiculo de la lista ***");
                        seElimino = true;
                        break;
                        }
                    }
                    
                    if (seElimino == false){
                        System.out.println("El vehiculo con la placa ingresada no existe en el sistema.");
                    }
                    break;
                    
                    case "3":
                    System.out.println("Ingresar la placa del vehiculo a actualizar");
                    Scanner placaIngresadoActualizar = new Scanner(System.in);
                    
            }
        }
    }
}
