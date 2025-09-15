# Sistema de Procesamiento de Pedidos

## Decisiones de Diseño

## 1. Catálogo de Productos - HashMap
- Búsqueda por SKU en tiempo O(1) - crítico para rendimiento evitamos el 0(n)
- SKU es único, perfecto para usar como clave
- Escalabilidad: con miles de productos sigue siendo eficiente

## 2. Cola de Pedidos - LinkedList con Queue
- Garantiza procesamiento FIFO (First-In, First-Out)
- Operaciones de inserción y eliminación en O(1)
- Perfecto para colas de pedidos donde el orden importa
- LinkedList es más eficiente que ArrayList para operaciones en extremos

## 3. Productos en Orden - ArrayList
- Permite productos duplicados (mismo producto varias veces)
- Mantiene el orden de inserción (útil para reportes)
- Acceso eficiente por índice O(1)

## Autores
@Maicol Steven Paez Cruz - Ingeniería de Sistemas
@Juan Esteban Carmona - Ingeniería de Sistemas