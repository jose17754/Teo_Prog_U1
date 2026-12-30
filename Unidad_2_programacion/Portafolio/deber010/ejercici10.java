import java.util.Scanner;
public class ejercici10 {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        int clientes, tipoProducto, cantidad;
        double precio, subtotal, total = 0;
        String nombre;
        System.out.println("----------------------");
        System.out.println("===== CAFETERIA =====");
        System.out.print("Ingrese la cantidad de clientes: ");
        clientes = entrada.nextInt();
        entrada.nextLine();
        // Repetir el proceso para cada cliente
        for (int i = 1; i <= clientes; i++) {
            System.out.println("\n--- Cliente " + i + " ---");

            System.out.print("Ingrese el nomre: ");
            nombre = entrada.nextLine();

            // Validar el tipo de producto
            do {


                /*** System.out.println("");
                System.out.println("");
                System.out.println("");
                System.out.println("");
                System.out.print("");*/
                // Mostrar el menú de lo productos
                System.out.println("\nSeleccione el producto:");
                System.out.println("1. Cafe - $1.50");
                System.out.println("2. Sandwich - $2.50");
                System.out.println("3. Jugo natural - $2.00");
                System.out.print("Opcion: ");


                tipoProducto = entrada.nextInt();

                if (tipoProducto < 1 || tipoProducto > 3) {
                    System.out.println("Error: producto no valido. Intente nuevamente.");
                }
            } while (tipoProducto < 1 || tipoProducto > 3);
            System.out.print("Ingrese la cantidad de productos: ");
            cantidad = entrada.nextInt();
            entrada.nextLine();
            // Determnar el precio del producto
            switch (tipoProducto) {
                case 1:
                    precio = 1.50;
                    break;

                case 2:
                    precio = 2.50;
                    break;

                case 3:
                    precio = 2.00;
                    break;

                default:
                    precio = 0;
            }
            // Calcular el sutotal
            subtotal = precio * cantidad;
            // Acumular las ventas
            total = total + subtotal;
            // Mostrar los datos del cliente
            System.out.println("\nCliente: " + nombre);
            System.out.println("Cantidad: " + cantidad);
            System.out.printf("Valor a pagar: $%.2f%n", subtotal);
        }
        // Mstrar el total recaudado
        System.out.println("\n===== RESUMEN DE VENTAS =====");
        System.out.printf("Total recaudado: $%.2f%n", total);
        entrada.close();
    }
}
