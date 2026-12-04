package Ejercicio_236;
import java.util.Scanner;
public class Huespedes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String repetirProceso;
        int cantHuespedes, i, j, tamGrupo;
        double noches, sumaParcial, promParcial;
        double sumaGeneral, promGeneral, mayorValor, menorValor;
        int totalIntentos, validos, rechazados;
        int rangoCategoria;
        String categoriaEstadia, observacionEstadia, clasificacionFinal;
        tamGrupo = 30;

        do {
            sumaGeneral = 0;
            totalIntentos = 0;
            validos = 0;
            rechazados = 0;

            mayorValor = -1;
            menorValor = 31;
            // IICIIS DEL SISTEMA
            System.out.println("SISTEMA DE RESERVACIONES HOTELERAS");
            System.out.print("Ingrese la cantidad de huespedes a procesar: ");
            cantHuespedes = scanner.nextInt();
            while (cantHuespedes <= 0) {
                System.out.print("Error: la cantidad de huespedes debe ser mayor que 0. Intente nuevamente: ");
                cantHuespedes = scanner.nextInt();
            }
            // BUCLE FOR PARA HUESPEDES
            for (i = 1; i <= cantHuespedes; i += 1) {
                sumaParcial = 0;
                System.out.println();
                System.out.println("--- Huesped " + i + " (Grupo de " + tamGrupo + " registros) ---");
                for (j = 1; j <= tamGrupo; j += 1) {
                    System.out.print("Huesped " + i + " - Registro " + j + " (1 a 30 noches): ");
                    noches = scanner.nextDouble();
                    totalIntentos = totalIntentos + 1;
                    while ((noches < 1) || (noches > 30)) {
                        rechazados = rechazados + 1;
                        System.out.print("Registro invalido. Debe estar entre 1 y 30 noches. Ingrese nuevamente: ");
                        noches = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;
                    }

                    validos = validos + 1;
                    sumaParcial = sumaParcial + noches;
                    sumaGeneral = sumaGeneral + noches;

                    if (noches == 30) {
                        System.out.println("  -> Estadia mensual completa (30 noches)!");
                    }

                    if (noches >= 7) {
                        observacionEstadia = "Estadia semanal o prolongada";
                    }
                    else {
                        observacionEstadia = "Estadia corta";
                    }
                    if (noches >= 20) {
                        rangoCategoria = 1;
                    }
                    else {
                        if (noches >= 10) {
                            rangoCategoria = 2;
                        } else 
                            {
                            if (noches >= 4) {
                                rangoCategoria = 3;
                            } else {
                                rangoCategoria = 4;
                            }
                        }
                    
                    
                    }
                    switch (rangoCategoria) {
                        case 1:
                            categoriaEstadia = "Larga estancia";
                            if (noches >= 25) {
                                categoriaEstadia = "Larga estancia corporativa";
                            } else {
                                categoriaEstadia = "Larga estancia estandar";
                            }
                            break;
                        case 2:
                            categoriaEstadia = "Media-alta";
                            break;
                        case 3:
                            categoriaEstadia = "Media";
                            break;
                        case 4:
                            categoriaEstadia = "Corta";
                            break;
                        default:
                            categoriaEstadia = "";
                            break;
                    }
                    if (noches > mayorValor) {
                        mayorValor = noches;}
                    if (noches < menorValor) {
                        menorValor = noches;
                    }

                    System.out.println("  Clasificacion: " + categoriaEstadia + " | " + observacionEstadia);
                }
                promParcial = sumaParcial / tamGrupo;
                System.out.println(">> Promedio parcial del huesped " + i + ": " + promParcial);
            }
            if (validos > 0) {
                promGeneral = sumaGeneral / validos;
                if (promGeneral >= 20) {
                    if (rechazados == 0) {
                        clasificacionFinal = "Ocupacion de Larga Estancia sin Rechazos";
                    } else {
                        clasificacionFinal = "Ocupacion de Larga Estancia con Registros Corregidos";
                    }
                } else {
                    if (promGeneral >= 10) {
                        clasificacionFinal = "Ocupacion Media-Alta Sostenida";
                    } else {
                        if (promGeneral >= 4) {
                            clasificacionFinal = "Ocupacion Moderada";
                        } else {
                            clasificacionFinal = "Ocupacion de Rotacion Rapida";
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
            System.out.println("           INFORME GENERAL FINAL          ");
            System.out.println("Total procesado (intentos/lecturas): " + totalIntentos);
            System.out.println("Cantidad de registros validos:        " + validos);
            System.out.println("Cantidad de registros rechazados:      " + rechazados);
            System.out.println("Promedio general:                     " + promGeneral);
            System.out.println("Mayor valor registrado:               " + mayorValor);
            System.out.println("Menor valor registrado:               " + menorValor);
            System.out.println("Clasificacion final:                  " + clasificacionFinal);


            // SE PREGUNTA AL USUARIO SI DESEA REPETIR EL PROGRAMA
            System.out.print("¿Desea procesar otro lote de reservaciones? (S/N): ");
            repetirProceso = scanner.next().toUpperCase();
        } while (!repetirProceso.equals("S"));

        scanner.close();
    
    }

    
}
