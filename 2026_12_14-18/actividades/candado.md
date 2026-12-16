# `candado` · Guardar un dato con DataStore

Una app que recuerda una contraseña:

- La primera vez, pide crearla.
- Las siguientes veces, la pide y avisa cuando es correcta.
- Con `123`, la borra y vuelve a pedir que se cree una.

La contraseña se escribe sin que se vea y no hay ningún botón: todo se comprueba con cada letra.

## Paso 1 · Crear el proyecto

*New Project* › **Empty Activity**: Name `candado`, Package name `dam.candado`, Minimum SDK **API 26**.

## Paso 2 · Añadir DataStore

1. Abrir **`build.gradle.kts (Module :app)`** y añadir esta línea dentro de `dependencies {`:

```kotlin
    implementation("androidx.datastore:datastore-preferences:1.2.1")
```

2. Pulsar **Sync Now**, arriba a la derecha, y esperar a que termine.

## Lo nuevo: DataStore

Una variable está en la memoria: al cerrar la app, se pierde. **DataStore** guarda valores sueltos en un archivo del móvil, cada uno con su nombre, la **clave**. Es como el `localStorage` del navegador. Sirve para la mejor puntuación de un juego, el nivel, el volumen o el idioma.

El archivo y la clave se declaran una vez, **fuera de la clase**:

```kotlin
val Context.datos by preferencesDataStore("datos")   // el archivo
val PWD = stringPreferencesKey("pwd")                // la clave: su nombre y su tipo, un texto
```

Con ellos se hacen tres cosas:

| Para | Se escribe |
|---|---|
| Leer | `datos.data.first()[PWD] ?: ""` |
| Guardar | `datos.edit { it[PWD] = pwd }` |
| Borrar | `datos.edit { it.remove(PWD) }` |

- **`?: ""`** es el valor por defecto: lo que se obtiene si la clave todavía no existe o se ha borrado.
- **Leer y escribir un archivo tarda**: se hace en una corrutina, sin parar la pantalla. Cada operación va dentro de `lifecycleScope.launch { … }`. Por ejemplo, dentro de la clase:

```kotlin
fun guardar() {
    lifecycleScope.launch { datos.edit { it[PWD] = pwd } }
}
```

Los `import` de todo esto:

```kotlin
import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
```

DataStore no cifra lo que guarda: sirve para aprender con una contraseña de prueba, no para una de verdad.

## Paso 3 · Crear la contraseña

La pantalla tiene un `Text`, con el mensaje, y un `TextField`, donde se escribe.

1. Hacen falta dos variables de estado: `guardada`, lo que había en el archivo al abrir la app, y `pwd`, lo que se escribe ahora.
2. Al abrir, se lee el archivo y se pone en `guardada`.
3. Si `guardada` está vacía, el mensaje es `Crea tu contraseña`, y con cada letra se guarda `pwd`.

**Pista.** Con `value = ""`, la caja está siempre vacía y no se ve lo que se escribe. En cada cambio, `it` trae solo la última letra: hay que ir sumándolas en `pwd`.

**Comprueba que…** al escribir `hola`, cerrar la app y abrirla, el mensaje ya no es `Crea tu contraseña`.

## Paso 4 · Pedir la contraseña

El mensaje depende de `guardada`:

| `guardada` | Mensaje |
|---|---|
| Está vacía | `Crea tu contraseña` |
| Es igual que `pwd` | `¡Correcta!` |
| Es distinta de `pwd` | `Escribe tu contraseña` |

**Comprueba que…** al abrir la app y escribir `hola`, sale `¡Correcta!` con la última letra. Si hay un error al escribir, se cierra la app y se empieza otra vez.

## Paso 5 · Borrar la contraseña

Si lo escrito es `123`, se borra la clave.

**Pistas.** Borrar cambia el archivo, pero no las variables: también hay que vaciarlas. Y hay que mirar si es `123` **antes** de guardar.

**Comprueba que…** al abrir la app y escribir `123`, el mensaje vuelve a ser `Crea tu contraseña`. Al cerrarla y abrirla, sigue igual.

## Para explicar con la app delante

- Qué diferencia hay entre `pwd`, `guardada` y lo que está en el archivo.
- Qué pasa si no se lee el archivo al abrir la app.
- Qué pasa si se cambia el nombre de la clave, `"pwd"`, por otro.
