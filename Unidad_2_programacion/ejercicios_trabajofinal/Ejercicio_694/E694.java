package Ejercicio_694;
import java.util.Scanner;

public class E694 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String opcionMenu;
        int cantGrupos, g, r, tamGrupo;
        double saldo, sumaGrupo, promGrupo;
        double sumaGeneral, promGeneral, mayorValor, menorValor, valorAnterior;
        double mejorPromedioGrupo, peorPromedioGrupo;
        int grupoMejorProm, grupoPeorProm, tieneInforme, tieneAnterior;
        int totalIntentos, validos, rechazados, especialesGeneral, especialesGrupo;
        int repetidosGeneral, repetidosGrupo;
        double porcentajeValidos, porcentajeRechazados, porcentajeEspeciales, porcentajeRepetidos;
        int rangoCategoria;
        String categoriaBancaria, observacionBancaria, clasificacionFinal;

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
        menorValor = 10001;
        mejorPromedioGrupo = -1;
        peorPromedioGrupo = 10001;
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
            System.out.println("=== SISTEMA AVANZADO DE SISTEMA BANCARIO ===");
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
                menorValor = 10001;
                mejorPromedioGrupo = -1;
                peorPromedioGrupo = 10001;
                grupoMejorProm = 0;
                grupoPeorProm = 0;

                System.out.print("Ingrese la cantidad de grupos a procesar: ");
                cantGrupos = scanner.nextInt();

                // VALIDACION DE CANTIDAD DE GRUPOS
                while (cantGrupos <= 0) {
                    System.out.print("Error: la cantidad de grupos debe ser mayor que 0. Intente nuevamente: ");
                    cantGrupos = scanner.nextInt();
                }

                // RECORRIDO DE GRUPOS BANCARIOS
                for (g = 1; g <= cantGrupos; g += 1) {
                    sumaGrupo = 0;
                    especialesGrupo = 0;
                    repetidosGrupo = 0;
                    tieneAnterior = 0;
                    System.out.println();
                    System.out.println("--- INFORME PARCIAL - GRUPO " + g + " (" + tamGrupo + " registros) ---");

                    // RECORRIDO DE SALDOS POR GRUPO
                    for (r = 1; r <= tamGrupo; r += 1) {
                        System.out.print("Grupo " + g + " - Registro " + r + " (0 a 10000 dolares): ");
                        saldo = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;

                        // VALIDACION DE RANGO DE SALDO (0 A 10000 DOLARES)
                        while ((saldo < 0) || (saldo > 10000)) {
                            rechazados = rechazados + 1;
                            System.out.print("Dato invalido. El saldo debe estar entre 0 y 10000 dolares. Ingrese nuevamente: ");
                            saldo = scanner.nextDouble();
                            totalIntentos = totalIntentos + 1;
                        }

                        validos = validos + 1;
                        sumaGrupo = sumaGrupo + saldo;
                        sumaGeneral = sumaGeneral + saldo;

                        // DETECCION DE VALORES REPETIDOS CONSECUTIVOS
                        if (tieneAnterior == 1) {
                            if (saldo == valorAnterior) {
                                repetidosGrupo = repetidosGrupo + 1;
                                repetidosGeneral = repetidosGeneral + 1;
                                System.out.println("  -> Valor repetido respecto al registro anterior (" + saldo + ").");
                            }
                        }

                        valorAnterior = saldo;
                        tieneAnterior = 1;

                        // DETECCION DE REGISTRO ESPECIAL DE SALDO MAXIMO
                        if (saldo == 10000) {
                            especialesGrupo = especialesGrupo + 1;
                            especialesGeneral = especialesGeneral + 1;
                            System.out.println("  -> Registro especial: saldo maximo de 10000 dolares alcanzado!");
                        }

                        // EVALUACION DE SOLVENCIA SOBRE UMBRAL BASE
                        if (saldo >= 1000) {
                            observacionBancaria = "Saldo solvente sobre umbral base";
                        } else {
                            observacionBancaria = "Saldo bajo o en observacion";
                        }

                        // DETERMINACION DE RANGO DE CATEGORIA SEGUN SALDO
                        if (saldo >= 5000) {
                            rangoCategoria = 1;
                        } else {
                            if (saldo >= 1000) {
                                rangoCategoria = 2;
                            } else {
                                if (saldo >= 200) {
                                    rangoCategoria = 3;
                                } else {
                                    rangoCategoria = 4;
                                }
                            }
                        }

                        // CLASIFICACION DETALLADA POR RANGO Y SEGMENTO
                        switch (rangoCategoria) {
                            case 1:
                                if (g <= 2) {
                                    if (saldo >= 8000) {
                                        categoriaBancaria = "Banca Preferencial Segmento Principal VIP";
                                    } else {
                                        categoriaBancaria = "Banca Preferencial Segmento Principal Estandar";
                                    }
                                } else {
                                    if (saldo >= 8000) {
                                        categoriaBancaria = "Banca Preferencial Segmento General VIP";
                                    } else {
                                        categoriaBancaria = "Banca Preferencial Segmento General Estandar";
                                    }
                                }
                                break;
                            case 2:
                                if (saldo >= 2500) {
                                    categoriaBancaria = "Saldo Alto Consolidado";
                                } else {
                                    categoriaBancaria = "Saldo Alto Regular";
                                }
                                break;
                            case 3:
                                categoriaBancaria = "Saldo Moderado";
                                break;
                            case 4:
                                categoriaBancaria = "Saldo Minimo";
                                break;
                            default:
                                categoriaBancaria = "";
                                break;
                        }

                        // ACTUALIZACION DE VALORES MAXIMO Y MINIMO GLOBALES
                        if (saldo > mayorValor) {
                            mayorValor = saldo;
                        }

                        if (saldo < menorValor) {
                            menorValor = saldo;
                        }

                        System.out.println("  Clasificacion: " + categoriaBancaria + " | " + observacionBancaria);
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
                    if (menorValor > 10000) {
                        menorValor = 0;
                    }
                    if (promGeneral >= 5000) {
                        if (rechazados == 0) {
                            clasificacionFinal = "Cartera Bancaria Preferencial sin Rechazos";
                        } else {
                            clasificacionFinal = "Cartera Bancaria Preferencial con Registros Corregidos";
                        }
                    } else {
                        if (promGeneral >= 1000) {
                            if (especialesGeneral >= 5) {
                                clasificacionFinal = "Cartera Bancaria Solvente con multiples saldos maximos";
                            } else {
                                clasificacionFinal = "Cartera Bancaria Solvente Sostenida";
                            }
                        } else {
                            if (promGeneral >= 200) {
                                clasificacionFinal = "Cartera Bancaria Moderada";
                            } else {
                                clasificacionFinal = "Cartera Bancaria Critica";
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
                System.out.println("Registros especiales (10000 dlrs):    " + especialesGeneral + " (" + porcentajeEspeciales + "% de validos)");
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
                        System.out.println("Registros especiales (10000 dlrs):    " + especialesGeneral + " (" + porcentajeEspeciales + "% de validos)");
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