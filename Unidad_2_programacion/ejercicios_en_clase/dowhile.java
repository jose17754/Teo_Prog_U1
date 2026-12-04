import java.util.Scanner;
public class dowhile {
    public static void main(String[] args) {
        Scanner leedor = new Scanner(System.in);
        int i=0;
        do{
            i++;
            System.out.println("Valor de i: " + i);
        }while(i < 8);
        leedor.close();
    }
}
