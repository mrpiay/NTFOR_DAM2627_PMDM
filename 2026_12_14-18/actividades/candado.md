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

## Paso 3 · El código

En `MainActivity.kt`, se sustituye todo por esto. Faltan dos cosas, que se hacen en los pasos 4 y 5: el `Text` y el `TextField`.

```kotlin
package dam.candado

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

val Context.datos by preferencesDataStore("datos")   // el archivo
val PWD = stringPreferencesKey("pwd")                // la clave

class MainActivity : ComponentActivity() {
    var guardada by mutableStateOf("")   // la que había en el archivo al abrir
    var pwd by mutableStateOf("")        // la que se escribe ahora

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        leer()
        setContent {
            Column(Modifier.safeDrawingPadding()) {
                // 1. El mensaje: Text

                // 2. La caja: TextField
            }
        }
    }

    fun leer() {
        lifecycleScope.launch { guardada = datos.data.first()[PWD] ?: "" }
    }

    fun guardar() {
        lifecycleScope.launch { datos.edit { it[PWD] = pwd } }
    }

    fun borrar() {
        lifecycleScope.launch { datos.edit { it.remove(PWD) } }
        guardada = ""
        pwd = ""
    }
}
```

**Comprueba que…** se ejecuta y sale una pantalla vacía.

## Lo nuevo: DataStore

Una variable está en la memoria: al cerrar la app, se pierde. **DataStore** guarda valores sueltos en un archivo del móvil, cada uno con su nombre, la **clave**. Es como el `localStorage` del navegador. Sirve para la mejor puntuación de un juego, el nivel, el volumen o el idioma.

| Código | Qué hace |
|---|---|
| `preferencesDataStore("datos")` | El archivo |
| `stringPreferencesKey("pwd")` | La clave: su nombre y su tipo, un texto |
| `datos.data.first()[PWD]` | Lee el valor de la clave |
| `?: ""` | El valor por defecto: lo que se obtiene si la clave todavía no existe o se ha borrado |
| `datos.edit { … }` | Cambia el archivo: guarda la clave o la borra |
| `lifecycleScope.launch { … }` | Lo hace aparte, en una corrutina, sin parar la pantalla |

`first` y `edit` son funciones **`suspend`**: pueden tardar, porque usan un archivo, y solo se pueden llamar dentro de una corrutina. Es lo mismo que se hizo en el centro de acogida para guardar en Room y para descargar los animales. Lo que necesita el dato va **dentro** de las llaves de `launch`: lo que se escribe después no espera a que llegue.

DataStore no cifra lo que guarda: sirve para aprender con una contraseña de prueba, no para una de verdad.

## Paso 4 · El mensaje: `Text`

Lo que dice depende de `guardada`:

| `guardada` | Mensaje |
|---|---|
| Está vacía | `Crea tu contraseña` |
| Es igual que `pwd` | `¡Correcta!` |
| Es distinta de `pwd` | `Escribe tu contraseña` |

**Comprueba que…** al abrir la app sale `Crea tu contraseña`.

## Paso 5 · La caja: `TextField`

Está siempre vacía, con `value = ""`: se escribe sin ver lo que se pone. Todo lo demás va en `onValueChange`, que se ejecuta con cada letra:

1. Sumar a `pwd` la letra nueva.
2. Si `pwd` es `123`, llamar a `borrar()`.
3. Si no, y todavía no hay ninguna guardada, llamar a `guardar()`.

**Pista.** `it` es lo que hay en la caja. Como siempre está vacía, trae solo la última letra.

**Comprueba que…**

- al escribir `hola`, cerrar la app y abrirla, sale `Escribe tu contraseña`;
- al escribir `hola` otra vez, sale `¡Correcta!` con la última letra;
- al cerrarla, abrirla y escribir `123`, vuelve a salir `Crea tu contraseña`.

Si hay un error al escribir, se cierra la app y se empieza otra vez.

## Paso 6 · Empezar otra vez después de acertar

En `onValueChange`, antes de sumar la letra: si ya se había acertado, vaciar `pwd`.

**Pista.** La caja también avisa al quedarse vacía, y entonces `it` es `""`. Solo hay que vaciar `pwd` si ha llegado una letra.

**Comprueba que…** `¡Correcta!` se queda en la pantalla hasta que se pulsa otra letra.

## Para explicar con la app delante

- Qué diferencia hay entre `pwd`, `guardada` y lo que está en el archivo.
- Qué pasa si no se lee el archivo al abrir la app.
- Por qué `borrar()` también vacía las dos variables.
- Qué pasa si se cambia el nombre de la clave, `"pwd"`, por otro.
