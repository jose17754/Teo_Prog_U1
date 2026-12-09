package Ejercicio_686;
import java.util.Scanner;
public class E686 {
    //Se definen las variables y se inicializan los contadores y acumuladores
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Variables de control y acumuladores
        String opcionMenu;
        int cantGrupos, g, r, tamGrupo;
        double noches, sumaGrupo, promGrupo;
        double sumaGeneral, promGeneral, mayorValor, menorValor;
        double mejorPromedioGrupo, peorPromedioGrupo;
        int grupoMejorProm, grupoPeorProm, tieneInforme;
        int totalIntentos, validos, rechazados, especialesGeneral, especialesGrupo;
        double porcentajeValidos, porcentajeRechazados, porcentajeEspeciales;
        int rangoCategoria;
        String categoriaEstadia, observacionEstadia, clasificacionFinal;
        // Inicializacion de variables
        tamGrupo = 30;
        tieneInforme = 0;
        sumaGeneral = 0;
        totalIntentos = 0;
        validos = 0;
        rechazados = 0;
        especialesGeneral = 0;
        mayorValor = -1;
        menorValor = 31;
        mejorPromedioGrupo = -1;
        peorPromedioGrupo = 31;
        grupoMejorProm = 0;
        grupoPeorProm = 0;
        promGeneral = 0;
        porcentajeValidos = 0;
        porcentajeRechazados = 0;
        porcentajeEspeciales = 0;
        clasificacionFinal = "Sin ejecucion registrada";
//inicio del bucle principal del menu
        do {
            System.out.println();
            System.out.println("=== SISTEMA AVANZADO DE RESERVACIONES HOTELERAS ===");
            System.out.println("1. Ejecutar procesamiento de grupos y registros");
            System.out.println("2. Consultar ultimo informe general");
            System.out.println("3. Salir del sistema");
            System.out.print("Seleccione una opcion (1-3): ");
            opcionMenu = scanner.next().toUpperCase();

            while ((!opcionMenu.equals("1")) && (!opcionMenu.equals("2")) && (!opcionMenu.equals("3"))) {
                System.out.print("Opcion invalida. Seleccione 1, 2 o 3: ");
                opcionMenu = scanner.next().toUpperCase();
            }

            if (opcionMenu.equals("1")) {
                sumaGeneral = 0;
                totalIntentos = 0;
                validos = 0;
                rechazados = 0;
                especialesGeneral = 0;
                mayorValor = -1;
                menorValor = 31;
                mejorPromedioGrupo = -1;
                peorPromedioGrupo = 31;
                grupoMejorProm = 0;
                grupoPeorProm = 0;

                System.out.print("Ingrese la cantidad de grupos a procesar: ");
                cantGrupos = scanner.nextInt();

                while (cantGrupos <= 0) {
                    System.out.print("Error: la cantidad de grupos debe ser mayor que 0. Intente nuevamente: ");
                    cantGrupos = scanner.nextInt();
                }

                for (g = 1; g <= cantGrupos; g += 1) {
                    sumaGrupo = 0;
                    especialesGrupo = 0;
                    System.out.println();
                    System.out.println("--- INFORME PARCIAL - GRUPO " + g + " (" + tamGrupo + " registros) ---");

                    for (r = 1; r <= tamGrupo; r += 1) {
                        System.out.print("Grupo " + g + " - Registro " + r + " (1 a 30 noches): ");
                        noches = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;

                        while ((noches < 1) || (noches > 30)) {
                            rechazados = rechazados + 1;
                            System.out.print("Dato invalido. Las noches reservadas deben estar entre 1 y 30. Ingrese nuevamente: ");
                            noches = scanner.nextDouble();
                            totalIntentos = totalIntentos + 1;
                        }

                        validos = validos + 1;
                        sumaGrupo = sumaGrupo + noches;
                        sumaGeneral = sumaGeneral + noches;

                        if (noches == 30) {
                            especialesGrupo = especialesGrupo + 1;
                            especialesGeneral = especialesGeneral + 1;
                            System.out.println("  -> Registro especial: estadia mensual completa (30 noches)!");
                        }

                        if (noches >= 7) {
                            observacionEstadia = "Estadia semanal o prolongada";
                        } else {
                            observacionEstadia = "Estadia corta";
                        }

                        if (noches >= 20) {
                            rangoCategoria = 1;
                        } else {
                            if (noches >= 10) {
                                rangoCategoria = 2;
                            } else {
                                if (noches >= 4) {
                                    rangoCategoria = 3;
                                } else {
                                    rangoCategoria = 4;
                                }
                            }
                        }
// Determinacion de la categoria de estadia segun el rango y cantidad de noches mediate un switch case
                        switch (rangoCategoria) {
                            case 1:
                                if (g <= 2) {
                                    if (noches >= 25) {
                                        categoriaEstadia = "Larga Estancia Ala Principal Corporativa";
                                    } else {
                                        categoriaEstadia = "Larga Estancia Ala Principal Estandar";
                                    }
                                } else {
                                    if (noches >= 25) {
                                        categoriaEstadia = "Larga Estancia Ala General Corporativa";
                                    } else {
                                        categoriaEstadia = "Larga Estancia Ala General Estandar";
                                    }
                                }
                                break;
                            case 2:
                                if (noches >= 15) {
                                    categoriaEstadia = "Media-Alta Extendida";
                                } else {
                                    categoriaEstadia = "Media-Alta Regular";
                                }
                                break;
                            case 3:
                                categoriaEstadia = "Estadia Media";
                                break;
                            case 4:
                                categoriaEstadia = "Estadia Corta";
                                break;
                            default:
                                categoriaEstadia = "";
                                break;
                        }

                        if (noches > mayorValor) {
                            mayorValor = noches;
                        }

                        if (noches < menorValor) {
                            menorValor = noches;
                        }

                        System.out.println("  Clasificacion: " + categoriaEstadia + " | " + observacionEstadia);
                    }

                    if (tamGrupo > 0) {
                        promGrupo = sumaGrupo / tamGrupo;
                    } else {
                        promGrupo = 0;
                    }

                    if (promGrupo > mejorPromedioGrupo) {
                        mejorPromedioGrupo = promGrupo;
                        grupoMejorProm = g;
                    }

                    if (promGrupo < peorPromedioGrupo) {
                        peorPromedioGrupo = promGrupo;
                        grupoPeorProm = g;
                    }

                    System.out.println(">> Suma parcial grupo " + g + ": " + sumaGrupo + " | Promedio parcial: " + promGrupo + " | Especiales grupo: " + especialesGrupo);
                }
                // Calculo de promedios y clasificacion final del informe general
                if (validos > 0) {
                    promGeneral = sumaGeneral / validos;
                    if (mayorValor < 0) {
                        mayorValor = 0;
                    }
                    if (menorValor > 30) {
                        menorValor = 0;
                    }
                    if (promGeneral >= 20) {
                        if (rechazados == 0) {
                            clasificacionFinal = "Ocupacion de Larga Estancia sin Rechazos";
                        } else {
                            clasificacionFinal = "Ocupacion de Larga Estancia con Registros Corregidos";
                        }
                    } else {
                        if (promGeneral >= 10) {
                            if (especialesGeneral >= 5) {
                                clasificacionFinal = "Ocupacion Media-Alta con multiples estadias mensuales";
                            } else {
                                clasificacionFinal = "Ocupacion Media-Alta Sostenida";
                            }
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

                if (totalIntentos > 0) {
                    porcentajeValidos = (validos * 100.0) / totalIntentos;
                    porcentajeRechazados = (rechazados * 100.0) / totalIntentos;
                } else {
                    porcentajeValidos = 0;
                    porcentajeRechazados = 0;
                }

                if (validos > 0) {
                    porcentajeEspeciales = (especialesGeneral * 100.0) / validos;
                } else {
                    porcentajeEspeciales = 0;
                }

                tieneInforme = 1;
                // Presentacion del informe general final
                System.out.println("--------------------------------------------------");
                System.out.println("              INFORME GENERAL FINAL               ");
                System.out.println("--------------------------------------------------");
                System.out.println("Total procesado (intentos/lecturas): " + totalIntentos);
                System.out.println("Cantidad de registros validos:        " + validos + " (" + porcentajeValidos + "%)");
                System.out.println("Cantidad de registros rechazados:      " + rechazados + " (" + porcentajeRechazados + "%)");
                System.out.println("Registros especiales (30 noches):     "+ especialesGeneral + " (" + porcentajeEspeciales + "% de validos)");
                System.out.println("Suma general acumulada:               " + sumaGeneral);
                System.out.println("Promedio general:                     " + promGeneral);
                System.out.println("Mayor valor registrado:               " + mayorValor);
                System.out.println("Menor valor registrado:               " + menorValor);
                System.out.println("Grupo con mayor promedio:             Grupo " + grupoMejorProm + " (" + mejorPromedioGrupo + ")");
                System.out.println("Grupo con menor promedio:             Grupo " + grupoPeorProm + " (" + peorPromedioGrupo + ")");
                System.out.println("Clasificacion final:                  " + clasificacionFinal);
                System.out.println("==================================================");
            } else {
                // Presentacion del informe general final si ya se ha procesado un informe previamente
                if (opcionMenu.equals("2")) {
                    if (tieneInforme == 1) {
                        System.out.println("--------------------------------------------------");
                        System.out.println("           CONSULTA DE INFORME GENERAL            ");
                        System.out.println("--------------------------------------------------");
                        System.out.println("Total procesado (intentos/lecturas): " + totalIntentos);
                        System.out.println("Cantidad de registros validos:        " + validos + " (" + porcentajeValidos + "%)");
                        System.out.println("Cantidad de registros rechazados:      " + rechazados + " (" + porcentajeRechazados + "%)");
                        System.out.println("Registros especiales (30 noches):     "+ especialesGeneral + " (" + porcentajeEspeciales + "% de validos)");
                        System.out.println("Suma general acumulada:               " + sumaGeneral);
                        System.out.println("Promedio general:                     " + promGeneral);
                        System.out.println("Mayor valor registrado:               " + mayorValor);
                        System.out.println("Menor valor registrado:               " + menorValor);
                        System.out.println("Grupo con mayor promedio:             Grupo " + grupoMejorProm + " (" + mejorPromedioGrupo + ")");
                        System.out.println("Grupo con menor promedio:             Grupo " + grupoPeorProm + " (" + peorPromedioGrupo + ")");
                        System.out.println("Clasificacion final:                  " + clasificacionFinal);
                        System.out.println("==================================================");
                    } else {
                        System.out.println("Aun no existe un informe procesado. Seleccione la opcion 1 primero.");
                    }
                } else {
                    System.out.println("Finalizando el sistema de manera controlada...");
                }
            }
            // Fin del bucle principal del menu
        } while (!opcionMenu.equals("3"));

        scanner.close();
    }
}