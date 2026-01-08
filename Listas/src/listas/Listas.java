package listas;

public class Listas {

    int[] listaNumeros = {10, 6, 3, 8, 2, 5, 9, 4, 22, 100, 150};
    String[] listaPalabras = {"hola", "me", "llamo", "erick"};
    char[] listaChar = {'a', 'z', '2', ';'};
    boolean[] listaBoolean = {false, true, true, true, false, false};
    int[][] listaDosDimensiones = {{1, 5}, {4, 7}};
    int[][][] listaTresDimensiones = {{{1, 6}, {3, 5}}, {{8, 0}, {5, 3}}};

    String miPalabra = "computadora";
    char[] miListaLetras;
    int[] miListaInt;

    public Listas() {
        this.miListaLetras = this.miPalabra.toCharArray();
        this.miListaInt = new int[10];
    }

    public void ejemploListas() {

        int i;

        for (i = 0; i < this.listaNumeros.length; i++) {
            System.out.println("i: " + i + " listaNumeros[" + i + "]: " + this.listaNumeros[i]);
        }
        System.out.println("====================================================="); 
        
        this.listaPalabras[1] = "yo me";
        for (i = 0; i < this.listaPalabras.length; i++) {
            System.out.println("i: " + i + " listaPalabras[" + i + "]: " + this.listaPalabras[i]);
        }
        
         System.out.println("====================================================="); 
        
        for (i = this.listaPalabras.length - 1; i >= 0; i--) {
            System.out.println("i: " + i + " listaPalabras[" + i + "]: " + this.listaPalabras[i]);
        }
        
        System.out.println("=====================================================");
        for (i = 0; i < this.listaChar.length; i++) {
            System.out.println("i: " + i + " listaChar[" + i + "]: " + this.listaChar[i]);
        }
        System.out.println("=====================================================");
        for (i = 0; i < this.listaBoolean.length; i++) {
            System.out.println("i: " + i + " listaBoolean[" + i + "]: " + this.listaBoolean[i]);
        }
        System.out.println("=====================================================");
        
        this.listaPalabras[3] = "Pedro";

        for (i = this.listaPalabras.length - 1; i >= 0; i--) {
            System.out.println("i: " + i + " listaPalabras[" + i + "]: " + this.listaPalabras[i]);
        }
    }

    public void ejemploDosDimensiones() {
        for (int x = 0; x < 2; ++x) {
            for (int y = 0; y < 2; ++y) {
                System.out.println("listDosDimensiones[" + x + "][" + y + "]: " + this.listaDosDimensiones[x][y]);
            }
        }

    }

    public void ejemploTresDimensiones() {
        for (int x = 0; x < 2; ++x) {
            for (int y = 0; y < 2; ++y) {
                for (int z = 0; z < 2; ++z) {
                    System.out.println("listTresDimensiones[" + x + "][" + y + "][" + z + "]: " + this.listaTresDimensiones[x][y][z]);
                }
            }
        }

    }

    public void imprimirLetrasPalabra() {
        for (int i = 0; i < this.miListaLetras.length; ++i) {
            System.out.println(this.miListaLetras[i]);
        }

    }

    public void imprimirLista() {
        int i;
        for (i = 0; i < this.miListaInt.length; ++i) {
            System.out.println("miListaInt[" + i + "]: " + this.miListaInt[i]);
        }

        System.out.println("despues del cambio");
        this.miListaInt[5] = 2300;

        for (i = 0; i < this.miListaInt.length; ++i) {
            System.out.println("miListaInt[" + i + "]: " + this.miListaInt[i]);
        }

    }

    public void cambiarValor(int[] listaNumero, int posicion, int valor) {
        listaNumero[posicion] = valor;
    }

    public void imprimirListaRecibida(int[] listaRecibida) {
        for (int i = 0; i < listaRecibida.length; ++i) {
            System.out.println("listaRecibida[" + i + "]: " + listaRecibida[i]);
        }

    }

    public static void main(String[] args) {
        Listas obj = new Listas();
        obj.ejemploListas();
    }
}
