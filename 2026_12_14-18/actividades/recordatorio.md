# Ejercicio final · Un aviso que recuerda los segundos

Junta las dos apps. En una caja de texto se escriben los **segundos**. Al salir de la app, el aviso llega cuando pasa ese tiempo. Al volver a abrirla, la caja conserva los segundos.

| De | Se usa |
|---|---|
| `nota` | La caja de texto, `leer()` y `guardar()` |
| `aviso` | El permiso, `onStop()` y `encargarAviso()` |

## Qué hay que hacer

Se parte del proyecto `aviso`.

1. Añadir la biblioteca de DataStore en `build.gradle.kts (Module :app)`, como en `nota`, y pulsar **Sync Now**.
2. Traer de `nota` el archivo y la clave. La clave se llama ahora `segundos`.
3. Cambiar el `Text` por la caja de texto, con `leer()` y `guardar()`. Si no hay nada guardado, sale `10`.
4. En `onStop`, encargar el aviso con los segundos de la caja.

**Pista.** La caja tiene un texto, y `encargarAviso` necesita un número: `segundos.toLongOrNull() ?: 10` lo convierte y, si no es un número, usa 10.

## Comprobarlo

1. Escribir `20`, pulsar **Inicio** y cerrar la app desde las recientes.
2. A los 20 segundos, o un poco más, llega el aviso.
3. Abrir la app: en la caja sigue `20`.

<details>
<summary>Solución</summary>

Lo que va debajo de la clase (`encargarAviso`, `Aviso` y `mostrarAviso`) no cambia. Lo demás queda así:

```kotlin
package dam.aviso

import android.Manifest
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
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
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

val Context.datos by preferencesDataStore("datos")   // el archivo
val SEGUNDOS = stringPreferencesKey("segundos")      // la clave

class MainActivity : ComponentActivity() {
    var segundos by mutableStateOf("")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1)
        leer()
        setContent {
            TextField(
                value = segundos,
                onValueChange = { segundos = it; guardar() },
                modifier = Modifier.safeDrawingPadding()
            )
        }
    }

    fun leer() {
        lifecycleScope.launch { segundos = datos.data.first()[SEGUNDOS] ?: "10" }
    }

    fun guardar() {
        lifecycleScope.launch { datos.edit { it[SEGUNDOS] = segundos } }
    }

    // Android llama a onStop cuando la app deja de verse
    override fun onStop() {
        super.onStop()
        encargarAviso(this, segundos.toLongOrNull() ?: 10)
    }
}
```

</details>

## Para explicar con la app delante

- Qué se guarda en DataStore y por qué no basta con la variable `segundos`.
- Quién cuenta los segundos cuando la app está cerrada.
- Qué pasa si se quita `guardar()`, y qué pasa si se quita `onStop()`.
