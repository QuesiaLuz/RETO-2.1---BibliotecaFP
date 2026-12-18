# Diseño: Persistencia del catálogo en CSV (v1.3)

## Objetivo
Guardar y cargar el catálogo de libros en un fichero local CSV.

## Requisitos
- Exportar el catálogo respetando separadores.
- Cargar datos al iniciar y manejar ficheros inexistentes sin fallar.

## Archivos afectados
- src/ (gestión de catálogo y persistencia)
- tests/ (casos de prueba de carga, guardado y error de fichero)
