# Actividades · semana del 14 al 18 de diciembre

Dos apps pequeñas, de una sola pantalla, con Kotlin y Compose. Se siguen paso a paso en la web.

| App | Qué hace | Apuntes | Actividad |
|---|---|---|---|
| `ajustes` | Muestra un peso, de 1 a 5, y lo recuerda al cerrar la app y volver a abrirla | [Preferencias: DataStore][ap-3] | [A32][a32] |
| `aviso` | Al pulsar un botón, llega una notificación a los 10 segundos, aunque la app esté cerrada | [Notificaciones y segundo plano][ap-9] | [A36][a36] |

| Día | Sesión | Qué se hace |
|---|---|---|
| Miércoles&nbsp;16 | 8:30 | Apuntes: [lo que se guarda en el móvil][ap-1]. `ajustes`: [paso 1, crear el proyecto][a32-1], y [paso 2, la pantalla][a32-2] |
| | 9:20 | Apuntes: [DataStore][ap-3]. `ajustes`: [paso 3, leer y guardar el peso][a32-3], y [paso 4, unirlo con la pantalla][a32-4] |
| | 10:10 | `ajustes`: [Hazlo tú][a32-h]. `aviso`: [paso 1, crear el proyecto y su permiso][a36-1], y [paso 2, la pantalla][a36-2] |
| Viernes&nbsp;18 | 13:00 | Apuntes: [permisos][ap-6], y [notificaciones y segundo plano][ap-9]. `aviso`: [paso 3, la notificación][a36-3], y [paso 4, pedir el permiso y avisar al momento][a36-4] |
| | 13:50 | `aviso`: [paso 5, avisar más tarde con WorkManager][a36-5], y [Hazlo tú][a36-h] |

## Al terminar se sabe

- **`ajustes`:** cuándo se guarda un valor en la memoria (`remember`), en una preferencia (DataStore) o en una base de datos (Room).
- **`aviso`:** qué necesita una notificación (el canal y el permiso) y por qué lo que se hace más tarde se le encarga a WorkManager.

Para practicar más: ejercicios [de `ajustes`][a32-m] y [de `aviso`][a36-m].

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
