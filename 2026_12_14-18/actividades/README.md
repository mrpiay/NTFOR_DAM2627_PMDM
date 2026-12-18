# Actividades · semana del 14 al 18 de diciembre

Dos apps mínimas, una para cada idea, y una demo en DartPad y en el móvil.

| App | Qué hace | Qué se aprende |
|---|---|---|
| [`candado`](candado.md) | Guarda una contraseña y la pide al abrir la app | DataStore |
| [`aviso`](aviso.md) | Avisa con la app cerrada | WorkManager |
| [`misterio`](entrevista.md) | No se sabe hasta que se ejecuta | Una app que trae otra de GitHub y la ejecuta, en DartPad y en el móvil |

| Día | Sesión | Qué se hace |
|---|---|---|
| Miércoles&nbsp;16 | 8:30 | [`candado`](candado.md): parte 1, guardar y leer un texto con DataStore |
| | 9:20 | [`candado`](candado.md): parte 2, la contraseña: crearla, acertarla, cambiarla y borrarla |
| | 10:10 | [`aviso`](aviso.md), parte 1: la notificación |
| Viernes&nbsp;18 | 13:00 | [La entrevista](entrevista.md): pasos 1 y 2, las dos apps maestras |
| | 13:50 | [La entrevista](entrevista.md): paso 3, el código de la app misterio |

## Las APK de la entrevista

El [paso 5 de la entrevista](entrevista.md#paso-5--las-apk-en-un-móvil-real) crea cuatro APK y las instala en un móvil real.

| APK | Qué hace al abrirla |
|---|---|
| `misterio` | Muestra el juego, compilado dentro de la APK |
| `descarga` | Abre en un WebView la app misterio servida desde GitHub Pages |
| `evalua` | Descarga `misterio.html` como texto y el WebView lo ejecuta |
| `interpreta` | Descarga `misterio.dart` como texto, `flutter_eval` lo compila y lo dibuja |
