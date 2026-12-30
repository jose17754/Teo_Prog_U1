README - APE 009
Estructuras repetitivas (Fase 2: construcción)
Estudiante: Jose David Orozco Oviedo
Asignatura: Teoría de la Programación - 1A

1. OBJETIVO
Codificar en Java el conversor de coordenadas diseñado en la APE 008.

2. CÓMO SE REALIZÓ
  - Se usó do...while, porque los datos deben pedirse al menos una vez. El ciclo termina al escribir "salir", en mayúsculas o minúsculas.
  - startsWith y endsWith verifican los paréntesis.
  - Un ciclo for recorre el texto con charAt, cuenta los ";" y separa los valores de x e y.
  - Una expresión regular acepta números con signo y decimales con punto o coma.
  - Math.hypot calcula la distancia y Math.atan2 el ángulo, que se ajusta al rango de 0 a 360 grados.
  - Cada error muestra un mensaje y vuelve a pedir los datos.

3. PRUEBAS
  Entrada      Distancia    Ángulo
  (2.4;8.9)    9,2179       74,9084°
  (44.5;99)    108,5415     65,7963°
  (30;87)      92,0272      70,9744°
  (55;90)      105,4751     58,5704°

4. ARCHIVOS
  - Coordenadas.java: código fuente.
  - APE(_JOSE_OROZCO.pdf: informe con código, ejecución y prueba de escritorio.

5. CÓMO EJECUTAR
  javac -encoding utf-8 Coordenadas.java
  java Coordenadas
