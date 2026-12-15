# Actividades · semana del 14 al 18 de diciembre

Dos temas de la UD3 que hasta ahora se habían visto en teoría, ahora en la práctica: guardar una preferencia con DataStore, y avisar aunque la app esté cerrada, con una notificación y WorkManager. Entran en la 2ª evaluación.

Las clases se siguen con la [web del módulo](https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/). Cada tema tiene sus apuntes y una app pequeña, de una sola pantalla, que se crea desde cero con Kotlin y Compose:

| App | Qué hace | Apuntes | Actividad |
|---|---|---|---|
| [1. `ajustes`](#1-ajustes--la-app-recuerda-un-valor) | Muestra un peso, de 1 a 5, y lo recuerda al cerrar la app y volver a abrirla | [Preferencias: DataStore][ap-3] | [A32 · `ajustes`][a32] |
| [2. `aviso`](#2-aviso--la-app-avisa-aunque-esté-cerrada) | Al pulsar un botón, llega una notificación a los 10 segundos, aunque la app esté cerrada | [Notificaciones y segundo plano][ap-9] | [A36 · `aviso`][a36] |

La web abarca el módulo entero; para esta semana bastan las páginas de la tabla. Esta semana no hay cuestionario ni entrega en Teams.

## Cómo se trabaja en cada sesión

1. Leer el apartado de los apuntes.
2. Seguir la actividad paso a paso, en Android Studio y el emulador.
3. Al final de cada paso, comprobar que sale lo que pone en «Comprueba que…» antes de pasar al siguiente. Si no sale, mirar la tabla «Si algo falla» de la actividad.
4. Terminar cada app con «Hazlo tú»: un cambio pequeño, sin copiar, con la solución en el desplegable.

La web compara a veces con otras dos apps, `almacen` y `ubicacion`. Lo que se usa de ellas ya se hizo en la app del centro de acogida: una base de datos con Room y el permiso de ubicación.

## Las sesiones

| Día | Sesión | Qué se hace |
|---|---|---|
| Miércoles 16 | 8:30 | Apuntes: [lo que se guarda en el móvil][ap-1]. `ajustes`: [paso 1, crear el proyecto][a32-1], y [paso 2, la pantalla][a32-2] |
| | 9:20 | Apuntes: [DataStore][ap-3]. `ajustes`: [paso 3, leer y guardar el peso][a32-3], y [paso 4, unirlo con la pantalla][a32-4] |
| | 10:10 | `ajustes`: [Hazlo tú][a32-h]. `aviso`: [paso 1, crear el proyecto y su permiso][a36-1], y [paso 2, la pantalla][a36-2] |
| Viernes 18 | 13:00 | Apuntes: [permisos][ap-6], y [notificaciones y segundo plano][ap-9]. `aviso`: [paso 3, la notificación][a36-3], y [paso 4, pedir el permiso y avisar al momento][a36-4] |
| | 13:50 | `aviso`: [paso 5, avisar más tarde con WorkManager][a36-5], y [Hazlo tú][a36-h] |

## 1. `ajustes` · La app recuerda un valor

En la pantalla hay un número con dos botones: `− Peso: 3 +`. Al principio el peso está solo en la memoria, y al cerrar la app se pierde. Después se guarda con DataStore, y al volver a abrirla sigue ahí. Es lo que hace cualquier app al recordar el idioma, el volumen o el modo oscuro.

**Al terminar se sabe:**

- qué diferencia hay entre guardar un valor en la memoria (`remember`), en una preferencia (DataStore) y en una base de datos (Room), y cuándo se usa cada uno;
- cómo vuelve a la pantalla el valor guardado: se guarda, DataStore avisa y Compose vuelve a dibujar.

## 2. `aviso` · La app avisa aunque esté cerrada

En la pantalla hay un botón. Primero muestra una notificación al momento, pidiendo antes el permiso. Después el aviso se le encarga a Android, que lo muestra a los 10 segundos, aunque la app se haya cerrado. Es lo que hace una app de recordatorios.

**Al terminar se sabe:**

- qué hace falta para mostrar una notificación: el canal y, desde Android 13, el permiso;
- por qué un trabajo que tiene que hacerse más tarde se le encarga a WorkManager y no se deja en la pantalla.

## Para estudiar

De cada app, por orden:

1. Releer sus apuntes en la web.
2. Pasar la «Lista final de comprobaciones» de la actividad con la app propia.
3. Explicar con palabras propias cada punto de «Al terminar se sabe», con la app delante.
4. Hacer los ejercicios de «Más práctica», al final de la actividad, primero sin mirar la explicación: [de `ajustes`][a32-m] y [de `aviso`][a36-m].

[ap-1]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/apuntes/#1-lo-que-se-guarda-en-el-móvil
[ap-3]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/apuntes/#3-preferencias-datastore
[ap-6]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/apuntes/#6-permisos
[ap-9]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/apuntes/#9-notificaciones-y-segundo-plano
[a32]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/actividades/A32-ajustes/
[a32-1]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/actividades/A32-ajustes/#paso-1--crear-ajustes
[a32-2]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/actividades/A32-ajustes/#paso-2--el-esqueleto-la-pantalla-y-filapeso
[a32-3]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/actividades/A32-ajustes/#paso-3--la-pieza-leer-y-guardar-el-peso
[a32-4]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/actividades/A32-ajustes/#paso-4--el-detalle-la-pantalla-lee-y-guarda-el-peso
[a32-h]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/actividades/A32-ajustes/#hazlo-tú
[a32-m]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/actividades/A32-ajustes/#más-práctica
[a36]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/actividades/A36-aviso/
[a36-1]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/actividades/A36-aviso/#paso-1--crear-aviso-y-su-permiso
[a36-2]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/actividades/A36-aviso/#paso-2--el-esqueleto-el-botón-y-el-texto
[a36-3]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/actividades/A36-aviso/#paso-3--la-pieza-el-permiso-y-la-notificación
[a36-4]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/actividades/A36-aviso/#paso-4--el-detalle-pedir-el-permiso-y-avisar-al-momento
[a36-5]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/actividades/A36-aviso/#paso-5--más-tarde-el-trabajo-de-workmanager
[a36-h]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/actividades/A36-aviso/#hazlo-tú
[a36-m]: https://mrpiay.github.io/FPDAM/PMDM/1a-evaluacion/UD3-persistencia-y-servicios/actividades/A36-aviso/#más-práctica
