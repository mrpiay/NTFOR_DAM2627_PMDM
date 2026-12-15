# `nota` · Guardar un dato con DataStore

Una caja de texto. Lo que se escribe sigue ahí al cerrar la app y volver a abrirla.

**DataStore** guarda valores sueltos en el móvil, cada uno con su nombre, la **clave**. Es como el `localStorage` del navegador. Sirve para la mejor puntuación de un juego, el nivel, el volumen o el idioma.

## Paso 1 · Crear el proyecto

*New Project* › **Empty Activity**: Name `nota`, Package name `dam.nota`, Minimum SDK **API 26**.

## Paso 2 · Añadir DataStore

1. Abrir **`build.gradle.kts (Module :app)`** y añadir esta línea dentro de `dependencies {`:

```kotlin
    implementation("androidx.datastore:datastore-preferences:1.2.1")
```

2. Pulsar **Sync Now**, arriba a la derecha, y esperar a que termine.

## Paso 3 · El código

En `MainActivity.kt`, se sustituye todo por esto:

```kotlin
package dam.nota

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.safeDrawingPadding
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
val NOTA = stringPreferencesKey("nota")              // la clave

class MainActivity : ComponentActivity() {
    var nota by mutableStateOf("")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        leer()
        setContent {
            TextField(
                value = nota,
                onValueChange = { nota = it; guardar() },
                modifier = Modifier.safeDrawingPadding()
            )
        }
    }

    fun leer() {
        lifecycleScope.launch { nota = datos.data.first()[NOTA] ?: "" }
    }

    fun guardar() {
        lifecycleScope.launch { datos.edit { it[NOTA] = nota } }
    }
}
```

| Línea | Qué hace |
|---|---|
| `preferencesDataStore("datos")` | El archivo del móvil donde se guarda |
| `stringPreferencesKey("nota")` | La clave: el nombre del dato y su tipo, un texto |
| `var nota by mutableStateOf("")` | Lo que se ve en la caja. Está en la memoria: al cerrar la app, se pierde |
| `datos.data.first()[NOTA] ?: ""` | **Leer** del archivo. Si todavía no hay nada guardado, un texto vacío |
| `datos.edit { it[NOTA] = nota }` | **Guardar** en el archivo |
| `lifecycleScope.launch { … }` | Leer y guardar en un archivo tarda: se hace en una corrutina, sin parar la pantalla |

## Paso 4 · Comprobarlo

1. Pulsar ▶ y escribir algo en la caja.
2. Pulsar **Stop** (■) y abrir la app desde su icono: el texto sigue ahí.

## Paso 5 · Tres pruebas

Antes de cada una, pensar qué va a pasar. Después, deshacer el cambio.

1. Quitar `guardar()` de `onValueChange`, ejecutar, escribir otra cosa, cerrar y abrir.
2. Quitar `leer()` de `onCreate` y ejecutar.
3. Cambiar la clave `"nota"` por `"otra"` y ejecutar.

<details>
<summary>Qué pasa y por qué</summary>

1. Sale el texto de antes: lo nuevo solo estaba en la memoria.
2. La caja sale vacía: el texto sigue en el archivo, pero nadie lo lee.
3. La caja sale vacía: con la clave `otra` no hay nada guardado. Al volver a poner `"nota"`, el texto aparece.

</details>

## Hazlo tú

Cambiar la app para que cuente cuántas veces se ha abierto: `Veces abierta: 3`.

**Pistas.** El dato es un número: la clave se crea con `intPreferencesKey`. La caja de texto ya no hace falta: basta un `Text`. Al leer, se suma 1 y se guarda.

<details>
<summary>Solución</summary>

```kotlin
package dam.nota

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

val Context.datos by preferencesDataStore("datos")
val VECES = intPreferencesKey("veces")

class MainActivity : ComponentActivity() {
    var veces by mutableStateOf(0)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        leer()
        setContent { Text("Veces abierta: $veces", Modifier.safeDrawingPadding()) }
    }

    fun leer() {
        lifecycleScope.launch {
            veces = (datos.data.first()[VECES] ?: 0) + 1
            guardar()
        }
    }

    fun guardar() {
        lifecycleScope.launch { datos.edit { it[VECES] = veces } }
    }
}
```

Al girar el móvil también suma 1, porque Android vuelve a crear la pantalla.

</details>
