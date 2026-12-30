import java.util.Scanner;

public class Coordenadas {
    public static void main(String[] args) {
        Scanner leedor = new Scanner(System.in);
        String cordenadas;

        do {
            System.out.print("Ingrese (x;y) o 'salir': ");
            cordenadas = leedor.nextLine().trim();

            if (cordenadas.equalsIgnoreCase("salir")) {
                System.out.println("Programa finalizado.");
            } else if (!cordenadas.startsWith("(") || !cordenadas.endsWith(")")) {
                System.out.println("Error: use el formato (x;y).");
            } else {
                String val1 = "", val2 = "";
                int puntosYComa = 0;

                // Recorre el texto sin los paréntesis
                for (int i = 1; i < cordenadas.length() - 1; i++) {
                    char letra = cordenadas.charAt(i);
                    if (letra == ';') {
                        puntosYComa++;
                    } else if (puntosYComa == 0) {
                        val1 = val1 + letra;
                    } else {
                        val2 = val2 + letra;
                    }
                }

                if (puntosYComa != 1) {
                    System.out.println("Error: separe x e y con un solo ';'.");
                } else {
                    val1 = val1.trim();
                    val2 = val2.trim();
                    // Signo opcional, dígitos y decimales con punto o coma
                    String numero = "[+-]?\\d+([.,]\\d+)?";

                    if (!val1.matches(numero) || !val2.matches(numero)) {
                        System.out.println("Error: x e y deben ser números.");
                    } else {
                        double x = Double.parseDouble(val1.replace(',', '.'));
                        double y = Double.parseDouble(val2.replace(',', '.'));

                        if (x == 0 && y == 0) {
                            System.out.println(
                                    "Distancia: 0.0000 | Ángulo: no definido");
                        } else {
                            double distancia = Math.hypot(x, y);
                            double angulo = Math.toDegrees(Math.atan2(y, x));
                            if (angulo < 0) {
                                angulo = angulo + 360;
                            }
                            System.out.printf(
                                    "Distancia: %.4f | Ángulo: %.4f°%n",
                                    distancia, angulo);
                        }
                    }
                }
            }
        } while (!cordenadas.equalsIgnoreCase("salir"));

        leedor.close();
    }
}
