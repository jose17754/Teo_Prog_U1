README - APE 007
Cálculo de la nota final de la Unidad 1
Estudiante: Jose David Orozco Oviedo
Asignatura: Teoría de la Programación - 1A

1. OBJETIVO
Codificar en Java el algoritmo diseñado en la APE 006, usando estructuras condicionales.

2. CÓMO SE REALIZÓ
  - Se usó Scanner para leer las tres calificaciones.
  - Los porcentajes se declararon como constantes (final): 30 %, 30 % y 40 %.
  - Un if con operadores || rechaza cualquier nota menor que 0 o mayor que 10.
  - Se calcula el promedio ponderado.
  - Una cadena if / else if determina el nivel de desempeño.
  - El operador ternario define el estado: "Aprobo" si la nota es 7 o más, caso contrario "Reprobo".
  - Dos if independientes muestran el mensaje de refuerzo (menos de 7) o de felicitación (9 o más).
  - Los resultados se presentan con dos decimales mediante printf.

3. NIVELES DE DESEMPEÑO
  9,00 o más    Excelente
  8,00 a 8,99   Muy bueno
  7,00 a 7,99   Bueno
  5,00 a 6,99   Regular
  Menos de 5    Deficiente

4. PRUEBA
Entradas 9, 8 y 10: promedio 9,10, desempeño Excelente, estado Aprobó y mensaje de felicitación.

5. CÓMO EJECUTAR
El archivo se llama 007.java, pero la clase es NotaUnidad1. Para compilarlo con javac hay que renombrarlo a NotaUnidad1.java:
  javac NotaUnidad1.java
  java NotaUnidad1

6. APRENDIZAJE
El orden de las condiciones importa: al evaluar de la nota más alta a la más baja, cada rango queda definido sin repetir comparaciones.
