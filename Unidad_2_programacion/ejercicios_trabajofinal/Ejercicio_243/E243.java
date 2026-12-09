package Ejercicio_243;
import java.util.Scanner;
public class E243 {

    //Se define la clase principal del programa
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //se definen las variables
        String repetirProceso;
        int cantProductos, i, j, tamGrupo;
        double stockUnidades, sumaParcial, promParcial;
        double sumaGeneral, promGeneral, mayorValor, menorValor, valorAnterior;
        int totalIntentos, validos, rechazados, repetidosParcial, repetidosGeneral;
        int tieneAnterior, rangoCategoria;
        String categoriaStock, observacionStock, clasificacionFinal;

        tamGrupo = 40;
        valorAnterior = 0;
        //se hace uso de u dowhile para repetir el proceso
        do {
            //se da valor a las variables para reiniciar el proceso
            sumaGeneral = 0;
            totalIntentos = 0;
            validos = 0;
            rechazados = 0;
            repetidosGeneral = 0;
            mayorValor = -1;
            menorValor = 1001;
            // se iicia el sistema
            System.out.println("ADMINISTRACION DE INVENTARIO");
            System.out.print("Ingrese la cantidad de productos a procesar: ");
            cantProductos = scanner.nextInt();
            //uso de while para validar que la cantidad de productos sea mayor a 0
            while (cantProductos <= 0) {
                System.out.print("Error: la cantidad de productos debe ser mayor que 0. Intente nuevamente: ");
                cantProductos = scanner.nextInt();
            }

            for (i = 1; i <= cantProductos; i += 1) {
                sumaParcial = 0;
                repetidosParcial = 0;
                tieneAnterior = 0;
                System.out.println();
                System.out.println("Producto " + i + " (Grupo de " + tamGrupo + " registros)");

                for (j = 1; j <= tamGrupo; j += 1) {
                    System.out.print("Producto " + i + " Registro " + j + " (0 a 1000 unidades): ");
                    stockUnidades = scanner.nextDouble();
                    totalIntentos = totalIntentos + 1;
                    //se usa || para validar que el stock de unidades este entre 0 y 1000
                    while ((stockUnidades < 0) || (stockUnidades > 1000)) {
                        rechazados = rechazados + 1;
                        System.out.print("Registro invalido. Debe estar entre 0 y 1000 unidades. Ingrese nuevamente: ");
                        stockUnidades = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;
                    }

                    validos = validos + 1;
                    sumaParcial = sumaParcial + stockUnidades;
                    sumaGeneral = sumaGeneral + stockUnidades;

                    if (tieneAnterior == 1) {
                        if (stockUnidades == valorAnterior) {
                            repetidosParcial = repetidosParcial + 1;
                            repetidosGeneral = repetidosGeneral + 1;
                            System.out.println("  -> Valor repetido respecto al registro anterior (" + stockUnidades + ").");
                        }
                    }

                    valorAnterior = stockUnidades;
                    tieneAnterior = 1;

                    if (stockUnidades == 1000) {
                        System.out.println("  -> ¡Stock maximo alcanzado (1000 unidades)!");
                    }

                    if (stockUnidades >= 200) {
                        observacionStock = "Stock suficiente sobre nivel de seguridad";
                    } else {
                        observacionStock = "Stock bajo o en vigilancia";
                    }

                    if (stockUnidades >= 700) {
                        rangoCategoria = 1;
                    } else {
                        if (stockUnidades >= 300) {
                            rangoCategoria = 2;
                        } else {
                            if (stockUnidades >= 50) {
                                rangoCategoria = 3;
                            } else {
                                rangoCategoria = 4;
                            }
                        }
                    }
                    // se usa un switch para clasificar el stock de unidades en diferentes categorias
                    switch (rangoCategoria) {
                        case 1:
                            categoriaStock = "Exceso o Alto Stock";
                            if (stockUnidades >= 900) {
                                categoriaStock = "Alto Stock Critico de Almacenaje";
                            } else {
                                categoriaStock = "Alto Stock Regular";
                            }
                            break;
                        case 2:
                            categoriaStock = "Stock Optimo";
                            break;
                        case 3:
                            categoriaStock = "Stock Moderado";
                            break;
                        case 4:
                            categoriaStock = "Stock Critico";
                            break;
                        default:
                            categoriaStock = "";
                            break;
                    }

                    if (stockUnidades > mayorValor) {
                        mayorValor = stockUnidades;
                    }

                    if (stockUnidades < menorValor) {
                        menorValor = stockUnidades;
                    }

                    System.out.println("  Clasificacion: " + categoriaStock + " | " + observacionStock);
                }

                promParcial = sumaParcial / tamGrupo;
                System.out.println(">> Promedio parcial del producto " + i + ": " + promParcial + " | Valores repetidos consecutivos: " + repetidosParcial);
            }

            if (validos > 0) {
                promGeneral = sumaGeneral / validos;
                if (promGeneral >= 700) {
                    if (rechazados == 0) {
                        clasificacionFinal = "Inventario Alto sin Observaciones";
                    } else {
                        clasificacionFinal = "Inventario Alto con Registros Corregidos";
                    }
                } else {
                    if (promGeneral >= 300) {
                        clasificacionFinal = "Inventario Optimo Sostenido";
                    } else {
                        if (promGeneral >= 50) {
                            clasificacionFinal = "Inventario Moderado";
                        } else {
                            clasificacionFinal = "Inventario Critico Bajo";
                
                        }
                
                    }

                }

            } else {
                promGeneral = 0;
                mayorValor = 0;
                menorValor = 0;
                clasificacionFinal = "Sin datos validos";
            }

            // se imprime el informe final del proceso
        System.out.println("..........................................");
            System.out.println("           INFORME GENERAL FINAL          ");
            System.out.println("Total procesado (intentos/lecturas)       " + totalIntentos);
            System.out.println("Cantidad de registros validos             " + validos);
            System.out.println("Cantidad de registros rechazados          " + rechazados);
            System.out.println("Valores repetidos detectados              " + repetidosGeneral);
            System.out.println("Promedio general                          " + promGeneral);
            System.out.println("Mayor valor registrado                    " + mayorValor);
            System.out.println("Menor valor registrado                    " + menorValor);
            System.out.println("Clasificacion final                       " + clasificacionFinal);
            System.out.println("..........................................");
            //se pregunta al usuario si desea repetir el proceso
            System.out.print("¿Desea procesar otro lote de inventario? (S/N): ");
            repetirProceso = scanner.next().toUpperCase();
        } while (!repetirProceso.equals("N"));

        scanner.close();
    }
}