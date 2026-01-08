
package cast;


public class Cast {

    public static void main(String[] args) {
        
        int numero1 = 1;
        
        /*Object tipoDato = (Object) numero1;
        tipoDato.getClass().getName();
        System.out.println(tipoDato.getClass().getName());*/
       
        /*
        String numeroAString = Integer.toString(numero1);
        System.out.println((Object) numeroAString.getClass().getName());
        String numeroString = "4";
        int numeroAInt = Integer.parseInt(numeroString);
        System.out.println(((Object) numeroAInt).getClass().getName());
        boolean valor = false;
        int aInt = valor  == true ? 1 : 0;
        System.out.println(aInt);
        String aString = Boolean.toString(valor);
       
        char myChar = '6';
        String aStringFromChar = Character.toString(myChar);
        System.out.println(((Object) aStringFromChar).getClass().getName() + " -> "+ aStringFromChar);
        int toIntFromChar = (int) myChar;
        System.out.println(toIntFromChar);
        */
        
       //1. Origen: boolean, Valor: true, Destino: int 
       boolean valor = true;
       int aInt = valor  == false ? 0 : 1;
       System.out.println("el tipo de dato es Int" + aInt);
       
       
       //2. Origen: String, Valor:0, Destino: boolean
       String aString = Boolean.toString(valor);
       System.out.println(((Object) aString).getClass().getName() + " -> "+ aString);
       
       //3. Origen: int, Valor: 40198566, Destino: String
       int numero = 40198566;
       String resultado = String.valueOf(numero);
       System.out.println("Tipo: " + resultado.getClass().getSimpleName() + " -> " + resultado);
       
       //4. Origen: char, Valor: x, Destino: int
        char myChar = 'x';
        String aStringFromChar = Character.toString(myChar);
        System.out.println(((Object) aStringFromChar).getClass().getName() + " -> "+ aStringFromChar);
        int toIntFromChar = (int) myChar;
        System.out.println(toIntFromChar);
        
        //5. Origen: int, Valor:1, Destino: boolean
        int numero = 1;
        

    }
    
}
