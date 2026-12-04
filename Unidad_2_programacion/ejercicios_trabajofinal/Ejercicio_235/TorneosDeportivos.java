import java.util.Scanner;
public class TorneosDeportivos {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String repetirProceso;
        int cantParticipantes, i, j, tamGrupo;
        double puntaje, sumaParcial, promParcial;
        double sumaGeneral, promGeneral, mayorValor, menorValor;
        int totalIntentos, validos, rechazados;
        int rangoCategoria;
        String categoriaRegistro, observacionEspecial, clasificacionFinal;
        tamGrupo = 30;

        do {
            // SE DEFINE LOS VALORES DE CADA VARIABLE
            sumaGeneral = 0;
            totalIntentos = 0;
            validos = 0;
            rechazados = 0;
            mayorValor = -1;
            menorValor = 501;
            // SE PRESENTA EL INICIO DEL SISTEMA
            System.out.println("=== ADMINISTRACION DE TORNEOS DEPORTIVOS ===");
            System.out.print("Ingrese la cantidad de participantes a procesar: ");
            cantParticipantes = scanner.nextInt();

            while (cantParticipantes <= 0) {
                System.out.print("Error: la cantidad de participantes debe ser mayor que 0. Intente nuevamente: ");
                cantParticipantes = scanner.nextInt();
            }

            // CICLO PARA EXTERNO: RECORRE CADA PARTICIPANTE (CADA UNO CON UN GRUPO DE 30 REGISTROS)
            for (i = 1; i <= cantParticipantes; i += 1) {
                sumaParcial = 0;
                System.out.println();
                System.out.println("--- Participante " + i + " (Grupo de " + tamGrupo + " registros) ---");
                // CICLO PARA INTERNO (CICLO ANIDADO): PROCESA LOS 30 REGISTROS DEL GRUPO
                for (j = 1; j <= tamGrupo; j += 1) {
                    System.out.print("Participante " + i + " - Registro " + j + " (0 a 500 puntos): ");
                    puntaje = scanner.nextDouble();
                    totalIntentos = totalIntentos + 1;
                    // CICLO MIENTRAS: VALIDA QUE EL DATO ESTÉ ENTRE 0 Y 500
                    while ((puntaje < 0) || (puntaje > 500)) {
                        rechazados = rechazados + 1;
                        System.out.print("Registro invalido. Debe estar entre 0 y 500. Ingrese nuevamente: ");
                        puntaje = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;
                    }
                    // DATO VÁLIDO CONFIRMADO
                    validos = validos + 1;
                    sumaParcial = sumaParcial + puntaje;
                    sumaGeneral = sumaGeneral + puntaje;
                    // CONDICIÓN SIMPLE: DETECTAR PUNTAJE PERFECTO
                    if (puntaje == 500) {
                        System.out.println("  -> ¡Puntaje maximo alcanzado (500)!");
                    }
                    // CONDICIÓN DOBLE: APROBAR O NO APROBAR EL REGISTRO INDIVIDUAL
                    if (puntaje >= 250) {
                        observacionEspecial = "Supera el umbral base";
                    } else {
                        observacionEspecial = "Por debajo del umbral base";
                    }

                    // DETERMINAR CLAVE NUMÉRICA (1 A 4) PARA ESTRUCTURA MÚLTIPLE SEGUN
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
                    // CONDICIÓN MÚLTIPLE (SEGUN) + DECISIONES ANIDADAS
                    switch (rangoCategoria) {
                        case 1:
                            categoriaRegistro = "Elite";
                            // DECISIÓN ANIDADA DENTRO DE ELITE
                            if (puntaje >= 475) {
                                categoriaRegistro = "Elite Sobresaliente";
                            } else {
                                categoriaRegistro = "Elite Estandar";
                            }
                            break;
                        case 2:
                            categoriaRegistro = "Avanzado";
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
                    // ACTUALIZAR MAYOR Y MENOR VALOR VÁLIDO
                    if (puntaje > mayorValor) {
                        mayorValor = puntaje;
                    }
                    if (puntaje < menorValor) {
                        menorValor = puntaje;
                    }

                    System.out.println("  Clasificacion: " + categoriaRegistro + " | " + observacionEspecial);
                }

                // CÁLCULO DEL PROMEDIO PARCIAL DEL
                promParcial = sumaParcial / tamGrupo;
                System.out.println(">> Promedio parcial del participante " + i + ": " + promParcial);
            }

            // CÁLCULO DE RESULTADOS, CLASIFICACIÓN
            if (validos > 0) {
                promGeneral = sumaGeneral / validos;
                // CLASIFICACIÓN FINAL
                if (promGeneral >= 400) {
                    if (rechazados == 0) {
                        clasificacionFinal = "Desempeño de Excelencia sin Observaciones";
                    } else {
                        clasificacionFinal = "Desempeño de Excelencia con Registros Corregidos";
                    }
                } else {
                    if (promGeneral >= 250) {
                        clasificacionFinal = "Desempeño Competitivo Satisfactorio";
                    } else {
                        if (promGeneral >= 100) {
                            clasificacionFinal = "Desempeño en Desarrollo";
                        } else {
                            clasificacionFinal = "Desempeño Bajo";
                        }
                    }
                }
            } else {
                promGeneral = 0;
                mayorValor = 0;
                menorValor = 0;
                clasificacionFinal = "Sin datos validos";
            }

            // INFORME
            System.out.println();
            System.out.println("------------------------------------------");
            System.out.println("           INFORME GENERAL FINAL          ");
            System.out.println("-------------------------------------");
            System.out.println("Total procesado (intentos/lecturas): " + totalIntentos);
            System.out.println("Cantidad de registros validos:        " + validos);
            System.out.println("Cantidad de registros rechazados:      " + rechazados);
            System.out.println("Promedio general:                     " + promGeneral);
            System.out.println("Mayor valor registrado:               " + mayorValor);
            System.out.println("Menor valor registrado:               " + menorValor);
            System.out.println("Clasificacion final:                  " + clasificacionFinal);
            System.out.println("----------------------------------------------------");
            // CONDICIÓN PARA VOLVER A REALIZAR OTRO TORNEO
            System.out.print("¿Desea procesar otro torneo o lote? (S/N): ");
            repetirProceso = scanner.next().toUpperCase();
        } while (!repetirProceso.equals("S"));
        scanner.close();
    }
}