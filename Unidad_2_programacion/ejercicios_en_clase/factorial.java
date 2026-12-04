import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
    Scanner leedor = new Scanner(System.in);
    int i=0;
    int n=0;
    long sum=1;
    System.out.println("Ingresa el segundo numero de factorial: ");
    n=leedor.nextInt();
    for(i=0;i<n;i++){
        sum=sum*(i+1);
    }
    System.out.println("El factorial es: "+sum);
    leedor.close();
}
}
