package crud;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Crud {

    public static void main(String[] args) {
        miAplicacion();
    }

    static void miAplicacion() {
        List<Vehiculo> listaVehiculos = new ArrayList<Vehiculo>();
        boolean controlAplicacion = true;
        while (controlAplicacion == true) {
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
                    
                    //verificar que la placa no exista
                    boolean existe = false;
                    for (Vehiculo v : listaVehiculos) {
                        if (v.getPlaca().equals(placaString)) {
                            existe = true;
                            System.out.println("El vehiculo con esa placa ya existe.");
                            break;
                        }
                    }

                    if (existe == false) {
                        Vehiculo nv = new Vehiculo(marcaString, placaString, anioInt, modeloString, tipoString);
                        listaVehiculos.add(nv);
                        System.out.println("El vehiculo se ha ingresado correctamente");
                        break;
                    }
                    break;

                case "2":
                    System.out.println("Ingrese la placa del vehiculo a eliminar:");
                    Scanner placaEliminar = new Scanner(System.in);
                    String placaEliminarString = placaEliminar.next();

                    boolean seElimino = false;

                    for (int i = 0; i < listaVehiculos.size(); i++) {
                        if (listaVehiculos.get(i).getPlaca().equals(placaEliminarString)) {
                            listaVehiculos.remove(i);
                            seElimino = true;
                            System.out.println("Vehiculo eliminado correctamente");
                            break;
                        }
                    }

                    if (seElimino == false) {
                        System.out.println("El vehiculo con la placa ingresada no existe en el sistema");
                    }
                    break;

                case "3":
                    System.out.println("Ingrese la placa del vehiculo a actualizar:");
                    Scanner placaActualizar = new Scanner(System.in);
                    String placaActualizarString = placaActualizar.next();

                    boolean seActualizo = false;

                    for (int i = 0; i < listaVehiculos.size(); i++) {
                        if (listaVehiculos.get(i).getPlaca().equals(placaActualizarString)) {
                            System.out.println("Ingrese el nuevo tipo de vehiculo:");
                            Scanner nuevoTipo = new Scanner(System.in);
                            String nuevoTipoString = nuevoTipo.next();

                            listaVehiculos.get(i).setTipo(nuevoTipoString);
                            seActualizo = true;
                            System.out.println("Vehiculo actualizado correctamente");
                            break;
                        }
                    }

                    if (seActualizo == false) {
                        System.out.println("El vehiculo no existe en el sistema");
                    }
                    break;

                case "4":
                    System.out.println("****** Lista vehiculos *****");
                    for (int i = 0; i < listaVehiculos.size(); i++) {
                        System.out.println("Placa: " + listaVehiculos.get(i).getPlaca()
                                + " - Marca: " + listaVehiculos.get(i).getMarca() + " - Modelo: "
                                + listaVehiculos.get(i).getModelo() + " - Anio: "
                                + listaVehiculos.get(i).getAnio() + " - Tipo: "
                                + listaVehiculos.get(i).getTipo());
                    }
                    break;

                case "5":
                    controlAplicacion = false;
                    System.out.println("Cerrando aplicación......");
                    break;
            }
        }
    }
}
