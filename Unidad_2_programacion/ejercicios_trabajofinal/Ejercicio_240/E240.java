package Ejercicio_240;
import java.util.Scanner;
public class E240 {
    //Se define la funcion principal main
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Variables de control y acumuladores
        String repetirProceso;
        int cantParticipantes, i, j, tamGrupo;
        double nivelAlcanzado, sumaParcial, promParcial;
        double sumaGeneral, promGeneral, mayorValor, menorValor;
        int totalIntentos, validos, rechazados;
        int rangoCategoria;
        String categoriaNivel, observacionNivel, clasificacionFinal;

        tamGrupo=30;
        // Bucle principal para repetir el proceso según la elección del usuario
        do {
            sumaGeneral = 0;
            totalIntentos = 0;
            validos = 0;
            rechazados = 0;
            mayorValor = -1;
            menorValor = 101;
            //Inicio del proceso
            System.out.println("ADMINISTRACION DE UNA ACADEMIA");
            System.out.print("Ingrese la cantidad de participantes a procesar");
            cantParticipantes = scanner.nextInt();
            // Validación de la cantidad de participantes
            while (cantParticipantes <= 0) {
                System.out.print("Error: la cantidad de participantes debe ser mayor que 0. Intente nuevamente: ");
                cantParticipantes = scanner.nextInt();
            }

            for (i = 1; i <= cantParticipantes; i += 1) {
                sumaParcial = 0;
                System.out.println();
                System.out.println("Participante " + i + " (Grupo de " + tamGrupo + " registros)");

                for (j = 1; j <= tamGrupo; j += 1) {
                    System.out.print("Participante " + i + " - Registro " + j + " (0 a 100 puntos): ");
                    nivelAlcanzado = scanner.nextDouble();
                    totalIntentos = totalIntentos + 1;
                    // Validación del nivel alcanzado
                    while ((nivelAlcanzado < 0) || (nivelAlcanzado > 100)) {
                        rechazados = rechazados + 1;
                        System.out.print("Registro invalido. Debe estar entre 0 y 100 puntos. Ingrese nuevamente: ");
                        nivelAlcanzado = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;
                    }

                    validos+=1;
                    sumaParcial=sumaParcial+nivelAlcanzado;
                    sumaGeneral=sumaGeneral+nivelAlcanzado;
                    // Clasificación del nivel alcanzado
                    if (nivelAlcanzado == 100) {
                        System.out.println("  -> ¡Puntaje maximo alcanzado (100)!");
                    }

                    if (nivelAlcanzado >= 70) {
                        observacionNivel = "Aprueba la evaluacion";
                    } else {
                        observacionNivel = "No aprueba la evaluacion";
                    }

                    if (nivelAlcanzado >= 90) {
                        rangoCategoria = 1;
                    } else {
                        if (nivelAlcanzado >= 70) {
                            rangoCategoria = 2;
                        } else {
                            if (nivelAlcanzado >= 50) {
                                rangoCategoria = 3;
                            } else {
                                rangoCategoria = 4;
                            }
                        }
                    }
                    // Clasificación de la categoría según el rango mediate un switch
                    switch (rangoCategoria) {
                        case 1:
                            categoriaNivel = "Sobresaliente";
                            if (nivelAlcanzado >= 95) {
                                categoriaNivel = "Sobresaliente con Honores";
                            } else {
                                categoriaNivel = "Sobresaliente Regular";
                            }
                            break;
                        case 2:
                            categoriaNivel = "Satisfactorio";
                            break;
                        case 3:
                            categoriaNivel = "En Proceso";
                            break;
                        case 4:
                            categoriaNivel = "Insuficiente";
                            break;
                        default:
                            categoriaNivel = "";
                            break;
                    }
                    // Actualización de los valores mayor y menor
                    if (nivelAlcanzado > mayorValor) {
                        mayorValor = nivelAlcanzado;
                    }

                    if (nivelAlcanzado < menorValor) {
                        menorValor = nivelAlcanzado;
                    }

                    System.out.println("  Clasificacion: " + categoriaNivel + " | " + observacionNivel);
                }
                // Cálculo del promedio parcial del participante
                promParcial = sumaParcial / tamGrupo;
                System.out.println(">> Promedio parcial del participante " + i + ": " + promParcial);
            }

            if (validos > 0) {
                promGeneral = sumaGeneral / validos;
                if (promGeneral >= 90) {
                    if (rechazados == 0) {
                        clasificacionFinal = "Progreso de Excelencia sin Observaciones";
                    } else {
                        clasificacionFinal = "Progreso de Excelencia con Registros Corregidos";
                    }
                } else {
                    if (promGeneral >= 70) {
                        clasificacionFinal = "Progreso Satisfactorio";
                    } else {
                        if (promGeneral >= 50) {
                            clasificacionFinal = "Progreso en Desarrollo";
                        } else {
                            clasificacionFinal = "Progreso Bajo";
                        }
                    }
                }
            } else {
                promGeneral = 0;
                mayorValor = 0;
                menorValor = 0;
                clasificacionFinal = "Sin datos validos";
            }
            // Informe final del proceso

            
            System.out.println("INFORME GENERAL FINAL");
            System.out.println("Total procesado (intentos/lecturas): " + totalIntentos);
            System.out.println("Cantidad de registros validos:       " + validos);
            System.out.println("Cantidad de registros rechazados:    " + rechazados);
            System.out.println("Promedio general:                    " + promGeneral);
            System.out.println("Mayor valor registrado:              " + mayorValor);
            System.out.println("Menor valor registrado:              " + menorValor);
            System.out.println("Clasificacion final:                 " + clasificacionFinal);
            // Solicitud de repetición del proceso
            System.out.print("¿Desea procesar otro lote de evaluaciones? (S/N): ");
            repetirProceso = scanner.next().toUpperCase();
        // Validación de la respuesta del usuario
        } while (!repetirProceso.equals("N"));

        scanner.close();
    }
}