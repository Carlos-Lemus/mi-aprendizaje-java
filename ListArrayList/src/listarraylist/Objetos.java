package listarraylist;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

public class Objetos {

    Personas[] listaPersonasEstatico = new Personas[4];
    List<Personas> listaPersonasList = new ArrayList();

    public Objetos() {
    }

    public void agregarPersonasAlEstatico() {
        this.listaPersonasEstatico[1] = new Personas("Carlos", 123, 24);
        this.listaPersonasEstatico[2] = new Personas("Antonio", 456, 73);

        for (int i = 0; i < this.listaPersonasEstatico.length; ++i) {
            if (this.listaPersonasEstatico[i] == null) {
                System.out.println("La persona no esta creada");
            } else {
                PrintStream var10000 = System.out;
                int var10001 = this.listaPersonasEstatico[i].getDpi();
                var10000.println("dpi: " + var10001 + " nombre: " + this.listaPersonasEstatico[i].getNombre() + " edad: " + this.listaPersonasEstatico[i].getEdad());
            }
        }

    }

    public void agregarPersonasDinamico(int dpi, String nombre, int edad) {
        Personas nuevaPersonas = new Personas(nombre, dpi,  edad);
        this.listaPersonasList.add(nuevaPersonas);
    }

    public void imprimirListaDinamica() {
        for (int i = 0; i < this.listaPersonasList.size(); ++i) {
            PrintStream var10000 = System.out;
            int var10001 = ((Personas) this.listaPersonasList.get(i)).getDpi();
            var10000.println("dpi: " + var10001 + " nombre: " + ((Personas) this.listaPersonasList.get(i)).getNombre() + " edad: " + ((Personas) this.listaPersonasList.get(i)).getEdad());
        }

    }

}
