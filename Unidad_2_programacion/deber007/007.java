//llamamos a la libreria para usar el sscanner
import java.util.Scanner;
public class NotaUnidad1 {
    public static void main(String[] args) {
        //definimos las variables
        Scanner entrada = new Scanner(System.in);
        final double PESO_INDIVIDUAL = 0.30;
        final double PESO_GRUPAL = 0.30;
        final double PESO_FINAL = 0.40;
        System.out.print("Evaluacion individual (0 a 10): ");
        double individual = entrada.nextDouble();
        System.out.print("Trabajo grupal (0 a 10): ");
        double grupal = entrada.nextDouble();
        System.out.print("Evaluacion final (0 a 10): ");
        double evaluacionFinal = entrada.nextDouble();
        // Hacemos uso de un if para verificar las variables
        if (individual < 0 || individual > 10 || grupal < 0 || grupal > 10
                || evaluacionFinal < 0 || evaluacionFinal > 10) {
            System.out.println("Error: las calificaciones deben estar entre 0 y 10.");
        } else {
            // Calculamos la nota final
            double nota = individual * PESO_INDIVIDUAL
                    + grupal * PESO_GRUPAL + evaluacionFinal * PESO_FINAL;
            String desempeno;
            if (nota >= 9) {
                desempeno = "Excelente";
            } else if (nota >= 8) {
                desempeno = "Muy bueno";
            } else if (nota >= 7) {
                desempeno = "Bueno";
            } else if (nota >= 5) {
                desempeno = "Regular";
            } else {
                desempeno = "Deficiente";
            }
            String estado = nota >= 7 ? "Aprobo" : "Reprobo";
            System.out.printf("Evaluacion individual: %.2f%n", individual);
            System.out.printf("Trabajo grupal: %.2f%n", grupal);
            System.out.printf("Evaluacion final: %.2f%n", evaluacionFinal);
            System.out.printf("Promedio ponderado: %.2f%n", nota);
            System.out.println("Nivel de desempeno: " + desempeno);
            System.out.println("Estado final: " + estado);
//la nota tienen que se menor a 7 en el if
            if (nota < 7) {
                System.out.println("El estudiante requiere refuerzo academico");
            }
            if (nota >= 9) {
                System.out.println("¡Felicitaciones! Rendimiento sobresaliente");
            }
        }
        entrada.close();
    }
}