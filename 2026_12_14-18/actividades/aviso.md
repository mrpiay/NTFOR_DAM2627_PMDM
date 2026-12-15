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

En `MainActivity.kt`, se sustituye todo, menos la línea `package`, por esto. El código no lleva los `import`: con el cursor encima de cada nombre en rojo, **Alt + Intro** › **Import**.

```kotlin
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

Si un `import` ofrece varias opciones: `Manifest` es el de `android`; `Notification`, el de `android.app`; y `Text`, el de `androidx.compose.material3`.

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

*File › Project Structure › Dependencies* › módulo **app** › **+** › **Library Dependency**: `androidx.work:work-runtime`, versión **2.11.2**.

### Paso 5 · Dejar el encargo

1. En `onStop`, cambiar `mostrarAviso(this)` por `encargarAviso(this, 10)`.
2. Debajo de la clase `MainActivity`, añadir:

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

`Result` no se importa: es el de `Worker`.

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

## Hazlo tú

Cambiar el texto de la notificación y que llegue al minuto. Mientras tanto, abrir otra app.

<details>
<summary>Solución</summary>

En `mostrarAviso`, el texto de `setContentTitle`. En `onStop`, `encargarAviso(this, 60)`.

</details>
