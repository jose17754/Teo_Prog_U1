import java.util.Scanner;
public class bucle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dividiendo, divisor, cont =0;
        System.out.println("Ingrese el dividendo: ");
        dividiendo = sc.nextInt(); 
        System.out.println("Ingrese el divisor: ");
        divisor = sc.nextInt();
        while (dividiendo >= divisor) {
            dividiendo -= divisor;
            cont++;
        }if(cont==0){
            System.out.println("El resultado de la division es: " + cont+" y el residuo es: " + dividiendo);
        System.out.println("El resultado de la division es: " + cont+" y el residuo es: " + dividiendo);

    }
}
