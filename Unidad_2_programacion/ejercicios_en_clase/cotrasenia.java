import java.util.Scanner;
//una oersona realiza comoras y debe u=igresar el precion de cada procduto, calcular cuatos productos 
// compro y cuanto es el total, si compra mas de 100 dolares es el 5 porciedto de descueto
public class cotrasenia {
     public static void main(String[] args) {
        Scanner leedor = new Scanner(System.in);
        int i=1;
        String out="    ";
        int cont=0;
        while(i == 1){
            System.out.println("INGRESE CONTRASENIA decuatro digitos numericos\nsi cantidad incorrecta se tomara como un intento errado");
            out=leedor.next();
            if(out.equals("12ae")){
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
