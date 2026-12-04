import java.util.Scanner;
public class ciclofor {
    Scanner leedor = new Scanner(System.in);
    int i,n,tabla;
    i=0;
    System.out.println("Ingresa el primer numero de la tabla: ");
    tabla=leedor.nextint();
    System.out.println("Ingresa el segundo numero de valores a amultiplicar: ");
    n=leedor.nextInt();
    for(i=0;i<n;i++){
        System.out.println(tabla+" * "+i+" = "+(tabla*i));
    }
}