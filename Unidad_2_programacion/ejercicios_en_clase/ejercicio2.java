import java.util.Scanner;
public class ejercicio2 {
    public static void main(String[] args) {
        int condicion = 0; 
        int edad;
        float promedio = 0.02f;
        int contador = 0;
        int sumativa = 0;
        Scanner leedor = new Scanner(System.in);
        while (condicion == 0) {
        System.out.println("Ingresa la edad de la persona: ");
        edad=leedor.nextInt();
        sumativa+=edad;
        contador++;
        System.out.println("-----------------------------------");
        System.out.println("Ingresa 0 para continuar\nIngresa otra tecla para visualizar el promedio: ");
        condicion=leedor.nextInt();
        System.out.println("-----------------------------------");
        }
    promedio= (float) sumativa/contador;
    System.out.println("El promedio de las edades es: "+promedio);
    leedor.close();
    }
}