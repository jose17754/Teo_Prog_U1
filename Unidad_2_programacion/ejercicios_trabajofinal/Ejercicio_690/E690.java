package Ejercicio_690;
import java.util.Scanner;

public class E690 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String opcionMenu;
        int cantGrupos, g, r, tamGrupo; 
        double entregasRealizadas, sumaGrupo, promGrupo;
        double sumaGeneral, promGeneral, mayorValor, menorValor;
        double mejorPromedioGrupo, peorPromedioGrupo;
        int grupoMejorProm, grupoPeorProm, tieneInforme;
        int totalIntentos, validos, rechazados, especialesGeneral, especialesGrupo;
        double porcentajeValidos, porcentajeRechazados, porcentajeEspeciales;
        int rangoCategoria;
        String categoriaEntrega, observacionEntrega, clasificacionFinal;

        // INICIALIZACION DE PARAMETROS Y ACUMULADORES GENERALES
        tamGrupo = 30;
        tieneInforme = 0;
        sumaGeneral = 0;
        totalIntentos = 0;
        validos = 0;
        rechazados = 0;
        especialesGeneral = 0;
        mayorValor = -1;
        menorValor = 501;
        mejorPromedioGrupo = -1;
        peorPromedioGrupo = 501;
        grupoMejorProm = 0;
        grupoPeorProm = 0;
        promGeneral = 0;
        porcentajeValidos = 0;
        porcentajeRechazados = 0;
        porcentajeEspeciales = 0;
        clasificacionFinal = "Sin ejecucion registrada";

        // BUCLE PRINCIPAL DEL MENU INTERACTIVO
        do {
            System.out.println();
            System.out.println("=== SISTEMA AVANZADO DE DISTRIBUCION LOGISTICA ===");
            System.out.println("1. Ejecutar procesamiento de grupos y registros");
            System.out.println("2. Consultar ultimo informe general");
            System.out.println("3. Salir del sistema");
            System.out.print("Seleccione una opcion (1-3): ");
            opcionMenu = scanner.next().toUpperCase();

            // VALIDACION DE OPCION DEL MENU
            while ((!opcionMenu.equals("1")) && (!opcionMenu.equals("2")) && (!opcionMenu.equals("3"))) {
                System.out.print("Opcion invalida. Seleccione 1, 2 o 3: ");
                opcionMenu = scanner.next().toUpperCase();
            }

            if (opcionMenu.equals("1")) {
                // REINICIO DE CONTADORES Y ESTADISTICAS PARA NUEVA EJECUCION
                sumaGeneral = 0;
                totalIntentos = 0;
                validos = 0;
                rechazados = 0;
                especialesGeneral = 0;
                mayorValor = -1;
                menorValor = 501;
                mejorPromedioGrupo = -1;
                peorPromedioGrupo = 501;
                grupoMejorProm = 0;
                grupoPeorProm = 0;

                System.out.print("Ingrese la cantidad de grupos a procesar: ");
                cantGrupos = scanner.nextInt();

                // VALIDACION DE CANTIDAD DE GRUPOS
                while (cantGrupos <= 0) {
                    System.out.print("Error: la cantidad de grupos debe ser mayor que 0. Intente nuevamente: ");
                    cantGrupos = scanner.nextInt();
                }

                // RECORRIDO DE GRUPOS OPERATIVOS
                for (g = 1; g <= cantGrupos; g += 1) {
                    sumaGrupo = 0;
                    especialesGrupo = 0;
                    System.out.println();
                    System.out.println("--- INFORME PARCIAL - GRUPO " + g + " (" + tamGrupo + " registros) ---");

                    // RECORRIDO DE REGISTROS DE ENTREGAS POR GRUPO
                    for (r = 1; r <= tamGrupo; r += 1) {
                        System.out.print("Grupo " + g + " - Registro " + r + " (0 a 500 paquetes): ");
                        entregasRealizadas = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;

                        // VALIDACION DE RANGO DE ENTREGAS REALIZADAS (0 A 500)
                        while ((entregasRealizadas < 0) || (entregasRealizadas > 500)) {
                            rechazados = rechazados + 1;
                            System.out.print("Dato invalido. Las entregas realizadas deben estar entre 0 y 500. Ingrese nuevamente: ");
                            entregasRealizadas = scanner.nextDouble();
                            totalIntentos = totalIntentos + 1;
                        }

                        validos = validos + 1;
                        sumaGrupo = sumaGrupo + entregasRealizadas;
                        sumaGeneral = sumaGeneral + entregasRealizadas;

                        // DETECCION DE REGISTRO ESPECIAL DE CAPACIDAD MAXIMA
                        if (entregasRealizadas == 500) {
                            especialesGrupo = especialesGrupo + 1;
                            especialesGeneral = especialesGeneral + 1;
                            System.out.println("  -> Registro especial: capacidad maxima de 500 paquetes entregados!");
                        }

                        // EVALUACION DE CUMPLIMIENTO DE CUOTA OPERATIVA
                        if (entregasRealizadas >= 250) {
                            observacionEntrega = "Cumple cuota operativa de ruta";
                        } else {
                            observacionEntrega = "Por debajo de la cuota operativa de ruta";
                        }

                        // DETERMINACION DE RANGO DE CATEGORIA SEGUN ENTREGAS
                        if (entregasRealizadas >= 400) {
                            rangoCategoria = 1;
                        } else {
                            if (entregasRealizadas >= 250) {
                                rangoCategoria = 2;
                            } else {
                                if (entregasRealizadas >= 100) {
                                    rangoCategoria = 3;
                                } else {
                                    rangoCategoria = 4;
                                }
                            }
                        }

                        // CLASIFICACION DETALLADA POR RANGO Y GRUPO
                        switch (rangoCategoria) {
                            case 1:
                                if (g <= 2) {
                                    if (entregasRealizadas >= 475) {
                                        categoriaEntrega = "Ruta Principal Alta Eficiencia";
                                    } else {
                                        categoriaEntrega = "Ruta Principal Eficiente";
                                    }
                                } else {
                                    if (entregasRealizadas >= 475) {
                                        categoriaEntrega = "Ruta General Alta Eficiencia";
                                    } else {
                                        categoriaEntrega = "Ruta General Eficiente";
                                    }
                                }
                                break;
                            case 2:
                                if (entregasRealizadas >= 325) {
                                    categoriaEntrega = "Cumplimiento Alto";
                                } else {
                                    categoriaEntrega = "Cumplimiento Regular";
                                }
                                break;
                            case 3:
                                categoriaEntrega = "Cumplimiento Moderado";
                                break;
                            case 4:
                                categoriaEntrega = "Cumplimiento Bajo";
                                break;
                            default:
                                categoriaEntrega = "";
                                break;
                        }

                        // ACTUALIZACION DE VALORES MAXIMO Y MINIMO GLOBALES
                        if (entregasRealizadas > mayorValor) {
                            mayorValor = entregasRealizadas;
                        }

                        if (entregasRealizadas < menorValor) {
                            menorValor = entregasRealizadas;
                        }

                        System.out.println("  Clasificacion: " + categoriaEntrega + " | " + observacionEntrega);
                    }

                    // CALCULO DE PROMEDIO PARCIAL DEL GRUPO
                    if (tamGrupo > 0) {
                        promGrupo = sumaGrupo / tamGrupo;
                    } else {
                        promGrupo = 0;
                    }

                    // ACTUALIZACION DE GRUPO CON MEJOR Y PEOR PROMEDIO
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

                // CALCULO DE PROMEDIO GENERAL Y CLASIFICACION FINAL DEL SISTEMA
                if (validos > 0) {
                    promGeneral = sumaGeneral / validos;
                    if (mayorValor < 0) {
                        mayorValor = 0;
                    }
                    if (menorValor > 500) {
                        menorValor = 0;
                    }
                    if (promGeneral >= 400) {
                        if (rechazados == 0) {
                            clasificacionFinal = "Distribucion Logistica de Excelencia sin Rechazos";
                        } else {
                            clasificacionFinal = "Distribucion Logistica de Excelencia con Registros Corregidos";
                        }
                    } else {
                        if (promGeneral >= 250) {
                            if (especialesGeneral >= 5) {
                                clasificacionFinal = "Cumplimiento Logistico Alto con multiples cargas maximas";
                            } else {
                                clasificacionFinal = "Cumplimiento Logistico Satisfactorio";
                            }
                        } else {
                            if (promGeneral >= 100) {
                                clasificacionFinal = "Cumplimiento Logistico Moderado";
                            } else {
                                clasificacionFinal = "Cumplimiento Logistico Critico Bajo";
                            }
                        }
                    }
                } else {
                    promGeneral = 0;
                    mayorValor = 0;
                    menorValor = 0;
                    clasificacionFinal = "Sin datos validos";
                }

                // CALCULO DE PORCENTAJES DE VALIDOS, RECHAZADOS Y ESPECIALES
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

                // IMPRESION DEL INFORME GENERAL FINAL
                System.out.println();
                System.out.println("--------------------------------------------------");
                System.out.println("              INFORME GENERAL FINAL               ");
                System.out.println("--------------------------------------------------");
                System.out.println("Total procesado (intentos/lecturas): " + totalIntentos);
                System.out.println("Cantidad de registros validos:        " + validos + " (" + porcentajeValidos + "%)");
                System.out.println("Cantidad de registros rechazados:      " + rechazados + " (" + porcentajeRechazados + "%)");
                System.out.println("Registros especiales (500 paq):       " + especialesGeneral + " (" + porcentajeEspeciales + "% de validos)");
                System.out.println("Suma general acumulada:               " + sumaGeneral);
                System.out.println("Promedio general:                     " + promGeneral);
                System.out.println("Mayor valor registrado:               " + mayorValor);
                System.out.println("Menor valor registrado:               " + menorValor);
                System.out.println("Grupo con mayor promedio:             Grupo " + grupoMejorProm + " (" + mejorPromedioGrupo + ")");
                System.out.println("Grupo con menor promedio:             Grupo " + grupoPeorProm + " (" + peorPromedioGrupo + ")");
                System.out.println("Clasificacion final:                  " + clasificacionFinal);
                System.out.println("==================================================");
            } else {
                if (opcionMenu.equals("2")) {
                    // CONSULTA DEL ULTIMO INFORME GENERADO
                    if (tieneInforme == 1) {
                        System.out.println();
                        System.out.println("--------------------------------------------------");
                        System.out.println("           CONSULTA DE INFORME GENERAL            ");
                        System.out.println("--------------------------------------------------");
                        System.out.println("Total procesado (intentos/lecturas): " + totalIntentos);
                        System.out.println("Cantidad de registros validos:        " + validos + " (" + porcentajeValidos + "%)");
                        System.out.println("Cantidad de registros rechazados:      " + rechazados + " (" + porcentajeRechazados + "%)");
                        System.out.println("Registros especiales (500 paq):       " + especialesGeneral + " (" + porcentajeEspeciales + "% de validos)");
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
                    // CIERRE CONTROLADO DEL PROGRAMA
                    System.out.println("Finalizando el sistema de manera controlada...");
                }
            }
        } while (!opcionMenu.equals("3"));

        scanner.close();
    }
}