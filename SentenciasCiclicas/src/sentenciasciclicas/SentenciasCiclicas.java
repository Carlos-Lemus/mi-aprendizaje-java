
package sentenciasciclicas;


public class SentenciasCiclicas {

    public static void main(String[] args) {

        int a1 = 0;
        System.out.println("a1: "+a1);
        a1 = a1 + 1;
        System.out.println("a1: "+a1);
        a1++;
        System.out.println("a1: "+a1);
        a1--; // a1 = a1 -1
        System.out.println("a1: "+a1);
        
        for (int a = 0; a <= 10; a++){
            System.out.println("a: "+a);
            if (a == 5){
                System.out.println("ya encontre el valor 5");
                break;
            }
        }
        int b = 10;
        for (b = 0; b<=10;b++){
            System.out.println("b: "+b);
            if (b == 5){
                System.out.println("ya encontre el valor 5");
                break;
            }
        }
        for (int a = 10; a >= 0; a--){
            System.out.println("a: "+a);
            if (a == 6){
                System.out.println("ya encontre el valor 6");
                break;
            }
            for (int b1 = 0; b1<=10; b1++){
                System.out.println("a: "+a+" b1: "+b1);
            }
        }
        
         int numero1 = 0;
        String v1 = "hola";
        while(numero1 <= 10){
            System.out.println("numero1: "+ numero1);
            if (numero1 == 5){
                System.out.println("ya encontre el valor 5");
                break;
            }
            numero1++;
        }
        
    }
    
}
