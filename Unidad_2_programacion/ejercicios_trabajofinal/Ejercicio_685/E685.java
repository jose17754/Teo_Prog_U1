package Ejercicio_685;
import java.util.Scanner;

public class E685 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String opcionMenu;
        int cantGrupos, g, r, tamGrupo;
        double puntaje, sumaGrupo, promGrupo;
        double sumaGeneral, promGeneral, mayorValor, menorValor;
        double mejorPromedioGrupo, peorPromedioGrupo;
        int grupoMejorProm, grupoPeorProm, tieneInforme;
        int totalIntentos, validos, rechazados, especialesGeneral, especialesGrupo;
        double porcentajeValidos, porcentajeRechazados, porcentajeEspeciales;
        int rangoCategoria;
        String categoriaRegistro, observacionEspecial, clasificacionFinal;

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

        do {
            System.out.println();
            System.out.println("=== SISTEMA AVANZADO DE ADMINISTRACION DE TORNEOS DEPORTIVOS ===");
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
                menorValor = 501;
                mejorPromedioGrupo = -1;
                peorPromedioGrupo = 501;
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
                        System.out.print("Grupo " + g + " - Registro " + r + " (0 a 500 puntos): ");
                        puntaje = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;

                        while ((puntaje < 0) || (puntaje > 500)) {
                            rechazados = rechazados + 1;
                            System.out.print("Dato invalido. La puntuacion debe estar entre 0 y 500. Ingrese nuevamente: ");
                            puntaje = scanner.nextDouble();
                            totalIntentos = totalIntentos + 1;
                        }

                        validos = validos + 1;
                        sumaGrupo = sumaGrupo + puntaje;
                        sumaGeneral = sumaGeneral + puntaje;

                        if (puntaje == 500) {
                            especialesGrupo = especialesGrupo + 1;
                            especialesGeneral = especialesGeneral + 1;
                            System.out.println("  -> Registro especial: puntaje perfecto de 500!");
                        }

                        if (puntaje >= 250) {
                            observacionEspecial = "Cumple umbral competitivo";
                        } else {
                            observacionEspecial = "Por debajo del umbral competitivo";
                        }

                        if (puntaje >= 400) {
                            rangoCategoria = 1;
                        } else {
                            if (puntaje >= 250) {
                                rangoCategoria = 2;
                            } else {
                                if (puntaje >= 100) {
                                    rangoCategoria = 3;
                                } else {
                                    rangoCategoria = 4;
                                }
                            }
                        }

                        switch (rangoCategoria) {
                            case 1:
                                if (g <= 2) {
                                    if (puntaje >= 475) {
                                        categoriaRegistro = "Elite Serie Principal Sobresaliente";
                                    } else {
                                        categoriaRegistro = "Elite Serie Principal";
                                    }
                                } else {
                                    if (puntaje >= 475) {
                                        categoriaRegistro = "Elite Serie General Sobresaliente";
                                    } else {
                                        categoriaRegistro = "Elite Serie General";
                                    }
                                }
                                break;
                            case 2:
                                if (puntaje >= 325) {
                                    categoriaRegistro = "Avanzado Alto";
                                } else {
                                    categoriaRegistro = "Avanzado Regular";
                                }
                                break;
                            case 3:
                                categoriaRegistro = "Intermedio";
                                break;
                            case 4:
                                categoriaRegistro = "Inicial";
                                break;
                            default:
                                categoriaRegistro = "";
                                break;
                        }

                        if (puntaje > mayorValor) {
                            mayorValor = puntaje;
                        }

                        if (puntaje < menorValor) {
                            menorValor = puntaje;
                        }

                        System.out.println("  Clasificacion: " + categoriaRegistro + " | " + observacionEspecial);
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
                            clasificacionFinal = "Desempeno Deportivo de Excelencia sin Rechazos";
                        } else {
                            clasificacionFinal = "Desempeno Deportivo de Excelencia con Registros Corregidos";
                        }
                    } else {
                        if (promGeneral >= 250) {
                            if (especialesGeneral >= 5) {
                                clasificacionFinal = "Desempeno Competitivo Alto con multiples puntajes maximos";
                            } else {
                                clasificacionFinal = "Desempeno Competitivo Satisfactorio";
                            }
                        } else {
                            if (promGeneral >= 100) {
                                clasificacionFinal = "Desempeno Deportivo en Desarrollo";
                            } else {
                                clasificacionFinal = "Desempeno Deportivo Bajo";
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

                System.out.println();
                System.out.println("--------------------------------------------------");
                System.out.println("              INFORME GENERAL FINAL               ");
                System.out.println("--------------------------------------------------");
                System.out.println("Total procesado (intentos/lecturas): " + totalIntentos);
                System.out.println("Cantidad de registros validos:        " + validos + " (" + porcentajeValidos + "%)");
                System.out.println("Cantidad de registros rechazados:      " + rechazados + " (" + porcentajeRechazados + "%)");
                System.out.println("Registros especiales (500 pts):       " + especialesGeneral + " (" + porcentajeEspeciales + "% de validos)");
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
                    if (tieneInforme == 1) {
                        System.out.println();
                        System.out.println("--------------------------------------------------");
                        System.out.println("           CONSULTA DE INFORME GENERAL            ");
                        System.out.println("--------------------------------------------------");
                        System.out.println("Total procesado (intentos/lecturas): " + totalIntentos);
                        System.out.println("Cantidad de registros validos:        " + validos + " (" + porcentajeValidos + "%)");
                        System.out.println("Cantidad de registros rechazados:      " + rechazados + " (" + porcentajeRechazados + "%)");
                        System.out.println("Registros especiales (500 pts):       " + especialesGeneral + " (" + porcentajeEspeciales + "% de validos)");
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
        } while (!opcionMenu.equals("3"));

        scanner.close();
    }
}