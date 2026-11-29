# PMDM · Preguntas de práctica de la 1ª evaluación

Sesenta y seis preguntas para practicar, sin las respuestas. Tienen las mismas reglas que el examen y no tienen duración; el [simulacro](simulacro-P2-PMDM.md) tiene el tamaño del examen. Las respuestas, con su explicación, están en [banco-preguntas-PMDM-solucion.md](banco-preguntas-PMDM-solucion.md).

- **Verdadero o falso** (1 punto): se marca V o F. Cada acierto suma 1 punto, cada error resta 0,5 y una pregunta en blanco vale 0. Los errores solo restan dentro de esta parte, que nunca baja de 0: no quitan puntos de unir pares. Conviene contestar aunque haya dudas: compensa en cuanto se acierta más de una de cada tres veces.
- **Unir pares** (1 punto): cada elemento de la izquierda va con uno de la derecha. La derecha tiene una opción de más, que no va con ninguno. Cada pareja bien unida vale 0,25, y las mal unidas no restan.

Algunas preguntas usan el código de otra y lo dicen con su número.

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

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**2.** Los textos se dan en sp (*scale-independent pixels*) y no en dp (*density-independent pixels*) porque los sp, además de medir lo mismo a la vista en cualquier pantalla, crecen o encogen con el tamaño de letra que la persona elige en los ajustes del móvil.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**3.** Al girar el móvil, la actividad pasa por `onPause` y `onStop`, pero no se destruye: después vuelve directamente a `onStart` y `onResume`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**4.** Como un móvil tiene menos memoria que un ordenador, el sistema puede cerrar una app que está en segundo plano para liberar memoria.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### Entorno, modificar una app y emuladores

**5.** Las bibliotecas de Compose (`ui`, `material3`, los iconos) se escriben sin versión en `app/build.gradle.kts` porque la versión la pone el Compose BOM (*Bill of Materials*, lista de materiales): `platform(libs.androidx.compose.bom)`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**6.** Une cada archivo o herramienta con lo que hace.

| | Archivo o herramienta | | Qué hace |
|---|---|---|---|
| 1 | `gradle/libs.versions.toml` | a | Lee los archivos de Gradle, descarga las dependencias que faltan y prepara el proyecto con ellas |
| 2 | `app/build.gradle.kts` | b | Da un nombre a cada biblioteca y a su versión: es el catálogo de versiones |
| 3 | *Sync Now* | c | Crea los emuladores (AVD, *Android Virtual Device*) |
| 4 | *Device Manager* | d | Dice qué bibliotecas usa la app, en `dependencies { }` |
| | | e | Muestra los mensajes que escribe la app mientras funciona |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**7.** En `MainActivity`, con `private val TAG = "Ciclo"`, el filtro `tag:Ciclo` de Logcat muestra solo los errores de la app (`FATAL EXCEPTION`).

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### Tecnologías de desarrollo: nativas y multiplataforma (Flutter)

**8.** En Flutter, la interfaz la dibuja el propio motor de Flutter, y no los controles de Android o de iOS. Por eso una app se ve igual en todos los sistemas.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**9.** Une cada pieza de una app de Flutter con lo que hace lo mismo en Android nativo.

| | Flutter | | Android nativo |
|---|---|---|---|
| 1 | `Navigator.pushNamed(context, '/nota')` | a | `Modifier.clickable` |
| 2 | `ListView.builder` con `ListTile` | b | `navigate("nota/5")`, de Navigation Compose |
| 3 | `pubspec.yaml`, con paquetes de pub.dev | c | `LazyColumn` con `items` |
| 4 | `InkWell(onTap: …)` | d | Gradle y `libs.versions.toml` |
| | | e | Room |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**10.** Este código de Dart escribe `3` y `3`, como en Kotlin.

```dart
print(7 / 2);
print(7 ~/ 2);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**11.** Con el *hot reload*, al guardar un cambio en el código, la app vuelve a empezar y el contador vuelve a 0.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**12.** En una pantalla de Flutter que descarga datos de internet, la descarga empieza en `initState`, y no en `build`, porque `initState` se ejecuta una sola vez y `build`, cada vez que hay que redibujar la pantalla.

```dart
@override
void initState() {
  super.initState();
  _carga = cargarEvaluaciones();
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

## UD2 · Desarrollo de aplicaciones móviles e interfaces de usuario

### Kotlin y Compose: estructura de clases e interfaz

**13.** `Animal` es una `data class` con los datos `id`, `nombre`, `especie`, `edad`, `imagen` y `urgente`. Este código escribe `4 y 4` en Logcat: `copy` cambia también el animal original.

```kotlin
val toby = Animal(1, "Toby", "Perro", 3, R.drawable.ic_launcher_foreground, urgente = true)
val copia = toby.copy(edad = 4)
Log.d("Pregunta", "${toby.edad} y ${copia.edad}")
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**14.** `Animal` es una `data class` con los datos `id`, `nombre`, `especie`, `edad`, `imagen` y `urgente`. Este código escribe `Iguales: true, false`.

```kotlin
val toby = Animal(1, "Toby", "Perro", 3, R.drawable.ic_launcher_foreground, urgente = true)
val copia = toby.copy(edad = 4)
Log.d("Pregunta", "Iguales: ${toby == toby.copy()}, ${toby == copia}")
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**15.** Este código escribe `id 7: Desconocido`, y la app no se cierra.

```kotlin
val animales = listOf(
    Animal(1, "Toby", "Perro", 3, R.drawable.ic_launcher_foreground, urgente = true),
    Animal(2, "Nube", "Gato", 1, R.drawable.ic_launcher_foreground, urgente = false),
    Animal(3, "Coco", "Perro", 4, R.drawable.ic_launcher_foreground, urgente = true)
)
val buscado: Animal? = animales.find { it.id == 7 }
Log.d("Pregunta", "id 7: ${buscado?.nombre ?: "Desconocido"}")
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**16.** Con la lista de la pregunta 15, `animales.filter { it.urgente }` devuelve el primer animal urgente, Toby, de tipo `Animal?`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**17.** En `UiState`, `animalesVisibles` es una propiedad calculada con `get()`: cada vez que se lee, da los animales de `animales` que pasan el filtro (con `soloUrgentes = true`, solo los urgentes). Este código escribe `1 y 1`: al activar el filtro, Nube se borra de la lista de animales.

```kotlin
val estado = UiState(
    animales = listOf(
        Animal(1, "Toby", "Perro", 3, R.drawable.ic_launcher_foreground, urgente = true),
        Animal(2, "Nube", "Gato", 1, R.drawable.ic_launcher_foreground, urgente = false)
    )
)
val urgente = estado.copy(soloUrgentes = true)
Log.d("Pregunta", "${urgente.animales.size} y ${urgente.animalesVisibles.size}")
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**18.** Un ViewModel tiene dos variables para el estado de la lista. Así solo el ViewModel puede cambiar el estado, y las pantallas leen `uiState`, de solo lectura, con `collectAsState()`.

```kotlin
private val _uiState = MutableStateFlow(UiState())
val uiState: StateFlow<UiState> = _uiState.asStateFlow()
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**19.** Une cada forma de guardar un dato con lo que aguanta.

| | Dónde se guarda | | Qué aguanta |
|---|---|---|---|
| 1 | `remember` | a | Sigue ahí al cerrar y volver a abrir la app |
| 2 | `rememberSaveable` | b | Sobrevive a la recomposición, pero se pierde al girar el móvil |
| 3 | ViewModel | c | Sobrevive también al giro: es el estado de un composable que no debe perderse |
| 4 | Room | d | Sobrevive al giro y guarda el estado de la pantalla y su lógica, pero se pierde al cerrar la app |
| | | e | No es observable: cambiarlo no actualiza la pantalla |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**20.** Con esta firma, `PantallaLista` recibe el ViewModel y el `navController`, y con ellos cambia el filtro y abre el detalle de un animal.

```kotlin
@Composable
fun PantallaLista(
    uiState: UiState,
    onCambiarUrgentes: (Boolean) -> Unit,
    onAnimalClick: (Animal) -> Unit
)
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**21.** Desde la lista, cuya ruta es `lista`, se abre el detalle de un animal y, desde el detalle, el formulario de solicitud. En la pila de navegación están la lista, el detalle y la solicitud. Con `popBackStack("lista", inclusive = false)` se quitan las pantallas que hay encima de la lista y se vuelve a ella.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**22.** `buscarAnimal(id)` devuelve `animales.find { it.id == id }`, y el parámetro `animal` de `PantallaDetalle` es de tipo `Animal?`. Con este destino, si se navega a `detalle/99` y no hay ningún animal con ese id, la app se cierra.

```kotlin
composable(
    route = "detalle/{animalId}",
    arguments = listOf(navArgument("animalId") { type = NavType.IntType })
) { entrada ->
    val id = entrada.arguments?.getInt("animalId") ?: -1
    PantallaDetalle(
        animal = viewModel.buscarAnimal(id),
        onVolver = { navController.popBackStack() },
        onSolicitar = { … }
    )
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**23.** En un móvil en vertical, de unos 400 dp de ancho, esta cuadrícula muestra una columna; en una tableta, dos o tres. No hace falta ningún `if`.

```kotlin
LazyVerticalGrid(
    columns = GridCells.Adaptive(minSize = 320.dp),
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp)
) {
    items(uiState.animalesVisibles, key = { it.id }) { animal ->
        TarjetaAnimal(animal = animal, onClick = { onAnimalClick(animal) })
    }
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**24.** En `items(uiState.animalesVisibles, key = { it.id })`, si dos animales tienen el mismo id, la app se cierra.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**25.** En `FormularioUiState`, `esValido` es `true` si el nombre no está vacío, el correo tiene algo, una `@`, algo, un punto y algo, el teléfono tiene exactamente 9 cifras y se aceptan las condiciones. Con este estado del formulario, `form.esValido` vale `true`.

```kotlin
val form = FormularioUiState(
    nombre = "Ana", email = "ana@correo.es",
    telefono = "612345678", aceptaCondiciones = true
)
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**26.** En el ViewModel está esta función. Con el formulario vacío, se llama a `cambiarTelefono("612")` y después a `cambiarTelefono("612a")`. Al final, el teléfono del formulario es `612a`.

```kotlin
fun cambiarTelefono(valor: String) {
    // Solo se aceptan cifras y como mucho 9
    if (valor.all { it.isDigit() } && valor.length <= 9) {
        _formulario.update { it.copy(telefono = valor) }
    }
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**27.** En un formulario, `form.intentadoEnviar` empieza en `false` y pasa a `true` al pulsar «Enviar», y `form.errorNombre` vale «Escribe tu nombre» si el nombre está vacío. El campo del nombre muestra `errorNombre` cuando no es `null`. Con este código, el error «Escribe tu nombre» se ve desde que se abre el formulario vacío.

```kotlin
val errorNombre = if (form.intentadoEnviar) form.errorNombre else null
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**28.** Una app crea un solo ViewModel fuera del `NavHost`, y en él guarda también el formulario de solicitud. Antes de abrir el formulario se llama a `viewModel.reiniciarFormulario()` porque el ViewModel es el mismo para toda la app: sin ello, al abrir el formulario de otro animal saldrían los datos del anterior.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### Pruebas en emuladores y documentar

**29.** `PantallaLista` dibuja los animales en una cuadrícula con `GridCells.Adaptive(minSize = 320.dp)`. Esta vista previa dibuja la lista con 840 dp de ancho sin ejecutar la app, y en ella se ve la cuadrícula con varias columnas.

```kotlin
@Preview(name = "Tableta", widthDp = 840, heightDp = 1200, showBackground = true)
@Composable
fun ListaTabletaPreview() {
    AppTheme {
        PantallaLista(uiState = UiState(), onCambiarUrgentes = {}, onAnimalClick = {})
    }
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**30.** Si al probar la app en el emulador aparece `FATAL EXCEPTION` en Logcat, la app se ha cerrado, y la primera línea del error dice por qué.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**31.** Para probar la app basta con un emulador de móvil y datos correctos: el giro, la tableta y el formulario con datos erróneos no hace falta probarlos.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**32.** `.widthIn(max = 600.dp)` en la columna del detalle hace que, en el móvil, la columna mida 600 dp de ancho.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**33.** Documentar el desarrollo de una app es explicar qué hace cada archivo, cómo se ejecuta y qué se ha probado.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

## UD3 · Persistencia, conectividad y servicios del dispositivo móvil

### Persistencia: Room y preferencias

**34.** Une cada pieza de Room con lo que es.

| | Pieza | | Qué es |
|---|---|---|---|
| 1 | `@Entity` | a | Las operaciones, como `@Insert` y `@Query("SELECT …")` |
| 2 | `@Dao` | b | Une las entidades y los DAO (*Data Access Object*, objeto de acceso a datos); hay una sola instancia para toda la app |
| 3 | `@Database` | c | Una tabla: cada objeto es una fila |
| 4 | KSP (*Kotlin Symbol Processing*) | d | Genera, al compilar, el código que abre la base de datos y hace las consultas |
| | | e | Guarda unos pocos valores sueltos de clave y valor, como las preferencias |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**35.** Para guardar el último filtro elegido basta con DataStore; para las solicitudes de adopción enviadas se usa Room.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**36.** En `Solicitud`, el id lo pone la base de datos al insertar la fila: 1, 2, 3… El `= 0` es solo el valor por defecto, para poder crear una `Solicitud` sin inventarse un id.

```kotlin
@Entity(tableName = "solicitudes")
data class Solicitud(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val animalId: Int,
    …
)
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**37.** La pantalla que muestra las solicitudes guardadas, que lee `todas()`, se actualiza sola al guardar una solicitud, sin volver a pedirla, porque `todas()` devuelve un `Flow`. Además, las más recientes salen primero.

```kotlin
@Query("SELECT * FROM solicitudes ORDER BY fecha DESC")
fun todas(): Flow<List<Solicitud>>
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### Permisos, tareas en segundo plano y localización

**38.** El permiso `INTERNET` se declara en el manifiesto y, además, se pide a la persona con el diálogo del sistema la primera vez que la app descarga algo.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**39.** Une cada tarea con lo que se usa para hacerla.

| | Tarea | | Con qué |
|---|---|---|---|
| 1 | Cargar la lista de animales al abrir la pantalla | a | Un servicio de primer plano, con su notificación |
| 2 | Recordar mañana una solicitud pendiente, aunque se cierre la app o se reinicie el móvil | b | Una corrutina (`viewModelScope.launch`) |
| 3 | Una audioguía que sigue sonando con la pantalla apagada | c | WorkManager |
| 4 | Responder cuando se conecta el cargador | d | Un receptor de difusión (`BroadcastReceiver`) |
| | | e | Un `SensorEventListener` |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**40.** Desde Android 12, aunque la app pida la ubicación precisa, la persona puede dar solo la aproximada, y la app tiene que funcionar igual. Por eso una app que calcula a qué distancia está la persona de un lugar pide a la vez `ACCESS_FINE_LOCATION` y `ACCESS_COARSE_LOCATION`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### Conexiones HTTP y sensores

**41.** La función `animales()` de Retrofit es `suspend` y se llama desde `viewModelScope.launch` porque, si la petición HTTP (*HyperText Transfer Protocol*) se hiciera en el hilo principal, Android lanzaría `NetworkOnMainThreadException`.

```kotlin
interface ServicioAnimales {
    @GET("animales.json")
    suspend fun animales(): List<Animal>
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**42.** En `cargarAnimales()`, sin conexión, la app se cierra, porque `animales()` lanza una excepción.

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**43.** En `cargarAnimales()` (pregunta 42), el bloque `finally` solo se ejecuta si la descarga ha ido bien.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**44.** Si el servidor responde con un 404, Retrofit lanza una `HttpException`, que trae el código en `e.code()`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**45.** Este código falla, porque el JSON (*JavaScript Object Notation*) trae un campo, `chip`, que `Animal` no tiene.

```kotlin
val json = Json { ignoreUnknownKeys = true }
val texto = """{"id": 11, "nombre": "Bimba", "especie": "Perro", "edad": 2, "urgente": true, "chip": "941000123"}"""
val a = json.decodeFromString<Animal>(texto)
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**46.** HTTPS es HTTP cifrado con TLS (*Transport Layer Security*). Desde Android 9, las apps no pueden usar HTTP sin cifrar salvo que se configure expresamente.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**47.** En `AlAgitar`, con el móvil quieto, `g` vale unos 9,8.

```kotlin
val (x, y, z) = event.values
val g = sqrt(x * x + y * y + z * z) / SensorManager.GRAVITY_EARTH
if (g > UMBRAL && ahora - ultima > ESPERA_MS) {
    ultima = ahora
    accion()
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### Bluetooth y desplegar en un móvil real

**48.** Une cada necesidad con la tecnología que se usaría.

| | Necesidad | | Tecnología |
|---|---|---|---|
| 1 | Una etiqueta en cada jaula que, al acercar el móvil, abre la ficha del animal | a | Bluetooth de baja energía (BLE, *Bluetooth Low Energy*) |
| 2 | Una báscula que envía el peso de cada animal al móvil, de vez en cuando y con poco consumo | b | NFC (*Near Field Communication*) |
| 3 | Unos auriculares que reciben audio continuo | c | `ConnectivityManager` |
| 4 | Saber si hay conexión, y de qué tipo, antes de cargar la lista | d | Bluetooth clásico |
| | | e | WorkManager |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**49.** Desde Android 12, para buscar dispositivos Bluetooth y conectarse a ellos, la app pide `BLUETOOTH_SCAN` y `BLUETOOTH_CONNECT` mientras se usa.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**50.** Para leer una etiqueta NFC, el móvil y la etiqueta se tienen que emparejar una vez, como con Bluetooth.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**51.** Para ejecutar la app desde Android Studio en un móvil real basta con conectarlo por USB (*Universal Serial Bus*): no hay que activar nada en el móvil.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

## UD4 · Desarrollo de aplicaciones multimedia

### Captura, procesado y conversión de imágenes

**52.** En `Multimedia.kt`, `recortarCuadrado` convierte la foto y `guardarComoJpeg` la procesa.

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**53.** Con `private const val CALIDAD = 30` en lugar de 80, el archivo JPEG (*Joint Photographic Experts Group*) ocuparía más y la foto se vería mejor.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**54.** Una foto de 12 megapíxeles ocupa en memoria unos 48 MB, a 4 bytes por píxel. Mostrarla tal cual en una tarjeta pequeña puede cerrar la app, y por eso se reduce antes.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**55.** Une cada pieza con lo que hace.

| | Pieza | | Qué hace |
|---|---|---|---|
| 1 | `TakePicturePreview` | a | La galería compartida: lo que se guarda ahí lo ven otras apps |
| 2 | `TakePicture` | b | Abre la cámara del sistema y devuelve una foto pequeña |
| 3 | CameraX | c | Abre la cámara del sistema y guarda la foto entera en un archivo |
| 4 | `MediaStore` | d | La cámara con vista previa dentro de la app |
| | | e | Reproduce efectos de sonido cortos |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**56.** La foto de cada animal se guarda en `filesDir`, en `foto_1.jpg` para el animal de id 1: solo la ve la app, sigue ahí al cerrarla y volver a abrirla, y se borra al desinstalarla.

```kotlin
fun archivoFoto(context: Context, animalId: Int): File =
    File(context.filesDir, "foto_$animalId.jpg")
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**57.** Si se cierra la cámara sin hacer la foto, `bitmap` es `null` y no se guarda nada.

```kotlin
val hacerFoto = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
    if (bitmap != null) {
        val cuadrada = recortarCuadrado(bitmap)
        val archivo = guardarComoJpeg(context, cuadrada, animal.id)
        foto = cuadrada
        aviso = "Foto guardada: ${archivo.name}, ${archivo.length() / 1024} KB"
    }
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### Reproducción de audio y vídeo, eventos y animaciones

**58.** Une cada clase o librería con para qué se usa.

| | Clase o librería | | Para qué |
|---|---|---|---|
| 1 | `SoundPool` | a | Grabar del micrófono, con el permiso `RECORD_AUDIO` |
| 2 | `MediaPlayer` | b | Efectos cortos que suenan al instante, varias veces y a la vez; se cargan antes en memoria |
| 3 | Media3 (ExoPlayer) | c | Audio largo, uno por reproductor; al terminar se libera con `release()` |
| 4 | `MediaRecorder` | d | La librería actual de Google para reproducir audio y vídeo, también por *streaming* |
| | | e | Abrir la cámara del sistema y devolver una foto pequeña |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**59.** En `PantallaFormulario`, el sonido va dentro de `LaunchedEffect(form.enviado)` para que suene una vez, al enviar, y no cada vez que la pantalla se vuelve a dibujar.

```kotlin
LaunchedEffect(form.enviado) {
    if (form.enviado) reproducirSonido(context, R.raw.adoptado)
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**60.** En `TarjetaAnimal`, la transparencia del aviso de animal urgente va de 1 a 0,3 y vuelve, sin parar, y cada ida o vuelta dura 800 ms.

```kotlin
val latido = rememberInfiniteTransition(label = "urgente")
val transparencia by latido.animateFloat(
    initialValue = 1f,
    targetValue = 0.3f,
    animationSpec = infiniteRepeatable(tween(800), RepeatMode.Reverse),
    label = "transparencia"
)
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**61.** MP4 es un códec, así que un vídeo MP4 se reproduce en cualquier móvil.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### Desplegar, depurar y documentar

**62.** Une cada mensaje de Logcat con su nivel.

| | Mensaje | | Nivel |
|---|---|---|---|
| 1 | `Log.v` | a | Error, por ejemplo, con la excepción que no deja cargar la lista |
| 2 | `Log.d` | b | Detalle |
| 3 | `Log.w` | c | Depuración: información para quien programa |
| 4 | `Log.e` | d | Aviso |
| | | e | Información |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

**63.** En Logcat, el filtro `tag:App` muestra solo los mensajes cuya etiqueta es exactamente `App`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**64.** Para publicar en Google Play se sube un AAB (*Android App Bundle*) de la versión *release*, firmado con la clave propia, que hay que guardar: sin ella no se puede actualizar la app.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**65.** En el Profiler, el modo *profileable* da todo el detalle de cada objeto en memoria, aunque la app vaya más lenta mientras mide.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

**66.** En `DOCUMENTACION.md`, «Qué hace» y «Cómo se usa» son para quien mantiene la app, y «Cómo se compila e instala», para quien la usa.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐
