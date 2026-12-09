package Ejercicio_244;
import java.util.Scanner;
public class E244 {
//Se define la clase pricipal
    public static void main(String[] args) {
        //se defiene el metodo principal
        Scanner scanner = new Scanner(System.in);
        //se define las variables
        String repetirProceso;
        int cantClientes, i, j, tamGrupo;
        double saldo, sumaParcial, promParcial;
        double sumaGeneral, promGeneral, mayorValor, menorValor, valorAnterior;
        int totalIntentos, validos, rechazados, repetidosParcial, repetidosGeneral;
        int tieneAnterior, rangoCategoria;
        String categoriaSaldo, observacionSaldo, clasificacionFinal;

        tamGrupo = 40;
        valorAnterior = 0;
        //bucle dowhile para repetir el proceso de ingreso de datos y calculos
        do {
            //se inicializan las variables para cada accion del bucle
            sumaGeneral = 0;
            totalIntentos = 0;
            validos = 0;
            rechazados = 0;
            repetidosGeneral = 0;
            mayorValor = -1;
            menorValor = 10001;
            //se iica el sistema
            System.out.println("SISTEMA BANCARIO");
            System.out.print("Ingrese la cantidad de clientes a procesar: ");
            cantClientes = scanner.nextInt();


            while (cantClientes <= 0) {
                System.out.print("Error: la cantidad de clientes debe ser mayor que 0. Intente nuevamente: ");
                cantClientes = scanner.nextInt();
            }

            for (i = 1; i <= cantClientes; i += 1) {
                sumaParcial = 0;
                repetidosParcial = 0;
                tieneAnterior = 0;
                System.out.println();
                System.out.println("Cliente " + i + " (Grupo de " + tamGrupo + " registros)");

                for (j = 1; j <= tamGrupo; j += 1) {
                    System.out.print("Cliente " + i + " - Registro " + j + " (0 a 10000 dolares): ");
                    saldo = scanner.nextDouble();
                    totalIntentos = totalIntentos + 1;

                    while ((saldo < 0) || (saldo > 10000)) {
                        rechazados = rechazados + 1;
                        System.out.print("Registro invalido. Debe estar entre 0 y 10000 dolares. Ingrese nuevamente: ");
                        saldo = scanner.nextDouble();
                        totalIntentos = totalIntentos + 1;
                    }

                    validos = validos + 1;
                    sumaParcial = sumaParcial + saldo;
                    sumaGeneral = sumaGeneral + saldo;
                    //se verifica si el valor ingresado es igual al anterior para contar los repetidos
                    if (tieneAnterior == 1) {
                        if (saldo == valorAnterior) {
                            repetidosParcial = repetidosParcial + 1;
                            repetidosGeneral = repetidosGeneral + 1;
                            System.out.println("  -> Valor repetido respecto al registro anterior (" + saldo + ").");
                        }
                    }

                    valorAnterior = saldo;
                    tieneAnterior = 1;
                    //se verifica si el saldo es igual al maximo permitido
                    if (saldo == 10000) {
                        System.out.println("  -> ¡Saldo maximo alcanzado (10000 dolares)!");
                    }

                    if (saldo >= 1000) {
                        observacionSaldo = "Saldo solvente sobre umbral base";
                    } else {
                        observacionSaldo = "Saldo bajo o en observacion";
                    }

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
                    //uso de swicht para determinar la categoria del saldo
                    switch (rangoCategoria) {
                        case 1:
                            categoriaSaldo = "Banca Preferencial";
                            if (saldo >= 8000) {
                                categoriaSaldo = "Banca Preferencial VIP";
                            } else {
                                categoriaSaldo = "Banca Preferencial Estandar";
                            }
                            break;
                        case 2:
                            categoriaSaldo = "Saldo Alto";
                            break;
                        case 3:
                            categoriaSaldo = "Saldo Moderado";
                            break;
                        case 4:
                            categoriaSaldo = "Saldo Minimo";
                            break;
                        default:
                            categoriaSaldo = "";
                            break;
                    }

                    if (saldo > mayorValor) {
                        mayorValor = saldo;
                    }

                    if (saldo < menorValor) {
                        menorValor = saldo;
                    }

                    System.out.println("  Clasificacion: " + categoriaSaldo + " | " + observacionSaldo);
                }

                promParcial = sumaParcial / tamGrupo;
                System.out.println(">> Promedio parcial del cliente " + i + ": " + promParcial + " | Valores repetidos consecutivos: " + repetidosParcial);
            }

            if (validos > 0) {
                promGeneral = sumaGeneral / validos;
                if (promGeneral >= 5000) {
                    if (rechazados == 0) {
                        clasificacionFinal = "Cartera Bancaria Preferencial sin Observaciones";
                    } else {
                        clasificacionFinal = "Cartera Bancaria Preferencial con Registros Corregidos";
                    }
                } else {
                    if (promGeneral >= 1000) {
                        clasificacionFinal = "Cartera Bancaria Solvente";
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


            // se imprime el informe final con los resultados del procesamiento de los clientes
            System.out.println("..........................................");
            System.out.println("           INFORME GENERAL FINAL          ");
            System.out.println("Total procesado (intentos/lecturas): " + totalIntentos);
            System.out.println("Cantidad de registros validos:        " + validos);
            System.out.println("Cantidad de registros rechazados:      " + rechazados);
            System.out.println("Valores repetidos detectados:         " + repetidosGeneral);
            System.out.println("Promedio general:                     " + promGeneral);
            System.out.println("Mayor valor registrado:               " + mayorValor);
            System.out.println("Menor valor registrado:               " + menorValor);
            System.out.println("Clasificacion final:                  " + clasificacionFinal);
            System.out.println("..........................................");
            System.out.print("¿Desea procesar otro lote de transacciones? (S/N): ");
            repetirProceso = scanner.next().toUpperCase();
        } while (!repetirProceso.equals("N"));

        scanner.close();
    }
}