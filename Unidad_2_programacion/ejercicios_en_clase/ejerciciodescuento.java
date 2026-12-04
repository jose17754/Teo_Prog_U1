import java.util.Scanner;
//una oersona realiza comoras y debe u=igresar el precion de cada procduto, calcular cuatos productos 
// compro y cuanto es el total, si compra mas de 100 dolares es el 5 porciedto de descueto
public class ejerciciodescuento {
     public static void main(String[] args) {
        Scanner leedor = new Scanner(System.in);
        int i=0;
        float out=0,sum=0;
        int cont=0;
        System.out.println("SISTEMA DE AGREGACION DE PRODUCTOS\nSi desea agregar otro producto pulse 1\nsi desea salir pulse 0");
            i=leedor.nextInt();
        while(i == 1){
            System.out.println("INGRESE EL PRECION DEL PRODUCTO");
            out=leedor.nextFloat();
            sum=sum+out;
            cont=cont+1;
            System.out.println("Si desea agregar otro producto pulse 1\nsi desea salir pulse 0");
            i=leedor.nextInt();
        }
        System.out.println("La cantidad de productos comprados es total a: "+cont);
        if(sum>100){
           System.out.println("Usted es beneficiondo con el 5% por sus compras superipres a q100 dolares\nSU toatl a pagar es: "+(sum-0.05)); 
        }else{
            System.out.println("Su cantidad a pagar es: "+sum);
        }
        leedor.close();
    }
}
