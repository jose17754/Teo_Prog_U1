import java.util.Scanner;
public class calculadorabuble {
    public static void main(String[] args) {
        float opcion,resultado,a,b=0.0f;
        int lop=0;
        Scanner leedor = new Scanner(System.in);
        System.out.println("Bienvenidoa  ala calculadora : ");
        
        while (lop == 0) {
        System.out.println("Las opciones son: \n1.- Suma\n2.- Resta\n3.- Multiplicacion\n4.- Division");
        opcion=leedor.nextFloat();
        System.out.println("Ingresa el primer numero: ");
        a=leedor.nextFloat();
        System.out.println("Ingresa el segundo numero: ");
        b=leedor.nextFloat();

        switch((int)opcion){
            case 1:
                resultado= a+b;
                System.out.println("La suma de " + a + " + " + b + " es = " + resultado);
                break;
            case 2:
                resultado= a-b;
                System.out.println("La resta de " + a + " - " + b + " es = " + resultado);
                break;
            case 3:
                resultado= a*b;
                System.out.println("La multiplicacion de " + a + " * " + b + " es = " + resultado);
                break;
            case 4:
                resultado= a/b;
                System.out.println("La division de " + a + " / " + b + " es = " + resultado);
                break;
            default :
                System.err.println("LA OPCION INGRESADA RESULTA INVALIDA");
                break;
        }
        
        System.out.println("-----------------------------------");
        System.out.println("Ingresa 0 para continuar\nIngresa otra tecla para salir: ");
        lop=leedor.nextInt();
        System.out.println("-----------------------------------");
        }
        leedor.close();
    }
}
