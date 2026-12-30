README - APE 010
Sistema de ventas de una cafetería
Estudiante: Jose David Orozco Oviedo
Asignatura: Teoría de la Programación - 1A

1. OBJETIVO
Registrar las compras de varios clientes, calcular lo que paga cada uno y obtener el total recaudado.

2. CÓMO SE REALIZÓ
Primero se escribió el pseudocódigo, luego el diagrama de flujo y el programa en Java.
  - Se pide la cantidad de clientes.
  - Un ciclo for repite la atención para cada uno.
  - Un do...while muestra el menú hasta que se elija una opción válida (1 a 3).
  - Un switch asigna el precio.
  - subtotal = precio x cantidad
  - La variable acumuladora total suma cada subtotal.
  - Al final se muestra el total recaudado.

3. MENÚ
  1. Café            $1,50
  2. Sándwich        $2,50
  3. Jugo natural    $2,00

4. ARCHIVOS
  - pseudo.txt: pseudocódigo.
  - deer010.drawio: diagrama editable.
  - diagrama_flujo_ventas.jpg: imagen del diagrama.
  - ejercici10.java: código fuente.

5. CÓMO EJECUTAR
  javac ejercici10.java
  java ejercici10

6. MEJORA PENDIENTE
Validar que la cantidad de productos sea mayor que cero. Actualmente una cantidad negativa se acepta y reduce el total.
