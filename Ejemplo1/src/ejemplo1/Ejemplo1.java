
package ejemplo1;


public class Ejemplo1 {

   
    public static void main(String[] args) {


        Persona persona1 = new Persona(12345, "Carlos", "Antonio", "Lemus", "Morales", 
                50138515, 24, "Masculino", "Escuintla", "carloslems23@gmail.com", false);
        int dpi = persona1.getDpi();
        String nombre1 = persona1.getNombre1();
        String nombre2 = persona1.getNombre2();
        String apellido1 = persona1.getApellido1();
        String apellido2 = persona1.getApellido2();
        int telefono = persona1.getTelefono();
        String correo = persona1.getCorreo();
        boolean escasado = persona1.getescasado();
        int edad = persona1.getEdad();
        
        
        System.out.println("nombre1="+nombre1);
        System.out.println("nombre2="+nombre2);
        System.out.println("apellido1="+apellido1);
        System.out.println("apellido2="+apellido2);
        System.out.println("telefono="+telefono);
        System.out.println("correo="+correo);
        System.out.println("escasado="+escasado);
        System.out.println("edad="+edad);
        
        
        persona1.setNombre1("Erick");
        nombre1=persona1.getNombre1();
        System.out.println("nombre1="+nombre1);
        persona1.setNombre2("Alexander");
        nombre2=persona1.getNombre2();
        System.out.println("nombre2="+nombre2);
        persona1.setTelefono(40198566);
        telefono=persona1.getTelefono();
        System.out.println("telefono="+telefono);
        persona1.setCorreo("erick@gmail.com");
        correo=persona1.getCorreo();
        System.out.println("correo="+correo);
        persona1.setescasado(true);
        escasado=persona1.getescasado();
        System.out.println("escasado="+escasado);
        persona1.setEdad(27);
        edad=persona1.getEdad();
        System.out.println("edad="+edad);
        
        
        
        
        
    }
   
    
}
