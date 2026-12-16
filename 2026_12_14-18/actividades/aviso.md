# `aviso` · Avisar con la app cerrada

Al salir de la app, 10 segundos después llega una notificación.

Son dos ideas, una en cada parte:

1. **La notificación:** un mensaje que sale fuera de la app. Necesita permiso.
2. **WorkManager:** una app cerrada no puede contar 10 segundos. Le deja el **encargo** a Android, y Android lo cumple cuando toca.

## Parte 1 · La notificación

### Paso 1 · Crear el proyecto y pedir el permiso en el manifiesto

1. *New Project* › **Empty Activity**: Name `aviso`, Package name `dam.aviso`, Minimum SDK **API 26**.
2. En `AndroidManifest.xml`, debajo de la etiqueta `<manifest …>` y fuera de `<application>`:

```xml
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
```

### Paso 2 · El código

En `MainActivity.kt`, se sustituye todo por esto:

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
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1)
        setContent { Text("Cierra la app", Modifier.safeDrawingPadding()) }
    }

    // Android llama a onStop cuando la app deja de verse
    override fun onStop() {
        super.onStop()
        mostrarAviso(this)
    }
}

fun mostrarAviso(context: Context) {
    val gestor = context.getSystemService(NotificationManager::class.java)
    gestor.createNotificationChannel(
        NotificationChannel("avisos", "Avisos", NotificationManager.IMPORTANCE_DEFAULT)
    )
    val aviso = Notification.Builder(context, "avisos")
        .setSmallIcon(R.drawable.ic_launcher_foreground)
        .setContentTitle("Hora de estirar las piernas")
        .build()
    gestor.notify(1, aviso)
}
```

| Línea | Qué hace |
|---|---|
| `requestPermissions(…)` | Muestra el diálogo del permiso. Es obligatorio desde Android 13 |
| `onStop()` | Android la llama cuando la app deja de verse |
| `NotificationChannel("avisos", "Avisos", …)` | El **canal**: el grupo de notificaciones que se puede silenciar en los ajustes del móvil. Sin canal, no se muestra nada |
| `setSmallIcon` y `setContentTitle` | El icono y el texto de la notificación |
| `gestor.notify(1, aviso)` | La muestra. El 1 es su número: otra con el mismo número la sustituye |

### Paso 3 · Comprobarlo

1. Pulsar ▶ y, en el diálogo, **Allow**.
2. Pulsar **Inicio**: la notificación sale al momento. Se ve al deslizar desde arriba.

## Parte 2 · WorkManager

### Paso 4 · Añadir la biblioteca

1. Abrir **`build.gradle.kts (Module :app)`** y añadir esta línea dentro de `dependencies {`:

```kotlin
    implementation("androidx.work:work-runtime:2.11.2")
```

2. Pulsar **Sync Now**, arriba a la derecha, y esperar a que termine.

### Paso 5 · Dejar el encargo

1. En `onStop`, cambiar `mostrarAviso(this)` por `encargarAviso(this, 10)`.
2. Arriba, con los demás `import`, añadir:

```kotlin
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import java.util.concurrent.TimeUnit
```

3. Debajo de la clase `MainActivity`, añadir:

```kotlin
// Le deja el encargo a Android, que lo cumple aunque la app esté cerrada
fun encargarAviso(context: Context, segundos: Long) {
    val encargo = OneTimeWorkRequestBuilder<Aviso>()
        .setInitialDelay(segundos, TimeUnit.SECONDS)
        .build()
    WorkManager.getInstance(context).enqueue(encargo)
}

// El trabajo: lo que hace Android cuando llega la hora
class Aviso(context: Context, params: WorkerParameters) : Worker(context, params) {
    override fun doWork(): Result {
        mostrarAviso(applicationContext)
        return Result.success()
    }
}
```

| Línea | Qué hace |
|---|---|
| `class Aviso : Worker` | El trabajo. Android llama a `doWork` cuando llega la hora |
| `OneTimeWorkRequestBuilder<Aviso>()` | Un encargo para hacer ese trabajo una vez |
| `setInitialDelay(segundos, …)` | Cuánto tiene que esperar |
| `enqueue(encargo)` | Se lo entrega a Android, que lo guarda |

### Paso 6 · Comprobarlo

1. Pulsar ▶ y después **Inicio**.
2. Abrir las apps recientes y deslizar `aviso` hacia arriba, para cerrarla del todo.
3. Esperar: a los 10 segundos, o un poco más, llega la notificación.

Es importante pulsar antes **Inicio**: así se llama a `onStop` y da tiempo a dejar el encargo. Con **Stop** (■), en Android Studio, el aviso no llega, porque detiene la app a la fuerza y anula sus encargos.

### Paso 7 · Cambiar el texto y el tiempo

1. En `mostrarAviso`, cambiar el texto de `setContentTitle` por `Hora de beber agua`.
2. En `onStop`, cambiar el 10 por 60: `encargarAviso(this, 60)`.
3. Pulsar ▶, después **Inicio**, cerrar la app desde las recientes y abrir otra app.
4. Al minuto, o un poco más, llega el aviso con el texto nuevo, encima de la otra app.

## Para explicar con la app delante

- Quién cuenta los segundos cuando la app está cerrada.
- Para qué sirve el canal.
- Por qué aquí no vale `launch`, como en `candado`: esa corrutina depende de la pantalla y se cancela al cerrarla.
