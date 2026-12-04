import java.util.Scanner;
public class ejercicio {
    public static void main(String[] args) {
    Scanner leedor = new Scanner(System.in);
    String palabra="";
    String palabra2="";
    int n,i=0;
    System.out.println("Ingresa la palabra: ");
    palabra=leedor.next();
    n=palabra.trim().length();
    for(i=0;i<n;i++){
        char letra=palabra.charAt(i);
        palabra2=letra+palabra2;
    }

    
    int n1=palabra.length();
    for(i=0;i<n;i++){
        char letra=palabra.charAt(i);
        palabra2=letra+palabra2;
    }
    
    System.out.println("La palabra al reves es : "+palabra2);
    System.out.println("La palabra al reves en minusculas: " + palabra2.toLowerCase());
    System.out.println("La palabra al reves en mayusculas: " + palabra2.toUpperCase());
    leedor.close();
}
}
