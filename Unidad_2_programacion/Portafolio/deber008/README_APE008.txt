README - APE 008
Estructuras repetitivas (Fase 1: análisis y diseño)
Estudiante: Jose David Orozco Oviedo
Asignatura: Teoría de la Programación - 1A

1. OBJETIVO
Diseñar un sistema que reciba coordenadas rectangulares (x, y), las transforme en distancia y ángulo, y repita el proceso hasta que el usuario escriba "salir".

2. CÓMO SE REALIZÓ
Análisis: se elaboró una tabla de entrada, proceso y salida. La entrada es un texto con las coordenadas o la palabra "salir".

Diseño: se escribió el pseudocódigo y se dibujó el diagrama de flujo con estos pasos:
  - Un ciclo Repetir - Hasta Que pide los datos al menos una vez.
  - Se comprueba que el texto empiece con "(" y termine con ")".
  - Un ciclo Para recorre los caracteres y separa x e y.
  - Se valida que exista un solo separador y que ambos valores sean números.
  - distancia = raíz(x² + y²)
  - ángulo = atan2(y, x) en grados. Si es negativo, se suman 360.
  - Caso especial: en (0;0) el ángulo no está definido.

3. DECISIÓN DE DISEÑO
Las coordenadas se separan con punto y coma: (x;y). Así la coma puede usarse como separador decimal.

4. ARCHIVOS
  - APE8_JOSE_OROZCO.pdf: informe técnico.
  - flujo_cordenadas.jpg: diagrama de flujo.

5. SIGUIENTE PASO
La codificación en Java se realizó en la APE 009.
