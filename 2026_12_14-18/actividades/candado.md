# `candado` · Guardar un dato con DataStore

Se hace en dos partes:

1. **Guardar y leer un texto:** lo que se escribe se guarda, y sale al volver a abrir la app.
2. **El candado:** ese texto pasa a ser una contraseña, que se escribe sin que se vea y hay que acertar.

## Parte 1 · Guardar y leer un texto

### Paso 1 · Crear el proyecto

*New Project* › **Empty Activity**: Name `candado`, Package name `dam.candado`, Minimum SDK **API 26**.

### Paso 2 · Añadir DataStore

1. Abrir **`build.gradle.kts (Module :app)`** y añadir esta línea dentro de `dependencies {`:

```kotlin
    implementation("androidx.datastore:datastore-preferences:1.2.1")
```

2. Pulsar **Sync Now**, arriba a la derecha, y esperar a que termine.

### Paso 3 · El código

En `MainActivity.kt`, se sustituye todo por esto:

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
    var pwd by mutableStateOf("")   // el texto que se escribe

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        leer()
        setContent {
            Column(Modifier.safeDrawingPadding()) {
                Text("Guardado: $pwd")
                TextField(
                    value = pwd,
                    onValueChange = {
                        pwd = it
                        guardar()
                    }
                )
            }
        }
    }

    fun leer() {
        lifecycleScope.launch { pwd = datos.data.first()[PWD] ?: "" }
    }

    fun guardar() {
        lifecycleScope.launch { datos.edit { it[PWD] = pwd } }
    }
}
```

**Comprueba que…**

- al escribir `hola`, arriba sale `Guardado: hola`;
- al cerrar la app desde las recientes y abrirla, `hola` sigue ahí, arriba y en la caja.

### Lo nuevo: DataStore

Una variable está en la memoria: al cerrar la app, se pierde. **DataStore** guarda valores sueltos en un archivo del móvil, cada uno con su nombre, la **clave**. Es como el `localStorage` del navegador. Sirve para la mejor puntuación de un juego, el nivel, el volumen o el idioma.

| Código | Qué hace |
|---|---|
| `preferencesDataStore("datos")` | El archivo |
| `stringPreferencesKey("pwd")` | La clave: su nombre y su tipo, un texto |
| `datos.data.first()[PWD]` | Lee el valor de la clave |
| `?: ""` | El valor por defecto: lo que se obtiene si la clave todavía no existe o se ha borrado |
| `datos.edit { … }` | Cambia el archivo: guarda la clave o la borra |
| `lifecycleScope.launch { … }` | Lo hace aparte, en una corrutina, sin parar la pantalla |

`leer()` se llama una vez, al abrir la app. `guardar()` se llama con cada letra.

`first` y `edit` son funciones **`suspend`**: pueden tardar, porque usan un archivo, y solo se pueden llamar dentro de una corrutina. Es lo mismo que se hizo en el centro de acogida para guardar en Room y para descargar los animales. Lo que necesita el dato va **dentro** de las llaves de `launch`: lo que se escribe después no espera a que llegue.

## Parte 2 · El candado

En la parte 1, cada letra cambia lo guardado. En una contraseña eso no sirve: cualquiera la cambiaría con solo escribir. Ahora, para cambiarla, antes hay que **acertarla** o **borrarla**.

### Paso 4 · El código

1. Vaciar la caja de la parte 1: así no queda ningún texto guardado.
2. En `MainActivity.kt`, se sustituye todo por esto:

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
    var guardada by mutableStateOf("")   // la que hay que acertar
    var pwd by mutableStateOf("")        // la que se escribe ahora

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        leer()
        setContent {
            Column(Modifier.safeDrawingPadding()) {
                Text(
                    when (guardada) {
                        "" -> "Crea tu contraseña"
                        pwd -> "¡Correcta! Ya puedes cambiarla"
                        else -> "Escribe tu contraseña"
                    }
                )
                TextField(
                    value = "",
                    onValueChange = {
                        if (it != "" && pwd == guardada) {   // ya se había acertado: empieza una nueva
                            guardada = ""
                            pwd = ""
                        }
                        pwd += it
                        if (pwd == "123") borrar()
                        else if (guardada == "") guardar()
                    }
                )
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

### Cómo funciona

Ahora hay dos variables:

| Variable | Qué tiene |
|---|---|
| `guardada` | La contraseña que hay que acertar. Está vacía si no hay ninguna o si se está creando una nueva |
| `pwd` | Lo que se lleva escrito |

El `TextField` está siempre vacío, con `value = ""`: se escribe sin ver lo que se pone. Por eso `it` trae solo la última letra, y se suma con `pwd += it`.

Solo se guarda cuando `guardada` está vacía: `else if (guardada == "") guardar()`. Eso es lo que protege la contraseña:

| Situación | Mensaje | Qué pasa al escribir |
|---|---|---|
| No hay contraseña | `Crea tu contraseña` | Cada letra se guarda. La contraseña es todo lo escrito hasta cerrar la app |
| Hay una y no se ha acertado | `Escribe tu contraseña` | Solo se compara. **Lo guardado no cambia** |
| Se acaba de acertar | `¡Correcta! Ya puedes cambiarla` | La siguiente letra vacía `guardada` y `pwd`, y empieza una contraseña nueva. Si no se escribe nada, sigue la misma |
| Se escribe `123` desde el principio | `Crea tu contraseña` | `borrar()` quita la clave del archivo y vacía las dos variables |

La caja también avisa al quedarse vacía, y entonces `it` es `""`. Por eso se comprueba `it != ""`: la contraseña nueva empieza solo si ha llegado una letra.

DataStore no cifra lo que guarda: sirve para aprender con una contraseña de prueba, no para una de verdad.

### Paso 5 · Comprobarlo

Entre una prueba y otra se cierra la app desde las recientes y se abre otra vez.

1. **Crearla.** Sale `Crea tu contraseña`. Escribir `hola`.
2. **Fallar.** Sale `Escribe tu contraseña`. Escribir `adios`: el mensaje no cambia.
3. **Acertar.** Escribir `hola`: con la última letra sale `¡Correcta! Ya puedes cambiarla`. Fallar antes no la ha cambiado.
4. **Cambiarla.** Sin cerrar la app, escribir `sol`: con la primera letra sale `Crea tu contraseña`. Al cerrar y abrir, la correcta es `sol`.
5. **Borrarla.** Cerrar, abrir y escribir `123`: sale `Crea tu contraseña`.

Si hay un error al escribir, se cierra la app y se empieza otra vez.

## Para explicar con la app delante

- Qué diferencia hay entre `pwd`, `guardada` y lo que está en el archivo.
- Qué línea impide que se cambie la contraseña sin acertarla.
- Qué pasa si no se lee el archivo al abrir la app.
- Por qué `borrar()` también vacía las dos variables.
