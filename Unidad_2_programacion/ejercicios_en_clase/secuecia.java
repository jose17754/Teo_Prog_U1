import java.util.Scanner;

public class secuecia {
     public static void main(String[] args) {
        Scanner leedor = new Scanner(System.in);
        int i=0,oct=0,fac=3;
        int intervalo=0;
        int lim=0,aux=1;
        int a=0,b=1,c=1;
        int i2=1;
        int acumulador=0,resultado=0;
            System.out.println("INGRESE Catidad de secuencia");
            lim=leedor.nextInt();
            int lim2=lim;
            System.out.println("------------------------------------------------");

        while(i<lim){
            if(intervalo==0){
            System.out.println(c+"/"+aux);
            resultado=(c/aux);
            acumulador=acumulador-resultado;
            System.out.println("+");
            intervalo=1;
            }else{
            System.out.println(c+"/"+aux);
            resultado=(c/aux);
            acumulador=acumulador+resultado;
            System.out.println("-");
            intervalo=0;
            }
        while(i < lim){
        //    System.out.println(c);
            c=a+b;
            a=b;
            b=c;
            i=i+1;
            break;
        }
        
        //System.out.println("------------------------------------------------");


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
        
        System.out.println(acumulador);
        



        leedor.close();
    }
}
