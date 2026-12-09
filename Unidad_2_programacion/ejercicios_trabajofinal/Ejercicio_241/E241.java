package Ejercicio_241;
import java.util.Scanner;
public class E241 {
    //Se define la funcion principal del programa
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String repetirProceso;
        int cantEstudiantes, i, j, tamGrupo;
        double promedioRegistro, sumaParcial, promParcial;
        double sumaGeneral, promGeneral, mayorValor, menorValor, valorAnterior;
        int totalIntentos, validos, rechazados, repetidosParcial, repetidosGeneral;
        int tieneAnterior, rangoCategoria;
        String categoriaCalificacion, observacionCalificacion, clasificacionFinal;

        tamGrupo = 40;
        valorAnterior = 0;
        // Se inicia el bucle principal del programa do-while
        do {
            sumaGeneral = 0;
            totalIntentos = 0;
            validos = 0;
            rechazados = 0;
            repetidosGeneral = 0;
            mayorValor = -1;
            menorValor = 101;
            // Se solicita al usuario la cantidad de estudiantes a procesar
            System.out.println("SISTEMA DE CALIFICACIONES ACADEMICAS");
            System.out.print("Ingrese la cantidad de estudiantes a procesar: ");
            cantEstudiantes = scanner.nextInt();
            // Se valida que la cantidad de estudiantes sea mayor que 0
            while (cantEstudiantes <= 0) {
                System.out.print("Error: la cantidad de estudiantes debe ser mayor que 0. Intente nuevamente: ");
                cantEstudiantes = scanner.nextInt();
            }

            for (i = 1; i <= cantEstudiantes; i += 1) {
                sumaParcial = 0;
                repetidosParcial = 0;
                tieneAnterior = 0;
                System.out.println();
                System.out.println("--- Estudiante " + i + " (Grupo de " + tamGrupo + " registros) ---");

                for (j = 1; j <= tamGrupo; j += 1) {
                    System.out.print("Estudiante " + i + " - Registro " + j + " (0 a 100 puntos): ");
                    promedioRegistro = scanner.nextDouble();
                    totalIntentos = totalIntentos + 1;

                    while ((promedioRegistro < 0) || (promedioRegistro > 100)) {
                        rechazados = rechazados + 1;
                        System.out.print("Registro invalido. Debe estar entre 0 y 100 puntos. Ingrese nuevamente: ");
                        promedioRegistro = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;
                    }

                    validos = validos + 1;
                    sumaParcial = sumaParcial + promedioRegistro;
                    sumaGeneral = sumaGeneral + promedioRegistro;
                    // Se verifica si el registro actual es igual al registro anterior
                    if (tieneAnterior == 1) {
                        if (promedioRegistro == valorAnterior) {
                            repetidosParcial = repetidosParcial + 1;
                            repetidosGeneral = repetidosGeneral + 1;
                            System.out.println("  -> Valor repetido respecto al registro anterior (" + promedioRegistro + ").");
                        }
                    }

                    valorAnterior = promedioRegistro;
                    tieneAnterior = 1;

                    if (promedioRegistro == 100) {
                        System.out.println("¡Calificacion maxima alcanzada (100)!");
                    }

                    if (promedioRegistro >= 70) {
                        observacionCalificacion = "Aprueba el registro";
                    } else {
                        observacionCalificacion = "No aprueba el registro";
                    }
                    // Se determina la categoria de calificacion en base al promedio del registro
                    if (promedioRegistro >= 90) {
                        rangoCategoria = 1;
                    } else {
                        if (promedioRegistro >= 70) {
                            rangoCategoria = 2;
                        } else {
                            if (promedioRegistro >= 50) {
                                rangoCategoria = 3;
                            } else {
                                rangoCategoria = 4;
                            }
                        }
                    }
                    // Se utiliza un switch para asignar la categoria de calificacion correspondiente
                    switch (rangoCategoria) {
                        case 1:
                            categoriaCalificacion = "Excelente";
                            if (promedioRegistro >= 95) {
                                categoriaCalificacion = "Excelente Sobresaliente";
                            } else {
                                categoriaCalificacion = "Excelente Regular";
                            }
                            break;
                        case 2:
                            categoriaCalificacion = "Aprobado";
                            break;
                        case 3:
                            categoriaCalificacion = "En Recuperacion";
                            break;
                        case 4:
                            categoriaCalificacion = "Reprobado";
                            break;
                        default:
                            categoriaCalificacion = "";
                            break;
                    }

                    if (promedioRegistro > mayorValor) {
                        mayorValor = promedioRegistro;
                    }

                    if (promedioRegistro < menorValor) {
                        menorValor = promedioRegistro;
                    }

                    System.out.println("  Clasificacion: " + categoriaCalificacion + " | " + observacionCalificacion);
                }

                promParcial = sumaParcial / tamGrupo;
                System.out.println(">> Promedio parcial del estudiante " + i + ": " + promParcial + " | Valores repetidos consecutivos: " + repetidosParcial);
            }

            if (validos > 0) {
                promGeneral = sumaGeneral / validos;
                if (promGeneral >= 90) {
                    if (rechazados == 0) {
                        clasificacionFinal = "Rendimiento Academico Excelente sin Observaciones";
                    } else {
                        clasificacionFinal = "Rendimiento Academico Excelente con Registros Corregidos";
                    }
                } else {
                    if (promGeneral >= 70) {
                        clasificacionFinal = "Rendimiento Academico Satisfactorio";
                    } else {
                        if (promGeneral >= 50) {
                            clasificacionFinal = "Rendimiento Academico en Desarrollo";
                        } else {
                            clasificacionFinal = "Rendimiento Academico Bajo";
                        }
                    }
                }
            } else {
                promGeneral = 0;
                mayorValor = 0;
                menorValor = 0;
                clasificacionFinal = "Sin datos validos";
            }

            // Se imprime el informe general final con los resultados del procesamiento
            System.out.println("        INFORME GENERAL FINAL        ");
            System.out.println("Total procesado (intentos/lecturas)  " + totalIntentos);
            System.out.println("Cantidad de registros validos        " + validos);
            System.out.println("Cantidad de registros rechazados     " + rechazados);
            System.out.println("Valores repetidos detectados         " + repetidosGeneral);
            System.out.println("Promedio general                     " + promGeneral);
            System.out.println("Mayor valor registrado               " + mayorValor);
            System.out.println("Menor valor registrado               " + menorValor);
            System.out.println("Clasificacion final                  " + clasificacionFinal);
            // Se solicita al usuario si desea repetir
            System.out.print("¿Desea procesar otro lote de calificaciones? (S/N): ");
            repetirProceso = scanner.next().toUpperCase();
        } while (!repetirProceso.equals("N"));

        
        scanner.close();
    }
}
