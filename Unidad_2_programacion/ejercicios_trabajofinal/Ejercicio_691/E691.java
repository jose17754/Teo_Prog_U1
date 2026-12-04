package Ejercicio_691;
import java.util.Scanner;

public class E691 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String opcionMenu;
        int cantGrupos, g, r, tamGrupo;
        double promedio, sumaGrupo, promGrupo;
        double sumaGeneral, promGeneral, mayorValor, menorValor, valorAnterior;
        double mejorPromedioGrupo, peorPromedioGrupo;
        int grupoMejorProm, grupoPeorProm, tieneInforme, tieneAnterior;
        int totalIntentos, validos, rechazados, especialesGeneral, especialesGrupo;
        int repetidosGeneral, repetidosGrupo;
        double porcentajeValidos, porcentajeRechazados, porcentajeEspeciales, porcentajeRepetidos;
        int rangoCategoria;
        String categoriaAcademica, observacionAcademica, clasificacionFinal;

        // INICIALIZACION DE PARAMETROS Y ACUMULADORES GENERALES
        tamGrupo = 40;
        tieneInforme = 0;
        sumaGeneral = 0;
        totalIntentos = 0;
        validos = 0;
        rechazados = 0;
        especialesGeneral = 0;
        repetidosGeneral = 0;
        mayorValor = -1;
        menorValor = 101;
        mejorPromedioGrupo = -1;
        peorPromedioGrupo = 101;
        grupoMejorProm = 0;
        grupoPeorProm = 0;
        promGeneral = 0;
        porcentajeValidos = 0;
        porcentajeRechazados = 0;
        porcentajeEspeciales = 0;
        porcentajeRepetidos = 0;
        valorAnterior = 0;
        clasificacionFinal = "Sin ejecucion registrada";

        // BUCLE PRINCIPAL DEL MENU INTERACTIVO
        do {
            System.out.println();
            System.out.println("=== SISTEMA AVANZADO DE CALIFICACIONES ACADEMICAS ===");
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
                repetidosGeneral = 0;
                mayorValor = -1;
                menorValor = 101;
                mejorPromedioGrupo = -1;
                peorPromedioGrupo = 101;
                grupoMejorProm = 0;
                grupoPeorProm = 0;

                System.out.print("Ingrese la cantidad de grupos a procesar: ");
                cantGrupos = scanner.nextInt();

                // VALIDACION DE CANTIDAD DE GRUPOS
                while (cantGrupos <= 0) {
                    System.out.print("Error: la cantidad de grupos debe ser mayor que 0. Intente nuevamente: ");
                    cantGrupos = scanner.nextInt();
                }

                // RECORRIDO DE GRUPOS ACADEMICOS
                for (g = 1; g <= cantGrupos; g += 1) {
                    sumaGrupo = 0;
                    especialesGrupo = 0;
                    repetidosGrupo = 0;
                    tieneAnterior = 0;
                    System.out.println();
                    System.out.println("--- INFORME PARCIAL - GRUPO " + g + " (" + tamGrupo + " registros) ---");

                    // RECORRIDO DE CALIFICACIONES POR GRUPO
                    for (r = 1; r <= tamGrupo; r += 1) {
                        System.out.print("Grupo " + g + " - Registro " + r + " (0 a 100 puntos): ");
                        promedio = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;

                        // VALIDACION DE RANGO DE CALIFICACION (0 A 100)
                        while ((promedio < 0) || (promedio > 100)) {
                            rechazados = rechazados + 1;
                            System.out.print("Dato invalido. El promedio debe estar entre 0 y 100. Ingrese nuevamente: ");
                            promedio = scanner.nextDouble();
                            totalIntentos = totalIntentos + 1;
                        }

                        validos = validos + 1;
                        sumaGrupo = sumaGrupo + promedio;
                        sumaGeneral = sumaGeneral + promedio;

                        // DETECCION DE VALORES REPETIDOS CONSECUTIVOS
                        if (tieneAnterior == 1) {
                            if (promedio == valorAnterior) {
                                repetidosGrupo = repetidosGrupo + 1;
                                repetidosGeneral = repetidosGeneral + 1;
                                System.out.println("  -> Valor repetido respecto al registro anterior (" + promedio + ").");
                            }
                        }

                        valorAnterior = promedio;
                        tieneAnterior = 1;

                        // DETECCION DE REGISTRO ESPECIAL DE CALIFICACION PERFECTA
                        if (promedio == 100) {
                            especialesGrupo = especialesGrupo + 1;
                            especialesGeneral = especialesGeneral + 1;
                            System.out.println("  -> Registro especial: calificacion perfecta de 100 puntos!");
                        }

                        // EVALUACION DE APROBACION ACADEMICA
                        if (promedio >= 70) {
                            observacionAcademica = "Aprueba asignatura o nivel";
                        } else {
                            observacionAcademica = "No aprueba y requiere recuperacion";
                        }

                        // DETERMINACION DE RANGO DE CATEGORIA SEGUN PROMEDIO
                        if (promedio >= 90) {
                            rangoCategoria = 1;
                        } else {
                            if (promedio >= 70) {
                                rangoCategoria = 2;
                            } else {
                                if (promedio >= 50) {
                                    rangoCategoria = 3;
                                } else {
                                    rangoCategoria = 4;
                                }
                            }
                        }

                        // CLASIFICACION DETALLADA POR RANGO Y PARALELO
                        switch (rangoCategoria) {
                            case 1:
                                if (g <= 2) {
                                    if (promedio >= 95) {
                                        categoriaAcademica = "Excelencia Paralelo Principal Honor";
                                    } else {
                                        categoriaAcademica = "Excelencia Paralelo Principal";
                                    }
                                } else {
                                    if (promedio >= 95) {
                                        categoriaAcademica = "Excelencia Paralelo General Honor";
                                    } else {
                                        categoriaAcademica = "Excelencia Paralelo General";
                                    }
                                }
                                break;
                            case 2:
                                if (promedio >= 80) {
                                    categoriaAcademica = "Aprobado Destacado";
                                } else {
                                    categoriaAcademica = "Aprobado Regular";
                                }
                                break;
                            case 3:
                                categoriaAcademica = "Supletorio o En Recuperacion";
                                break;
                            case 4:
                                categoriaAcademica = "Reprobado Critico";
                                break;
                            default:
                                categoriaAcademica = "";
                                break;
                        }

                        // ACTUALIZACION DE VALORES MAXIMO Y MINIMO GLOBALES
                        if (promedio > mayorValor) {
                            mayorValor = promedio;
                        }

                        if (promedio < menorValor) {
                            menorValor = promedio;
                        }

                        System.out.println("  Clasificacion: " + categoriaAcademica + " | " + observacionAcademica);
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

                    System.out.println(">> Suma parcial grupo " + g + ": " + sumaGrupo + " | Promedio parcial: " + promGrupo + " | Especiales grupo: " + especialesGrupo + " | Repetidos consecutivos grupo: " + repetidosGrupo);
                }

                // CALCULO DE PROMEDIO GENERAL Y CLASIFICACION FINAL DEL SISTEMA
                if (validos > 0) {
                    promGeneral = sumaGeneral / validos;
                    if (mayorValor < 0) {
                        mayorValor = 0;
                    }
                    if (menorValor > 100) {
                        menorValor = 0;
                    }
                    if (promGeneral >= 90) {
                        if (rechazados == 0) {
                            clasificacionFinal = "Rendimiento Academico de Excelencia sin Rechazos";
                        } else {
                            clasificacionFinal = "Rendimiento Academico de Excelencia con Registros Corregidos";
                        }
                    } else {
                        if (promGeneral >= 70) {
                            if (especialesGeneral >= 5) {
                                clasificacionFinal = "Rendimiento Academico Satisfactorio con multiples puntajes maximos";
                            } else {
                                clasificacionFinal = "Rendimiento Academico Satisfactorio";
                            }
                        } else {
                            if (promGeneral >= 50) {
                                clasificacionFinal = "Rendimiento Academico en Recuperacion";
                            } else {
                                clasificacionFinal = "Rendimiento Academico Deficiente";
                            }
                        }
                    }
                } else {
                    promGeneral = 0;
                    mayorValor = 0;
                    menorValor = 0;
                    clasificacionFinal = "Sin datos validos";
                }

                // CALCULO DE PORCENTAJES DE VALIDOS, RECHAZADOS, ESPECIALES Y REPETIDOS
                if (totalIntentos > 0) {
                    porcentajeValidos = (validos * 100.0) / totalIntentos;
                    porcentajeRechazados = (rechazados * 100.0) / totalIntentos;
                } else {
                    porcentajeValidos = 0;
                    porcentajeRechazados = 0;
                }

                if (validos > 0) {
                    porcentajeEspeciales = (especialesGeneral * 100.0) / validos;
                    porcentajeRepetidos = (repetidosGeneral * 100.0) / validos;
                } else {
                    porcentajeEspeciales = 0;
                    porcentajeRepetidos = 0;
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
                System.out.println("Registros especiales (100 pts):       " + especialesGeneral + " (" + porcentajeEspeciales + "% de validos)");
                System.out.println("Valores repetidos consecutivos:       " + repetidosGeneral + " (" + porcentajeRepetidos + "% de validos)");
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
                        System.out.println("Registros especiales (100 pts):       " + especialesGeneral + " (" + porcentajeEspeciales + "% de validos)");
                        System.out.println("Valores repetidos consecutivos:       " + repetidosGeneral + " (" + porcentajeRepetidos + "% de validos)");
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