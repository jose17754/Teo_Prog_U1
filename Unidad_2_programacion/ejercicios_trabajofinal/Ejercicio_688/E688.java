package Ejercicio_688;
import java.util.Scanner;
public class E688 {
//defiimos clase pricipal y metodo main
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //variables de control y acumuladores
        String opcionMenu;
        int cantGrupos, g, r, tamGrupo;
        double importe, sumaGrupo, promGrupo;
        double sumaGeneral, promGeneral, mayorValor, menorValor;
        double impuestoRegistro, tasaImpuesto, sumaImpuestoGrupo, sumaImpuestoGeneral;
        double mejorPromedioGrupo, peorPromedioGrupo;
        int grupoMejorProm, grupoPeorProm, tieneInforme;
        int totalIntentos, validos, rechazados, especialesGeneral, especialesGrupo;
        double porcentajeValidos, porcentajeRechazados, porcentajeEspeciales;
        int rangoCategoria;
        String categoriaFactura, observacionFactura, clasificacionFinal;
        //inicializamos variables
        tamGrupo = 30;
        tieneInforme = 0;
        sumaGeneral = 0;
        sumaImpuestoGeneral = 0;
        totalIntentos = 0;
        validos = 0;
        rechazados = 0;
        especialesGeneral = 0;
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
        clasificacionFinal = "Sin ejecucion registrada";
        //se inicia el bucle principal del menu
        do {
            System.out.println();
            System.out.println("=== SISTEMA AVANZADO DE FACTURACION ===");
            System.out.println("1. Ejecutar procesamiento de grupos y registros");
            System.out.println("2. Consultar ultimo informe general");
            System.out.println("3. Salir del sistema");
            System.out.print("Seleccione una opcion (1-3): ");
            opcionMenu = scanner.next().toUpperCase();

            while ((!opcionMenu.equals("1")) && (!opcionMenu.equals("2")) && (!opcionMenu.equals("3"))) {
                System.out.print("Opcion invalida. Seleccione 1, 2 o 3: ");
                opcionMenu = scanner.next().toUpperCase();
            }
            //uso de if para determinar la opcion seleccionada
            if (opcionMenu.equals("1")) {
                sumaGeneral = 0;
                sumaImpuestoGeneral = 0;
                totalIntentos = 0;
                validos = 0;
                rechazados = 0;
                especialesGeneral = 0;
                mayorValor = -1;
                menorValor = 10001;
                mejorPromedioGrupo = -1;
                peorPromedioGrupo = 10001;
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
                    sumaImpuestoGrupo = 0;
                    especialesGrupo = 0;
                    System.out.println();
                    System.out.println("--- INFORME PARCIAL - GRUPO " + g + " (" + tamGrupo + " registros) ---");

                    for (r = 1; r <= tamGrupo; r += 1) {
                        System.out.print("Grupo " + g + " - Registro " + r + " (1 a 10000 dolares): ");
                        importe = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;

                        while ((importe < 1) || (importe > 10000)) {
                            rechazados = rechazados + 1;
                            System.out.print("Dato invalido. El importe debe estar entre 1 y 10000 dolares. Ingrese nuevamente: ");
                            importe = scanner.nextDouble();
                            totalIntentos = totalIntentos + 1;
                        }

                        validos = validos + 1;
                        sumaGrupo = sumaGrupo + importe;
                        sumaGeneral = sumaGeneral + importe;

                        if (importe >= 1000) {
                            tasaImpuesto = 0.15;
                        } else {
                            tasaImpuesto = 0.12;
                        }

                        impuestoRegistro = importe * tasaImpuesto;
                        sumaImpuestoGrupo = sumaImpuestoGrupo + impuestoRegistro;
                        sumaImpuestoGeneral = sumaImpuestoGeneral + impuestoRegistro;

                        if (importe == 10000) {
                            especialesGrupo = especialesGrupo + 1;
                            especialesGeneral = especialesGeneral + 1;
                            System.out.println("  -> Registro especial: importe maximo de 10000 dolares!");
                        }

                        if (importe >= 500) {
                            observacionFactura = "Factura de alto valor comercial";
                        } else {
                            observacionFactura = "Factura de valor estandar o menor";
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
                        switch (rangoCategoria) {
                            case 1:
                                if (g <= 2) {
                                    if (importe >= 8000) {
                                        categoriaFactura = "Corporativa Lote Principal Alta";
                                    } else {
                                        categoriaFactura = "Corporativa Lote Principal Moderada";
                                    }
                                } else {
                                    if (importe >= 8000) {
                                        categoriaFactura = "Corporativa Lote General Alta";
                                    } else {
                                        categoriaFactura = "Corporativa Lote General Moderada";
                                    }
                                }
                                break;
                            case 2:
                                if (importe >= 2500) {
                                    categoriaFactura = "Comercial Mayorista Extendida";
                                } else {
                                    categoriaFactura = "Comercial Mayorista Base";
                                }
                                break;
                            case 3:
                                categoriaFactura = "Facturacion Media";
                                break;
                            case 4:
                                categoriaFactura = "Facturacion Menor";
                                break;
                            default:
                                categoriaFactura = "";
                                break;
                        }

                        if (importe > mayorValor) {
                            mayorValor = importe;
                        }

                        if (importe < menorValor) {
                            menorValor = importe;
                        }
                        // Mostrar detalles del registro procesado
                        System.out.println("  Clasificacion: " + categoriaFactura + " | Impuesto: " + impuestoRegistro + " | " + observacionFactura);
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

                    System.out.println(">> Suma parcial grupo " + g + ": " + sumaGrupo + " | Impuestos parciales: " + sumaImpuestoGrupo + " | Promedio parcial: " + promGrupo + " | Especiales grupo: " + especialesGrupo);
                }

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
                            clasificacionFinal = "Facturacion Corporativa Superior sin Rechazos";
                        } else {
                            clasificacionFinal = "Facturacion Corporativa Superior con Registros Corregidos";
                        }
                    } else {
                        if (promGeneral >= 1000) {
                            if (especialesGeneral >= 5) {
                                clasificacionFinal = "Facturacion Comercial Alta con multiples importes maximos";
                            } else {
                                clasificacionFinal = "Facturacion Comercial Alta Sostenida";
                            }
                        } else {
                            if (promGeneral >= 250) {
                                clasificacionFinal = "Facturacion Operativa Moderada";
                            } else {
                                clasificacionFinal = "Facturacion Operativa Baja";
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
                // Mostrar informe general final
                System.out.println("--------------------------------------------------");
                System.out.println("              INFORME GENERAL FINAL               ");
                System.out.println("--------------------------------------------------");
                System.out.println("Total procesado (intentos/lecturas): " + totalIntentos);
                System.out.println("Cantidad de registros validos:        " + validos + " (" + porcentajeValidos + "%)");
                System.out.println("Cantidad de registros rechazados:      " + rechazados + " (" + porcentajeRechazados + "%)");
                System.out.println("Registros especiales (10000 dlrs):    " + especialesGeneral + " (" + porcentajeEspeciales + "% de validos)");
                System.out.println("Suma general acumulada:               " + sumaGeneral);
                System.out.println("Impuesto total acumulado:             " + sumaImpuestoGeneral);
                System.out.println("Promedio general:                     " + promGeneral);
                System.out.println("Mayor valor registrado:               " + mayorValor);
                System.out.println("Menor valor registrado:               " + menorValor);
                System.out.println("Grupo con mayor promedio:             Grupo " + grupoMejorProm + " (" + mejorPromedioGrupo + ")");
                System.out.println("Grupo con menor promedio:             Grupo " + grupoPeorProm + " (" + peorPromedioGrupo + ")");
                System.out.println("Clasificacion final:                  " + clasificacionFinal);
            } else {
                    // Mostrar informe general si ya se ha procesado al menos un grupo
                if (opcionMenu.equals("2")) {
                    if (tieneInforme == 1) {
                        System.out.println("--------------------------------------------------");
                        System.out.println("           CONSULTA DE INFORME GENERAL            ");
                        System.out.println("--------------------------------------------------");
                        System.out.println("Total procesado (intentos/lecturas): " + totalIntentos);
                        System.out.println("Cantidad de registros validos:        " + validos + " (" + porcentajeValidos + "%)");
                        System.out.println("Cantidad de registros rechazados:      " + rechazados + " (" + porcentajeRechazados + "%)");
                        System.out.println("Registros especiales (10000 dlrs):    " + especialesGeneral + " (" + porcentajeEspeciales + "% de validos)");
                        System.out.println("Suma general acumulada:               " + sumaGeneral);
                        System.out.println("Impuesto total acumulado:             " + sumaImpuestoGeneral);
                        System.out.println("Promedio general:                     " + promGeneral);
                        System.out.println("Mayor valor registrado:               " + mayorValor);
                        System.out.println("Menor valor registrado:               " + menorValor);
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
            // Mostrar mensaje de salida del sistema
        } while (!opcionMenu.equals("3"));

        scanner.close();
    }
}