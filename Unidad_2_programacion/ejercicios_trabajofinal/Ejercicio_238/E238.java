package Ejercicio_238;
import java.util.Scanner;

public class E238 {
//se defie la fucio pricipal
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // se definen las variables
        String repetirProceso;
        int cantFacturas, i, j, tamGrupo;
        double importe, sumaParcial, promParcial;
        double sumaGeneral, promGeneral, mayorValor, menorValor;
        double impuesto, totalConImpuesto;
        int totalIntentos, validos, rechazados;
        int rangoCategoria;
        String categoriaOperacion, observacionOperacion, clasificacionFinal;

        tamGrupo = 30;
// se inicia el bucle principal para repetir el proceso do while
        do {
            sumaGeneral = 0;
            totalIntentos = 0;
            validos = 0;
            rechazados = 0;
            mayorValor = -1;
            menorValor = 10001;

            System.out.println("=== SISTEMA DE FACTURACION ===");
            System.out.print("Ingrese la cantidad de facturas a procesar: ");
            cantFacturas = scanner.nextInt();

            while (cantFacturas <= 0) {
                System.out.print("Error: la cantidad de facturas debe ser mayor que 0. Intente nuevamente: ");
                cantFacturas = scanner.nextInt();
            }

            for (i = 1; i <= cantFacturas; i += 1) {
                sumaParcial = 0;
                System.out.println();
                System.out.println("--- Factura " + i + " (Grupo de " + tamGrupo + " registros) ---");

                for (j = 1; j <= tamGrupo; j += 1) {
                    System.out.print("Factura " + i + " - Registro " + j + " (1 a 10000 dolares): ");
                    importe = scanner.nextDouble();
                    totalIntentos = totalIntentos + 1;

                    while ((importe < 1) || (importe > 10000)) {
                        rechazados = rechazados + 1;
                        System.out.print("Registro invalido. Debe estar entre 1 y 10000 dolares. Ingrese nuevamente: ");
                        importe = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;
                    }
                    // Se procesan los registros validos
                    validos = validos + 1;
                    sumaParcial = sumaParcial + importe;
                    sumaGeneral = sumaGeneral + importe;
                    impuesto = importe * 0.15;
                    totalConImpuesto = importe + impuesto;

                    if (importe == 10000) {
                        System.out.println("  -> Importe maximo de factura alcanzado (10000)!");
                    }

                    if (importe >= 1000) {
                        observacionOperacion = "Importe alto (impuesto 15%: $" + impuesto + " | total: $" + totalConImpuesto + ")";
                    } else {
                        observacionOperacion = "Importe estandar (impuesto 15%: $" + impuesto + " | total: $" + totalConImpuesto + ")";
                    }

                    if (importe >= 5000) {
                        rangoCategoria = 1;
                    } else {
                        if (importe >= 1000) {
                            rangoCategoria = 2;
                        } else {
                            if (importe >= 250) {
                                rangoCategoria = 3;
                            } else {
                                rangoCategoria = 4;
                            }
                        }
                    }
                    // Se determina la categoria de la operacion segun el rango co u switch
                    switch (rangoCategoria) {
                        case 1:
                            categoriaOperacion = "Mayor Cuantia";
                            if (importe >= 8000) {
                                categoriaOperacion = "Mayor Cuantia Preferencial";
                            } else {
                                categoriaOperacion = "Mayor Cuantia Regular";
                            }
                            break;
                        case 2:
                            categoriaOperacion = "Facturacion Alta";
                            break;
                        case 3:
                            categoriaOperacion = "Facturacion Media";
                            break;
                        case 4:
                            categoriaOperacion = "Facturacion Minima";
                            break;
                        default:
                            categoriaOperacion = "";
                            break;
                    }

                    if (importe > mayorValor) {
                        mayorValor = importe;
                    }

                    if (importe < menorValor) {
                        menorValor = importe;
                    }

                    System.out.println("  Clasificacion: " + categoriaOperacion + " | " + observacionOperacion);
                }

                promParcial = sumaParcial / tamGrupo;
                System.out.println(">> Promedio parcial de la factura " + i + ": " + promParcial);
            }

            if (validos > 0) {
                promGeneral = sumaGeneral / validos;
                if (promGeneral >= 5000) {
                    if (rechazados == 0) {
                        clasificacionFinal = "Facturacion de Mayor Cuantia sin Observaciones";
                    } else {
                        clasificacionFinal = "Facturacion de Mayor Cuantia con Registros Corregidos";
                    }
                } else {
                    if (promGeneral >= 1000) {
                        clasificacionFinal = "Facturacion Alta Sostenida";
                    } else {
                        if (promGeneral >= 250) {
                            clasificacionFinal = "Facturacion Moderada";
                        } else {
                            clasificacionFinal = "Facturacion Baja";
                        }
                    }
                }
            } else {
                promGeneral = 0;
                mayorValor = 0;
                menorValor = 0;
                clasificacionFinal = "Sin datos validos";
            }

            // Se imprime el informe final
            System.out.println("INFORME GENERAL FINAL");
            System.out.println("Total procesado (intentos/lecturas):" + totalIntentos);
            System.out.println("Cantidad de registros validos:  " + validos);
            System.out.println("Cantidad de registros rechazados:   " + rechazados);
            System.out.println("Promedio general          " + promGeneral);
            System.out.println("Mayor valor registrado         " + mayorValor);
            System.out.println("Menor valor registrado " + menorValor);
            System.out.println("Clasificacion final      " + clasificacionFinal);
            // Se pregunta al usuario si desea repetir el proceso
            System.out.print("¿Desea procesar otro lote de facturacion? (S/N): ");
            repetirProceso = scanner.next().toUpperCase();
        } while (repetirProceso.equals("N"));

        scanner.close();
    }
}