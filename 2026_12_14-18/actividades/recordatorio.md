# Ejercicio final · Un aviso que recuerda los segundos

Junta las dos apps. En una caja de texto se escriben los **segundos**. Al salir de la app, el aviso llega cuando pasa ese tiempo. Al volver a abrirla, la caja conserva los segundos.

| De | Se usa |
|---|---|
| `candado` | Leer y guardar con DataStore |
| `aviso` | El permiso, `onStop()` y `encargarAviso()` |

## Qué hay que hacer

Se parte del proyecto `aviso`.

1. Añadir la biblioteca de DataStore en `build.gradle.kts (Module :app)`, como en `candado`, y pulsar **Sync Now**.
2. Declarar el archivo y la clave, que se llama ahora `segundos`.
3. Cambiar el `Text` por una caja de texto que muestre los segundos. Se leen al abrir la app y se guardan con cada cambio. Si no hay nada guardado, sale `10`.
4. En `onStop`, encargar el aviso con los segundos de la caja.

**Pista.** La caja tiene un texto, y `encargarAviso` necesita un número: `segundos.toLongOrNull() ?: 10` lo convierte y, si no es un número, usa 10.

## Comprobarlo

1. Escribir `20`, pulsar **Inicio** y cerrar la app desde las recientes.
2. A los 20 segundos, o un poco más, llega el aviso.
3. Abrir la app: en la caja sigue `20`.

## Para explicar con la app delante

- Qué se guarda en DataStore y por qué no basta con la variable `segundos`.
- Quién cuenta los segundos cuando la app está cerrada.
- Qué pasa si se quita `guardar()`, y qué pasa si se quita `onStop()`.
