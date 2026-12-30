import java.util.Scanner;
public class Circuito {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double res1, res2, fuente, req, corr, pot;
        int resp;

        System.out.print("Ingrese el valor de la resistencia 1 (en ohmios): ");
        res1 = entrada.nextDouble();
        System.out.print("Ingrese el valor de la resistencia 2 (en ohmios): ");
        res2 = entrada.nextDouble();
        System.out.print("Ingrese el valor de la fuente (en voltios): ");
        fuente = entrada.nextDouble();

        System.out.println("REQUERIMIENTOS DEL FABRICANTE");
        System.out.println("Corriente maxima: 2 A");
        System.out.println("Potencia maxima: 20 W");
        System.out.println("Resistencia equivalente minima admisible: 3 ohmios");
        System.out.println("Las resistencias estan en serie o paralelo?");
        System.out.print("1 - seleccionar serie\n2 - seleccionar paralelo: ");
        resp = entrada.nextInt();

        if (res1 <= 0 || res2 <= 0) {
            System.out.println("Las resistencias deben ser mayores que 0");
        } else if (resp != 1 && resp != 2) {
            System.out.println("Valor ingresado incorrecto");
        } else {
            if (resp == 1) {
                req = res1 + res2;
            } else {
                req = (res1 * res2) / (res1 + res2);
            }
            corr = fuente / req;
            pot = fuente * corr;
            System.out.printf("El valor de la resistencia es %.2f ohmios%n", req);
            System.out.printf("El valor de la corriente es %.2f A%n", corr);
            System.out.printf("El valor de la potencia es %.2f W%n", pot);
        }
        entrada.close();
    }
}