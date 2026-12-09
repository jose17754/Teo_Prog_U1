package Ejercicio_242;
import java.util.Scanner;

public class E242 {
    //Definicion de fucion main
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Definicion de variables
        String repetirProceso;
        int cantVendedores, i, j, tamGrupo;
        double totalVendido, sumaParcial, promParcial;
        double sumaGeneral, promGeneral, mayorValor, menorValor, valorAnterior;
        int totalIntentos, validos, rechazados, repetidosParcial, repetidosGeneral;
        int tieneAnterior, rangoCategoria;
        String categoriaVenta, observacionVenta, clasificacionFinal;

        tamGrupo = 40;
        valorAnterior = 0;
        //Inicio del bucle principal para repetir el proceso dowhile
        do {
            sumaGeneral = 0;
            totalIntentos = 0;
            validos = 0;
            rechazados = 0;
            repetidosGeneral = 0;
            mayorValor = -1;
            menorValor = 5001;
            //Mensaje de bienvenida y solicitud de cantidad de vendedores
            System.out.println("CONTROL DE VENTAS COMERCIALES");
            System.out.print("Ingrese la cantidad de vendedores a procesar");
            cantVendedores = scanner.nextInt();

            while (cantVendedores <= 0) {
                System.out.print("Error: la cantidad de vendedores debe ser mayor que 0. Intente nuevamente: ");
                cantVendedores = scanner.nextInt();
            }
            //Inicio del bucle para procesar cada vendedor
            for (i = 1; i <= cantVendedores; i += 1) {
                sumaParcial = 0;
                repetidosParcial = 0;
                tieneAnterior = 0;
                System.out.println();
                System.out.println("Vendedor " + i + " (Grupo de " + tamGrupo + " registros)");

                for (j = 1; j <= tamGrupo; j += 1) {
                    System.out.print("Vendedor " + i + " - Registro " + j + " (100 a 5000 dolares): ");
                    totalVendido = scanner.nextDouble();
                    totalIntentos = totalIntentos + 1;
                    //Validacion de rango de valores ingresados
                    while ((totalVendido < 100) || (totalVendido > 5000)) {
                        rechazados = rechazados + 1;
                        System.out.print("Registro invalido. Debe estar entre 100 y 5000 dolares. Ingrese nuevamente: ");
                        totalVendido = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;
                    }

                    validos = validos + 1;
                    sumaParcial = sumaParcial + totalVendido;
                    sumaGeneral = sumaGeneral + totalVendido;

                    if (tieneAnterior == 1) {
                        if (totalVendido == valorAnterior) {
                            repetidosParcial = repetidosParcial + 1;
                            repetidosGeneral = repetidosGeneral + 1;
                            System.out.println("  -> Valor repetido respecto al registro anterior (" + totalVendido + ").");
                        }
                    }

                    valorAnterior = totalVendido;
                    tieneAnterior = 1;

                    if (totalVendido == 5000) {
                        System.out.println("  -> ¡Venta maxima alcanzada (5000)!");
                    }

                    if (totalVendido >= 1000) {
                        observacionVenta = "Supera la meta de venta base";
                    } else {
                        observacionVenta = "Por debajo de la meta de venta base";
                    }

                    if (totalVendido >= 3500) {
                        rangoCategoria = 1;
                    } else {
                        if (totalVendido >= 2000) {
                            rangoCategoria = 2;
                        } else {
                            if (totalVendido >= 800) {
                                rangoCategoria = 3;
                            } else {
                                rangoCategoria = 4;
                            }
                        }
                    }
                    //Uso de switch para determinar la categoria de venta
                    switch (rangoCategoria) {
                        case 1:
                            categoriaVenta = "Sobresaliente";
                            if (totalVendido >= 4500) {
                                categoriaVenta = "Sobresaliente Elite";
                            } else {
                                categoriaVenta = "Sobresaliente Regular";
                            }
                            break;
                        case 2:
                            categoriaVenta = "Alta";
                            break;
                        case 3:
                            categoriaVenta = "Moderada";
                            break;
                        case 4:
                            categoriaVenta = "Basica";
                            break;
                        default:
                            categoriaVenta = "";
                            break;
                    }

                    if (totalVendido > mayorValor) {
                        mayorValor = totalVendido;
                    }

                    if (totalVendido < menorValor) {
                        menorValor = totalVendido;
                    }

                    System.out.println("  Clasificacion: " + categoriaVenta + " | " + observacionVenta);
                }

                promParcial = sumaParcial / tamGrupo;
                System.out.println(">> Promedio parcial del vendedor " + i + ": " + promParcial + " | Valores repetidos consecutivos: " + repetidosParcial);
            }
            //Calculo del promedio general y clasificacion final
            if (validos > 0) {
                promGeneral = sumaGeneral / validos;
                if (promGeneral >= 3500) {
                    if (rechazados == 0) {
                        clasificacionFinal = "Rendimiento Comercial Excelente sin Observaciones";
                    } else {
                        clasificacionFinal = "Rendimiento Comercial Excelente con Registros Corregidos";
                    }
                } else {
                    if (promGeneral >= 2000) {
                        clasificacionFinal = "Rendimiento Comercial Alto";
                    } else {
                        if (promGeneral >= 800) {
                            clasificacionFinal = "Rendimiento Comercial Moderado";
                        } else {
                            clasificacionFinal = "Rendimiento Comercial Bajo";
                        }
                    }
                }
            } else {
                promGeneral = 0;
                mayorValor = 0;
                menorValor = 0;
                clasificacionFinal = "Sin datos validos";
            }

            //Impresion del informe final
            System.out.println("INFORME GENERAL FINAL");
            System.out.println("Total procesado (intentos/lecturas)"+totalIntentos);
            System.out.println("Cantidad de registros validos"+validos);
            System.out.println("Cantidad de registros rechazados"+rechazados);
            System.out.println("Valores repetidos detectados"+repetidosGeneral);
            System.out.println("Promedio general"+promGeneral);
            System.out.println("Mayor valor registrado"+mayorValor);
            System.out.println("Menor valor registrado"+menorValor);
            System.out.println("Clasificacion final"+clasificacionFinal);
            //Solicitud de repeticion del proceso
            System.out.print("¿Desea procesar otro lote de ventas? (S/N): ");
            repetirProceso = scanner.next().toUpperCase();
        } while (!repetirProceso.equals("N"));

        scanner.close();
    }
}