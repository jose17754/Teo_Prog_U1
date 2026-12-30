README - APE 006
Estructuras condicionales (Fase 1: análisis y diseño)
Estudiante: Jose David Orozco Oviedo
Asignatura: Teoría de la Programación - 1A

1. OBJETIVO
Analizar y diseñar un programa que calcule la nota final de la Unidad 1, clasifique el desempeño del estudiante e indique si aprobó.

2. CÓMO SE REALIZÓ
Análisis: se identificaron las entradas (evaluación individual, trabajo grupal y evaluación final), el proceso (validar y ponderar) y las salidas (promedio, desempeño y estado).

Diseño: la solución se escribió en pseudocódigo y se representó en un diagrama de flujo.
  - Se valida que las tres notas estén entre 0 y 10.
  - Nota = individual x 0,30 + grupal x 0,30 + final x 0,40
  - Con condicionales anidados se asigna el desempeño: Excelente (desde 9), Muy bueno (desde 8), Bueno (desde 7), Regular (desde 5) o Deficiente.
  - Se aprueba con 7. Bajo 7 se pide refuerzo y desde 9 se felicita.

Algoritmo de la Unidad 1: además, se codificó en Java (Circuito.java) un cálculo de circuito con dos resistencias en serie o paralelo, que obtiene resistencia equivalente, corriente y potencia.

3. PRUEBA
Entradas 9, 8 y 10: promedio 9,10, Excelente, Aprobó.

4. ARCHIVOS
  - APE6_Orozco.pdf: informe técnico.
  - ape6flujo.jpg: diagrama de flujo.
  - Circuito.java: algoritmo de la Unidad 1.
  - retencion _simplificado.c y .exe: versión preliminar en C. El informe contiene la versión corregida.

5. CÓMO EJECUTAR
  javac Circuito.java
  java Circuito

6. MEJORA PENDIENTE
Circuito.java muestra los límites del fabricante (2 A, 20 W, 3 ohmios), pero todavía no compara los resultados con ellos.
