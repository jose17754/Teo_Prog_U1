import java.util.Scanner;

public class acumulador2  {
     public static void main(String[] args) {
        Scanner leedor = new Scanner(System.in);
        int i=0,fac=3;
        long oct=0;
        int intervalo=0;
        int lim=0;
        long aux=1;
        int a=0,b=1,c=1;
        int i2=1;
        float acumulador=0,resultado=0;
            System.out.println("INGRESE Catidad de secuencia");
            lim=leedor.nextInt();
            int lim2=lim;
            System.out.println("---------------------------------");

        while(i<lim){
            if(intervalo==0){
                System.out.print(fac+"/"+c+"   ");
                //System.out.print("("+aux+"/"+c+")");
                resultado=((float)aux/c);
                acumulador=acumulador+resultado;
                System.out.print("-    ");
                intervalo=1;
            }else{
                System.out.print(fac+"/"+c+"       ");
                //System.out.print("("+aux+"/"+c+")");
                resultado=((float)aux/c);
                acumulador=acumulador-resultado;
                System.out.print("+    ");
                intervalo=0;
            }
        while(i < lim){
            c=a+b;
            a=b;
            b=c;
            i=i+1;
            break;
        }

        while(i2<lim2){
            aux=1;
            oct=fac;
            while(oct>0){
            aux=aux*oct;
            oct=oct-1;
            }
            fac=fac+2;
            i2=i2+1;
            break;
        }
        }
        
        System.out.print("=  "+acumulador);
        

        leedor.close();
    }
}
