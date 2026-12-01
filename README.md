# ADA 5 — GestorInventario

## Descripción
Módulo heredado de gestión de inventario con pruebas unitarias JUnit 5 y documentación Javadoc.

## Cambios realizados
-Se corrigió `hayStockSuficiente` para que considere suficiente el stock cuando la cantidad disponible es mayor o igual a la solicitada (antes solo aceptaba estrictamente mayor).
-Se validó el descuento en `calcularPrecioFinal` para que lance IllegalArgumentException cuando el porcentaje de descuento es negativo.
-Se validó el número de lote en `generarCodigoLote` para que lance IllegalArgumentException cuando el número es menor o igual a cero.

## Pruebas
9 pruebas unitarias en `GestorInventarioTest` (3 por método), siguiendo AAA y FIRST.

## Cómo ejecutar las pruebas
Con Maven: `mvn test`