# Programación multimedia y dispositivos móviles · 2º DAM · Examen parcial (P2) · Simulacro

- **Duración:** 1 hora y 30 minutos.
- **Verdadero o falso** (1 punto): se marca V o F. Cada acierto suma 1 punto, cada error resta 0,5 y una pregunta en blanco vale 0. Los errores solo restan dentro de esta parte, que nunca baja de 0: no quitan puntos de unir pares. Conviene contestar aunque haya dudas: compensa en cuanto se acierta más de una de cada tres veces.
- **Unir pares** (1 punto): cada elemento de la izquierda va con uno de la derecha. La derecha tiene una opción de más, que no va con ninguno. Cada pareja bien unida vale 0,25, y las mal unidas no restan.
- En total, 25 preguntas de 1 punto. **Con 20 puntos se obtiene un 10**: la nota, de 0 a 10, es puntos obtenidos × 10 / 20, y no pasa de 10.
- Debajo de cada pregunta, la respuesta correcta marcada y su porqué.

---


## UD1 · Tecnologías y entornos de desarrollo para dispositivos móviles

### Limitaciones, configuraciones, perfiles y estructura de una app

**1.** Une cada carpeta de recursos con lo que Android elige con ella.

| | Carpeta | | Qué hay en ella |
|---|---|---|---|
| 1 | `values-es` | a | Los colores del modo oscuro |
| 2 | `values-night` | b | El icono de la app |
| 3 | `drawable-xxhdpi` | c | Los textos en español |
| 4 | `mipmap` | d | Las imágenes para pantallas de mucha densidad |
| | | e | Los permisos que pide la app |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **a** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **b**

*Por qué:* Las carpetas con sufijo son **recursos alternativos**: Android elige la que corresponde según el idioma (`-es`), el modo oscuro (`-night`) o la densidad (`-xxhdpi`). Los iconos de la app van en `mipmap`. La e es el **manifiesto** (`AndroidManifest.xml`), no una carpeta de recursos.

**2.** Al girar el móvil, la actividad pasa por `onPause` y `onStop`, pero no se destruye: después vuelve directamente a `onStart` y `onResume`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Al girar, la actividad **se destruye y se vuelve a crear**: `onPause`, `onStop`, `onDestroy` y otra vez `onCreate`, `onStart`, `onResume`. Por eso lo guardado solo con `remember` se pierde al girar.

### Entorno, modificar una app y emuladores

**3.** Las bibliotecas de Compose (`ui`, `material3`, los iconos) se escriben sin versión en `app/build.gradle.kts` porque la versión la pone el Compose BOM (*Bill of Materials*, lista de materiales): `platform(libs.androidx.compose.bom)`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El **BOM** es una lista de versiones de las bibliotecas de Compose que funcionan bien juntas. Así no hay que ajustarlas una a una ni se mezclan versiones incompatibles.

### Tecnologías de desarrollo: nativas y multiplataforma (Flutter)

**4.** En Flutter, la interfaz la dibuja el propio motor de Flutter, y no los controles de Android o de iOS. Por eso una app se ve igual en todos los sistemas.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Flutter no usa los controles de cada sistema: los dibuja él mismo con su motor gráfico. React Native, en cambio, usa los controles nativos de cada sistema.

## UD2 · Desarrollo de aplicaciones móviles e interfaces de usuario

### Kotlin y Compose: estructura de clases e interfaz

**5.** `Animal` es una `data class` con los datos `id`, `nombre`, `especie`, `edad`, `imagen` y `urgente`. Este código escribe `4 y 4` en Logcat: `copy` cambia también el animal original.

```kotlin
val toby = Animal(1, "Toby", "Perro", 3, R.drawable.ic_launcher_foreground, urgente = true)
val copia = toby.copy(edad = 4)
Log.d("Pregunta", "${toby.edad} y ${copia.edad}")
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Escribe `3 y 4`. En una `data class`, `copy(edad = 4)` crea **otro** objeto igual, con la edad cambiada; `toby` no cambia.

**6.** `Animal` es una `data class` con los datos `id`, `nombre`, `especie`, `edad`, `imagen` y `urgente`. Este código escribe `Iguales: true, false`.

```kotlin
val toby = Animal(1, "Toby", "Perro", 3, R.drawable.ic_launcher_foreground, urgente = true)
val copia = toby.copy(edad = 4)
Log.d("Pregunta", "Iguales: ${toby == toby.copy()}, ${toby == copia}")
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* En una `data class`, `==` compara los datos: `toby.copy()` tiene los mismos y es igual; `copia` tiene otra edad y no.

**7.** Este código escribe `id 7: Desconocido`, y la app no se cierra.

```kotlin
val animales = listOf(
    Animal(1, "Toby", "Perro", 3, R.drawable.ic_launcher_foreground, urgente = true),
    Animal(2, "Nube", "Gato", 1, R.drawable.ic_launcher_foreground, urgente = false),
    Animal(3, "Coco", "Perro", 4, R.drawable.ic_launcher_foreground, urgente = true)
)
val buscado: Animal? = animales.find { it.id == 7 }
Log.d("Pregunta", "id 7: ${buscado?.nombre ?: "Desconocido"}")
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `find` devuelve el primero que cumple la condición o `null` si no hay ninguno. Con `null`, `?.` (llamada segura) da `null` en lugar de fallar, y `?:` (Elvis) da `"Desconocido"`.

**8.** Une cada forma de guardar un dato con lo que aguanta.

| | Dónde se guarda | | Qué aguanta |
|---|---|---|---|
| 1 | `remember` | a | Sigue ahí al cerrar y volver a abrir la app |
| 2 | `rememberSaveable` | b | Sobrevive a la recomposición, pero se pierde al girar el móvil |
| 3 | ViewModel | c | Sobrevive también al giro: es el estado de un composable que no debe perderse |
| 4 | Room | d | Sobrevive al giro y guarda el estado de la pantalla y su lógica, pero se pierde al cerrar la app |
| | | e | No es observable: cambiarlo no actualiza la pantalla |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* Por eso las solicitudes (en Room) siguen al cerrar la app y el interruptor «Adopciones urgentes» (en el ViewModel) no. La e es un `var` normal, sin `mutableStateOf`.

**9.** Desde la lista, cuya ruta es `lista`, se abre el detalle de un animal y, desde el detalle, el formulario de solicitud. En la pila de navegación están la lista, el detalle y la solicitud. Con `popBackStack("lista", inclusive = false)` se quitan las pantallas que hay encima de la lista y se vuelve a ella.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `inclusive = false` quiere decir que la lista no se quita. En cambio, `popBackStack()` solo quita la de arriba: volvería al detalle de Nube.

**10.** En el ViewModel está esta función. Con el formulario vacío, se llama a `cambiarTelefono("612")` y después a `cambiarTelefono("612a")`. Al final, el teléfono del formulario es `612a`.

```kotlin
fun cambiarTelefono(valor: String) {
    // Solo se aceptan cifras y como mucho 9
    if (valor.all { it.isDigit() } && valor.length <= 9) {
        _formulario.update { it.copy(telefono = valor) }
    }
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Es `612`. `"612a"` tiene una letra, así que el `if` no se cumple y el estado no cambia. El campo de texto no guarda nada: muestra lo que hay en el estado, y por eso no se puede escribir una letra.

**11.** En un formulario, `form.intentadoEnviar` empieza en `false` y pasa a `true` al pulsar «Enviar», y `form.errorNombre` vale «Escribe tu nombre» si el nombre está vacío. El campo del nombre muestra `errorNombre` cuando no es `null`. Con este código, el error «Escribe tu nombre» se ve desde que se abre el formulario vacío.

```kotlin
val errorNombre = if (form.intentadoEnviar) form.errorNombre else null
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Mientras no se pulsa «Enviar», `intentadoEnviar` es `false` y `errorNombre` vale `null`. Al pulsar, `enviarSolicitud` pone `intentadoEnviar = true` y se ven los errores.

### Pruebas en emuladores y documentar

**12.** `PantallaLista` dibuja los animales en una cuadrícula con `GridCells.Adaptive(minSize = 320.dp)`. Esta vista previa dibuja la lista con 840 dp (*density-independent pixels*, píxeles independientes de la densidad) de ancho sin ejecutar la app, y en ella se ve la cuadrícula con varias columnas.

```kotlin
@Preview(name = "Tableta", widthDp = 840, heightDp = 1200, showBackground = true)
@Composable
fun ListaTabletaPreview() {
    AppTheme {
        PantallaLista(uiState = UiState(), onCambiarUrgentes = {}, onAnimalClick = {})
    }
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `widthDp = 840` le dice que la pantalla tiene 840 dp de ancho, el de una tableta: con columnas de al menos 320 dp, caben dos.

## UD3 · Persistencia, conectividad y servicios del dispositivo móvil

### Persistencia: Room y preferencias

**13.** Une cada pieza de Room con lo que es.

| | Pieza | | Qué es |
|---|---|---|---|
| 1 | `@Entity` | a | Las operaciones, como `@Insert` y `@Query("SELECT …")` |
| 2 | `@Dao` | b | Une las entidades y los DAO (*Data Access Object*, objeto de acceso a datos); hay una sola instancia para toda la app |
| 3 | `@Database` | c | Una tabla: cada objeto es una fila |
| 4 | KSP (*Kotlin Symbol Processing*) | d | Genera, al compilar, el código que abre la base de datos y hace las consultas |
| | | e | Guarda unos pocos valores sueltos de clave y valor, como las preferencias |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **a** &nbsp;&nbsp;&nbsp; 3 → **b** &nbsp;&nbsp;&nbsp; 4 → **d**

*Por qué:* En el proyecto, la entidad es `Solicitud.kt`, el DAO es `SolicitudDao.kt` y la base de datos, `AppDatabase.kt`. KSP escribe el código a partir de sus anotaciones. La e es **DataStore**.

**14.** La pantalla que muestra las solicitudes guardadas, que lee `todas()`, se actualiza sola al guardar una solicitud, sin volver a pedirla, porque `todas()` devuelve un `Flow`. Además, las más recientes salen primero.

```kotlin
@Query("SELECT * FROM solicitudes ORDER BY fecha DESC")
fun todas(): Flow<List<Solicitud>>
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El `Flow` da la lista cada vez que cambia la tabla. `ORDER BY fecha DESC` ordena de la fecha más alta, la más reciente, a la más baja.

### Permisos, tareas en segundo plano y localización

**15.** El permiso `INTERNET` se declara en el manifiesto y, además, se pide a la persona con el diálogo del sistema la primera vez que la app descarga algo.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `INTERNET` es un permiso **normal**: se declara y se concede solo al instalar. Los **peligrosos** (cámara, ubicación) se declaran y, además, se piden mientras se usa la app.

### Conexiones HTTP y sensores

**16.** La función `animales()` de Retrofit es `suspend` y se llama desde `viewModelScope.launch` porque, si la petición HTTP (*HyperText Transfer Protocol*) se hiciera en el hilo principal, Android lanzaría `NetworkOnMainThreadException`.

```kotlin
interface ServicioAnimales {
    @GET("animales.json")
    suspend fun animales(): List<Animal>
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* La petición tarda. Como es `suspend`, se puede pausar mientras espera la respuesta sin bloquear el hilo principal, que es el que dibuja la pantalla.

**17.** En `cargarAnimales()`, sin conexión, la app se cierra, porque `animales()` lanza una excepción.

```kotlin
viewModelScope.launch {
    try {
        val lista = Red.servicio.animales()
        _uiState.update { it.copy(animales = lista, aviso = "Lista actualizada: ${lista.size} animales") }
    } catch (e: Exception) {
        Log.e("App", "No se ha podido cargar la lista", e)
        _uiState.update { it.copy(aviso = "No se ha podido actualizar la lista: se muestran los animales guardados en la app") }
    } finally {
        _uiState.update { it.copy(cargando = false) }
    }
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* La excepción se lanza, pero el `catch` la recoge: escribe el error en Logcat, pone el aviso y la lista sigue con los animales que ya tenía. Por eso la app no se cierra.

**18.** En `AlAgitar`, con el móvil quieto, `g` vale unos 9,8.

```kotlin
val (x, y, z) = event.values
val g = sqrt(x * x + y * y + z * z) / SensorManager.GRAVITY_EARTH
if (g > UMBRAL && ahora - ultima > ESPERA_MS) {
    ultima = ahora
    accion()
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* El módulo de la aceleración, `√(x² + y² + z²)`, vale unos 9,8 m/s² en reposo (la gravedad), pero aquí se divide entre `GRAVITY_EARTH`: `g` está en «gravedades» y vale **1**. Con `UMBRAL = 2.7f`, hay sacudida cuando pasa de 2,7.

### Bluetooth y desplegar en un móvil real

**19.** Une cada necesidad con la tecnología que se usaría.

| | Necesidad | | Tecnología |
|---|---|---|---|
| 1 | Una etiqueta en cada jaula que, al acercar el móvil, abre la ficha del animal | a | Bluetooth de baja energía (BLE, *Bluetooth Low Energy*) |
| 2 | Una báscula que envía el peso de cada animal al móvil, de vez en cuando y con poco consumo | b | NFC (*Near Field Communication*) |
| 3 | Unos auriculares que reciben audio continuo | c | `ConnectivityManager` |
| 4 | Saber si hay conexión, y de qué tipo, antes de cargar la lista | d | Bluetooth clásico |
| | | e | WorkManager |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **a** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **c**

*Por qué:* NFC funciona a unos 4 cm, sin emparejar, y la etiqueta no necesita batería. BLE envía pocos datos con poco consumo; el Bluetooth clásico, mucho tráfico continuo, como el audio. `ConnectivityManager` dice si hay red y de qué tipo. La e es para el trabajo en segundo plano.

## UD4 · Desarrollo de aplicaciones multimedia

### Captura, procesado y conversión de imágenes

**20.** En `Multimedia.kt`, `recortarCuadrado` convierte la foto y `guardarComoJpeg` la procesa.

```kotlin
fun recortarCuadrado(foto: Bitmap): Bitmap {
    val lado = minOf(foto.width, foto.height)
    val x = (foto.width - lado) / 2
    val y = (foto.height - lado) / 2
    val cuadrada = Bitmap.createBitmap(foto, x, y, lado, lado)
    return Bitmap.createScaledBitmap(cuadrada, LADO, LADO, true)
}

fun guardarComoJpeg(context: Context, foto: Bitmap, animalId: Int): File {
    val archivo = archivoFoto(context, animalId)
    archivo.outputStream().use { salida ->
        foto.compress(Bitmap.CompressFormat.JPEG, CALIDAD, salida)
    }
    return archivo
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Es al revés. **Procesar** es cambiar el contenido: `recortarCuadrado` recorta el centro y lo escala a 300 × 300. **Convertir** es cambiar el formato: `guardarComoJpeg` pasa el `Bitmap` a un archivo JPEG (*Joint Photographic Experts Group*) con `compress`.

**21.** Con `private const val CALIDAD = 30` en lugar de 80, el archivo JPEG ocuparía más y la foto se vería mejor.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* JPEG comprime con pérdida, y la calidad va de 0 a 100. Con menos calidad, el archivo es **más pequeño**, pero se nota **más la pérdida** (bloques, bordes borrosos).

**22.** La foto de cada animal se guarda en `filesDir`, en `foto_1.jpg` para el animal de id 1: solo la ve la app, sigue ahí al cerrarla y volver a abrirla, y se borra al desinstalarla.

```kotlin
fun archivoFoto(context: Context, animalId: Int): File =
    File(context.filesDir, "foto_$animalId.jpg")
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `filesDir` es la carpeta **propia** de la app. Al abrir el detalle, `cargarFoto` lee ese archivo con `BitmapFactory.decodeFile`, y por eso la foto no se pierde. Lo que tienen que ver otras apps se guarda en `MediaStore`.

### Reproducción de audio y vídeo, eventos y animaciones

**23.** En `PantallaFormulario`, el sonido va dentro de `LaunchedEffect(form.enviado)` para que suene una vez, al enviar, y no cada vez que la pantalla se vuelve a dibujar.

```kotlin
LaunchedEffect(form.enviado) {
    if (form.enviado) reproducirSonido(context, R.raw.adoptado)
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `LaunchedEffect` ejecuta el bloque solo cuando cambia `form.enviado`. Al escribir en un campo, la pantalla se recompone, pero `form.enviado` no cambia y no suena.

### Desplegar, depurar y documentar

**24.** Une cada mensaje de Logcat con su nivel.

| | Mensaje | | Nivel |
|---|---|---|---|
| 1 | `Log.v` | a | Error, por ejemplo, con la excepción que no deja cargar la lista |
| 2 | `Log.d` | b | Detalle |
| 3 | `Log.w` | c | Depuración: información para quien programa |
| 4 | `Log.e` | d | Aviso |
| | | e | Información |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* *verbose*, *debug*, *warning* y *error*. La e es `Log.i`.

**25.** Para publicar en Google Play se sube un AAB (*Android App Bundle*) de la versión *release*, firmado con la clave propia, que hay que guardar: sin ella no se puede actualizar la app.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El **APK** (*Android Package*) es el archivo que se instala en un móvil; el **AAB**, el formato para Google Play. La versión *debug* es para probar y va firmada con una clave de prueba.
