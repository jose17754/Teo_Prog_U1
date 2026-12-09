package Ejercicio_687;
import java.util.Scanner;
public class E687 {
    //se define la clase principal que contiene el método main
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //se declaran las variables necesarias para el procesamiento de los grupos y registros
        String opcionMenu;
        int cantGrupos, g, r, tamGrupo;
        double horasTrabajadas, sumaGrupo, promGrupo;
        double sumaGeneral, promGeneral, mayorValor, menorValor;
        double mejorPromedioGrupo, peorPromedioGrupo;
        int grupoMejorProm, grupoPeorProm, tieneInforme;
        int totalIntentos, validos, rechazados, especialesGeneral, especialesGrupo;
        double porcentajeValidos, porcentajeRechazados, porcentajeEspeciales;
        int rangoCategoria;
        String categoriaAsistencia, observacionAsistencia, clasificacionFinal;
        //se inicializan las variables con valores predeterminados
        tamGrupo = 30;
        tieneInforme = 0;
        sumaGeneral = 0;
        totalIntentos = 0;
        validos = 0;
        rechazados = 0;
        especialesGeneral = 0;
        mayorValor = -1;
        menorValor = 241;
        mejorPromedioGrupo = -1;
        peorPromedioGrupo = 241;
        grupoMejorProm = 0;
        grupoPeorProm = 0;
        promGeneral = 0;
        porcentajeValidos = 0;
        porcentajeRechazados = 0;
        porcentajeEspeciales = 0;
        clasificacionFinal = "Sin ejecucion registrada";
        //se inicia un bucle do-while para mostrar el menú y procesar las opciones seleccionadas por el usuario
        do {
            System.out.println();
            System.out.println("=SISTEMA AVANZADO DE CONTROL DE ASISTENCIA=");
            System.out.println("1. Ejecutar procesamiento de grupos y registros");
            System.out.println("2. Consultar ultimo informe general");
            System.out.println("3. Salir del sistema");
            System.out.print("Seleccione una opcion (1-3): ");
            opcionMenu = scanner.next().toUpperCase();
            //se valida que la opción ingresada sea válida (1, 2 o 3)
            while ((!opcionMenu.equals("1")) && (!opcionMenu.equals("2")) && (!opcionMenu.equals("3"))) {
                System.out.print("Opcion invalida. Seleccione 1, 2 o 3: ");
                opcionMenu = scanner.next().toUpperCase();
            }
            //se procesan las opciones seleccionadas por el usuario
            if (opcionMenu.equals("1")) {
                sumaGeneral = 0;
                totalIntentos = 0;
                validos = 0;
                rechazados = 0;
                especialesGeneral = 0;
                mayorValor = -1;
                menorValor = 241;
                mejorPromedioGrupo = -1;
                peorPromedioGrupo = 241;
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
                        System.out.print("Grupo " + g + " - Registro " + r + " (0 a 240 horas): ");
                        horasTrabajadas = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;

                        while ((horasTrabajadas < 0) || (horasTrabajadas > 240)) {
                            rechazados = rechazados + 1;
                            System.out.print("Dato invalido. Las horas trabajadas deben estar entre 0 y 240. Ingrese nuevamente: ");
                            horasTrabajadas = scanner.nextDouble();
                            totalIntentos = totalIntentos + 1;
                        }

                        validos = validos + 1;
                        sumaGrupo = sumaGrupo + horasTrabajadas;
                        sumaGeneral = sumaGeneral + horasTrabajadas;

                        if (horasTrabajadas == 240) {
                            especialesGrupo = especialesGrupo + 1;
                            especialesGeneral = especialesGeneral + 1;
                            System.out.println("  -> Registro especial: tope maximo de 240 horas alcanzado!");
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
                        //se determina la categoría de asistencia según el rango de horas trabajadas y el grupo mediate un switch-case
                        switch (rangoCategoria) {
                            case 1:
                                if (g <= 2) {
                                    if (horasTrabajadas >= 220) {
                                        categoriaAsistencia = "Sobrecarga Turno Principal Alta";
                                    } else {
                                        categoriaAsistencia = "Sobrecarga Turno Principal Moderada";
                                    }
                                } else {
                                    if (horasTrabajadas >= 220) {
                                        categoriaAsistencia = "Sobrecarga Turno General Alta";
                                    } else {
                                        categoriaAsistencia = "Sobrecarga Turno General Moderada";
                                    }
                                }
                                break;
                            case 2:
                                if (horasTrabajadas >= 180) {
                                    categoriaAsistencia = "Jornada Completa Extendida";
                                } else {
                                    categoriaAsistencia = "Jornada Completa Estandar";
                                }
                                break;
                            case 3:
                                categoriaAsistencia = "Jornada Parcial";
                                break;
                            case 4:
                                categoriaAsistencia = "Jornada Baja";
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
                //se calcula el promedio general y se determina la clasificación final según los criterios establecidos
                if (validos > 0) {
                    promGeneral = sumaGeneral / validos;
                    if (mayorValor < 0) {
                        mayorValor = 0;
                    }
                    if (menorValor > 240) {
                        menorValor = 0;
                    }
                    if (promGeneral >= 200) {
                        if (rechazados == 0) {
                            clasificacionFinal = "Asistencia Laboral Superior sin Rechazos";
                        } else {
                            clasificacionFinal = "Asistencia Laboral Superior con Registros Corregidos";
                        }
                    } else {
                        if (promGeneral >= 160) {
                            if (especialesGeneral >= 5) {
                                clasificacionFinal = "Asistencia Completa con multiples topes maximos";
                            } else {
                                clasificacionFinal = "Asistencia Completa Satisfactoria";
                            }
                        } else {
                            if (promGeneral >= 80) {
                                clasificacionFinal = "Asistencia Parcial en Seguimiento";
                            } else {
                                clasificacionFinal = "Asistencia Laboral Critica Baja";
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

                tieneInforme=1;
                //se muestra el informe general final con los resultados del procesamiento de los grupos y registros
                System.out.println("--------------------------------------------------");
                System.out.println("              INFORME GENERAL FINAL               ");
                System.out.println("--------------------------------------------------");
                System.out.println("Total procesado (intentos/lecturas): " + totalIntentos);
                System.out.println("Cantidad de registros validos:       " + validos + " (" + porcentajeValidos + "%)");
                System.out.println("Cantidad de registros rechazado     " + rechazados + " (" + porcentajeRechazados + "%)");
                System.out.println("Registros especiales (240 hrs)       " + especialesGeneral + " (" + porcentajeEspeciales + "% de validos)");
                System.out.println("Suma general acumulada:               " + sumaGeneral);
                System.out.println("Promedio general:                   " + promGeneral);
                System.out.println("Mayor valor registrado:              " + mayorValor);
                System.out.println("Menor valor registrado:             " + menorValor);
                System.out.println("Grupo con mayor promedio            Grupo " + grupoMejorProm + " (" + mejorPromedioGrupo + ")");
                System.out.println("Grupo con menor promedio:           Grupo " + grupoPeorProm + " (" + peorPromedioGrupo + ")");
                System.out.println("Clasificacion final:               " + clasificacionFinal);
            } else {
                if (opcionMenu.equals("2")) {
                    if (tieneInforme == 1) {
                        System.out.println("--------------------------------------------------");
                        System.out.println("           CONSULTA DE INFORME GENERAL            ");
                        System.out.println("--------------------------------------------------");
                        System.out.println("Total procesado (intentos/lecturas): " + totalIntentos);
                        System.out.println("Cantidad de registros validos:       " + validos + " (" + porcentajeValidos + "%)");
                        System.out.println("Cantidad de registros rechazados:     " + rechazados + " (" + porcentajeRechazados + "%)");
                        System.out.println("Registros especiales (240 hrs):      " + especialesGeneral + " (" + porcentajeEspeciales + "% de validos)");
                        System.out.println("Suma general acumulada:             " + sumaGeneral);
                        System.out.println("Promedio general:                    " + promGeneral);
                        System.out.println("Mayor valor registrado:            " + mayorValor);
                        System.out.println("Menor valor registrado:              " + menorValor);
                        System.out.println("Grupo con mayor promedio:             Grupo " + grupoMejorProm + " (" + mejorPromedioGrupo + ")");
                        System.out.println("Grupo con menor promedio:             Grupo " + grupoPeorProm + " (" + peorPromedioGrupo + ")");
                        System.out.println("Clasificacion final:                  " + clasificacionFinal);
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