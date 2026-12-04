package Ejercicio_237;
import java.util.Scanner;
public class AsistenciaLaboral {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String repetirProceso;
        int cantTrabajadores, i, j, tamGrupo;
        double horasTrabajadas, sumaParcial, promParcial;
        double sumaGeneral, promGeneral, mayorValor, menorValor;
        int totalIntentos, validos, rechazados;
        int rangoCategoria;
        String categoriaAsistencia, observacionAsistencia, clasificacionFinal;

        tamGrupo = 30;

        do {
            sumaGeneral = 0;
            totalIntentos = 0;
            validos = 0;
            rechazados = 0;
            mayorValor = -1;
            menorValor = 241;

            System.out.println("=== CONTROL DE ASISTENCIA LABORAL ===");
            System.out.print("Ingrese la cantidad de trabajadores a procesar: ");
            cantTrabajadores = scanner.nextInt();

            while (cantTrabajadores <= 0) {
                System.out.print("Error: la cantidad de trabajadores debe ser mayor que 0. Intente nuevamente: ");
                cantTrabajadores = scanner.nextInt();
            }

            for (i = 1; i <= cantTrabajadores; i += 1) {
                sumaParcial = 0;
                System.out.println();
                System.out.println("--- Trabajador " + i + " (Grupo de " + tamGrupo + " registros) ---");

                for (j = 1; j <= tamGrupo; j += 1) {
                    System.out.print("Trabajador " + i + " - Registro " + j + " (0 a 240 horas): ");
                    horasTrabajadas = scanner.nextDouble();
                    totalIntentos = totalIntentos + 1;

                    while ((horasTrabajadas < 0) || (horasTrabajadas > 240)) {
                        rechazados = rechazados + 1;
                        System.out.print("Registro invalido. Debe estar entre 0 y 240 horas. Ingrese nuevamente: ");
                        horasTrabajadas = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;
                    }

                    validos = validos + 1;
                    sumaParcial = sumaParcial + horasTrabajadas;
                    sumaGeneral = sumaGeneral + horasTrabajadas;

                    if (horasTrabajadas == 240) {
                        System.out.println("  -> Tope maximo de horas registrado (240)!");
                    }

                    if (horasTrabajadas >= 160) {
                        observacionAsistencia = "Cumple carga laboral base";
                    } else {
                        observacionAsistencia = "Por debajo de la carga laboral base";
                    }

                    if (horasTrabajadas >= 200) {
                        rangoCategoria = 1;
                    } else {
                        if (horasTrabajadas >= 160) {
                            rangoCategoria = 2;
                        } else {
                            if (horasTrabajadas >= 80) {
                                rangoCategoria = 3;
                            } else {
                                rangoCategoria = 4;
                            }
                        }
                    }

                    switch (rangoCategoria) {
                        case 1:
                            categoriaAsistencia = "Sobrecarga";
                            if (horasTrabajadas >= 220) {
                                categoriaAsistencia = "Sobrecarga Alta";
                            } else {
                                categoriaAsistencia = "Sobrecarga Moderada";
                            }
                            break;
                        case 2:
                            categoriaAsistencia = "Completa";
                            break;
                        case 3:
                            categoriaAsistencia = "Parcial";
                            break;
                        case 4:
                            categoriaAsistencia = "Baja";
                            break;
                        default:
                            categoriaAsistencia = "";
                            break;
                    }

                    if (horasTrabajadas > mayorValor) {
                        mayorValor = horasTrabajadas;
                    }

                    if (horasTrabajadas < menorValor) {
                        menorValor = horasTrabajadas;
                    }

                    System.out.println("  Clasificacion: " + categoriaAsistencia + " | " + observacionAsistencia);
                }

                promParcial = sumaParcial / tamGrupo;
                System.out.println(">> Promedio parcial del trabajador " + i + ": " + promParcial);
            }

            if (validos > 0) {
                promGeneral = sumaGeneral / validos;
                if (promGeneral >= 200) {
                    if (rechazados == 0) {
                        clasificacionFinal = "Asistencia Superior sin Observaciones";
                    } else {
                        clasificacionFinal = "Asistencia Superior con Registros Corregidos";
                    }
                } else {
                    if (promGeneral >= 160) {
                        clasificacionFinal = "Asistencia Completa Satisfactoria";
                    } else {
                        if (promGeneral >= 80) {
                            clasificacionFinal = "Asistencia Parcial en Seguimiento";
                        } else {
                            clasificacionFinal = "Asistencia Critica Baja";
                        }
                    }
                }
            } else {
                promGeneral = 0;
                mayorValor = 0;
                menorValor = 0;
                clasificacionFinal = "Sin datos validos";
            }

            System.out.println();
            System.out.println("------------------------------------------");
            System.out.println("           INFORME GENERAL FINAL          ");
            System.out.println("------------------------------------------");
            System.out.println("Total procesado (intentos/lecturas): " + totalIntentos);
            System.out.println("Cantidad de registros validos:        " + validos);
            System.out.println("Cantidad de registros rechazados:      " + rechazados);
            System.out.println("Promedio general:                     " + promGeneral);
            System.out.println("Mayor valor registrado:               " + mayorValor);
            System.out.println("Menor valor registrado:               " + menorValor);
            System.out.println("Clasificacion final:                  " + clasificacionFinal);
            System.out.println("==========================================");
            System.out.print("¿Desea procesar otro lote de asistencia? (S/N): ");
            repetirProceso = scanner.next().toUpperCase();
        } while (!repetirProceso.equals("S"));

        scanner.close();
    }
}