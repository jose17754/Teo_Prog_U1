import java.util.Scanner;

public class ejercicio4 {
     public static void main(String[] args) {
        Scanner leedor = new Scanner(System.in);
        int i=1;
        String out="    ";
        String contra="    ";
        int cont=0;
            System.out.println("INGRESE CONTRASENIA");
            contra=leedor.next();
            
            System.out.println("-------------------");
            System.out.println("SISTEMA DE CONTRASENIA");
            System.out.println("-------------------");
        while(i == 1){
            System.out.println("INGRESE CONTRASENIA decuatro digitos numericos\nsi cantidad incorrecta se tomara como un intento errado");
            out=leedor.next();
            if(out.equals(contra)){
                System.out.println("CONTRASENIA CORRECTA INGRESO AL SSITEMA");
                break;
            }else{
                System.out.println("CONTRASENIA INCORRECTA ");
                cont=cont+1;
            }
            System.out.println("LLEVA "+cont+" INTENTOS");
            if(cont==3){
                System.out.println("Intentos exedidos SISTEMA BLOQUEADO ");
                break;
            }
        }
        leedor.close();
    }
}
