import java.util.Scanner;

public class derivada {
    
    public static void main(String[] args) {
        Scanner leedor = new Scanner(System.in);
        String codigo=" ";
        String decicion=" ";
        boolean i=true;
        System.out.println("SISTEMA DE DERIVADAS");
        System.out.println("---------------------------");
        while(i==true){
            decicion = leedor.next();
            

            System.out.println("Ingrese 'salir' para salir del programa");
            codigo = leedor.next();
            if(codigo.equals("salir")){
                i=false;
            }
        }

        





        int cant_uni, precio_uni, precio_tot=0, precio_fin=0;
        int totvendia=0, totven=0, cont=0, aux=0;
        int i=0,l=0;
        String acumulador_de_ventas=" ",pre=" ";
        System.out.println("SISTEMA DE CONTEO DE VENTAS");
        System.out.println("---------------------------");
        while(i==0){
            
            aux=0;
            cont+=1;
            System.out.println("Venta numero '"+cont+"'");
            System.out.println("Ingrese el codigo de venta");
            codigo = leedor.next();
                acumulador_de_ventas+=" Codigo: ";
            acumulador_de_ventas+=codigo;
            acumulador_de_ventas+=" ";
            System.out.println("Ingrese su nombre");
            nombre_cliente = leedor.next();
                acumulador_de_ventas+=" Cliente: ";
            acumulador_de_ventas+=nombre_cliente;
            acumulador_de_ventas+=" ";
            
            while(l==0){
                aux+=1;
                System.out.println("Ingrese el nombre del producto "+aux);
                nombre_producto = leedor.next();
                acumulador_de_ventas+=" Producto: ";
                acumulador_de_ventas+=nombre_producto;
                acumulador_de_ventas+=" ";

                System.out.println("Ingrese la cantidad del producto "+aux);
                cant_uni = leedor.nextInt();
                acumulador_de_ventas+=" Cantidad: ";
                acumulador_de_ventas+=String.valueOf(cant_uni);;
                acumulador_de_ventas+=" ";
                
                System.out.println("Ingrese el precio del producto "+aux);
                precio_uni = leedor.nextInt();
                acumulador_de_ventas+=" Precio: ";
                acumulador_de_ventas+=String.valueOf(precio_uni);;
                acumulador_de_ventas+=" ";
                System.out.println("desea agregar otro producto ingrese 0\ncaso contrario 1");
                l = leedor.nextInt();
                precio_tot+=(precio_uni*cant_uni);
                
                acumulador_de_ventas+=" total producto: ";
                acumulador_de_ventas+=String.valueOf(precio_uni*cant_uni);
                acumulador_de_ventas+="| ";

            }
            l=0;
            System.out.println("si desea culminar el dia ingrese 'pin'\ncaso contrario otra tecla");
            pre = leedor.next();    
            if(pre.equals("pin")){
                    i=1;
                }
            precio_fin+=precio_tot;
            acumulador_de_ventas+=" total venta: ";
                acumulador_de_ventas+=String.valueOf(precio_tot);
                acumulador_de_ventas+=" ";
            acumulador_de_ventas+="\n";
            precio_tot=0;
        }
        System.out.println("EL TOTAL DEL DIA ES= "+precio_fin);
        System.out.println("SE REALIZO "+cont+" VENTAS");
        System.out.println(acumulador_de_ventas);
        leedor.close();
    }
}
