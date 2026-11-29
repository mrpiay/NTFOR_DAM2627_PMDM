# Programación multimedia y dispositivos móviles · 2º DAM · Examen parcial (P2) · Simulacro

- **Duración del examen:** 100 minutos, en dos sesiones de 50 (13:00 y 13:50).
- **Verdadero o falso** (1 punto): se marca V o F. Cada acierto suma 1 punto, cada error resta 0,5 y una pregunta en blanco vale 0. Los errores solo restan dentro de esta parte, que nunca baja de 0: no quitan puntos de unir pares. Conviene contestar aunque haya dudas: compensa en cuanto se acierta más de una de cada tres veces.
- **Unir pares** (1 punto): cada elemento de la izquierda va con uno de la derecha. La derecha tiene una opción de más, que no va con ninguno. Cada pareja bien unida vale 0,25, y las mal unidas no restan.
- En total, 50 preguntas y 50 puntos; la nota, de 0 a 10, es proporcional: puntos obtenidos × 10 / 50.
- **Preguntas adicionales:** al final hay 16 preguntas optativas, con las mismas reglas, para sustituir preguntas que no se sepan. Sus puntos se suman a los demás, pero la nota no pasa de 50 puntos, es decir, de un 10.
- El simulacro tiene más preguntas que el examen, para practicar más.
- Las preguntas de código son fragmentos de la app del Centro de acogida y de ValoraFlutter.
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

**2.** Los textos se dan en sp (*scale-independent pixels*) y no en dp (*density-independent pixels*) porque los sp, además de medir lo mismo a la vista en cualquier pantalla, crecen o encogen con el tamaño de letra que la persona elige en los ajustes del móvil.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Los dos miden lo mismo a la vista en pantallas de distinta densidad. Los **sp**, además, respetan el tamaño de letra elegido en los ajustes, por accesibilidad.

**3.** Al girar el móvil, la actividad pasa por `onPause` y `onStop`, pero no se destruye: después vuelve directamente a `onStart` y `onResume`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Al girar, la actividad **se destruye y se vuelve a crear**: `onPause`, `onStop`, `onDestroy` y otra vez `onCreate`, `onStart`, `onResume`. Por eso lo guardado solo con `remember` se pierde al girar.

**4.** Como un móvil tiene menos memoria que un ordenador, el sistema puede cerrar una app que está en segundo plano para liberar memoria.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Es una de las limitaciones de un dispositivo móvil, junto con la batería, la pantalla, la red, la interacción con el dedo y la fragmentación.

### Entorno, modificar una app y emuladores

**5.** Las bibliotecas de Compose (`ui`, `material3`, los iconos) se escriben sin versión en `app/build.gradle.kts` porque la versión la pone el Compose BOM (*Bill of Materials*, lista de materiales): `platform(libs.androidx.compose.bom)`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El **BOM** es una lista de versiones de las bibliotecas de Compose que funcionan bien juntas. Así no hay que ajustarlas una a una ni se mezclan versiones incompatibles.

**6.** Une cada archivo o herramienta con lo que hace.

| | Archivo o herramienta | | Qué hace |
|---|---|---|---|
| 1 | `gradle/libs.versions.toml` | a | Lee los archivos de Gradle, descarga las dependencias que faltan y prepara el proyecto con ellas |
| 2 | `app/build.gradle.kts` | b | Da un nombre a cada biblioteca y a su versión: es el catálogo de versiones |
| 3 | *Sync Now* | c | Crea los emuladores (AVD, *Android Virtual Device*) |
| 4 | *Device Manager* | d | Dice qué bibliotecas usa la app, en `dependencies { }` |
| | | e | Muestra los mensajes que escribe la app mientras funciona |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **c**

*Por qué:* Para añadir Navigation Compose, en `libs.versions.toml` se pone su nombre y su versión, y en `app/build.gradle.kts`, `implementation(libs.androidx.navigation.compose)`; después, *Sync Now*. La e es **Logcat**.

**7.** En `MainActivity`, con `private val TAG = "Ciclo"`, el filtro `tag:Ciclo` de Logcat muestra solo los errores de la app (`FATAL EXCEPTION`).

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Muestra los mensajes con la **etiqueta** `Ciclo`, como los que escribe `Log.d(TAG, "onStart")`, sean del nivel que sean. Entre los muchos mensajes del sistema, deja ver solo esos.

### Tecnologías de desarrollo: nativas y multiplataforma (Flutter)

**8.** En Flutter, la interfaz la dibuja el propio motor de Flutter, y no los controles de Android o de iOS. Por eso una app se ve igual en todos los sistemas.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Flutter no usa los controles de cada sistema: los dibuja él mismo con su motor gráfico. React Native, en cambio, usa los controles nativos de cada sistema.

## UD2 · Desarrollo de aplicaciones móviles e interfaces de usuario

### Kotlin y Compose: estructura de clases e interfaz

**9.** Este código escribe `4 y 4` en Logcat: `copy` cambia también el animal original.

```kotlin
val luna = Animal(1, "Luna", "Perro", 3, R.drawable.ic_launcher_foreground, urgente = true)
val copia = luna.copy(edad = 4)
Log.d("Pregunta", "${luna.edad} y ${copia.edad}")
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Escribe `3 y 4`. En una `data class`, `copy(edad = 4)` crea **otro** objeto igual, con la edad cambiada; `luna` no cambia.

**10.** Este código escribe `id 7: Desconocido`, y la app no se cierra.

```kotlin
val animales = listOf(
    Animal(1, "Luna", "Perro", 3, R.drawable.ic_launcher_foreground, urgente = true),
    Animal(2, "Misi", "Gato", 1, R.drawable.ic_launcher_foreground, urgente = false),
    Animal(3, "Kira", "Perro", 4, R.drawable.ic_launcher_foreground, urgente = true)
)
val buscado: Animal? = animales.find { it.id == 7 }
Log.d("Pregunta", "id 7: ${buscado?.nombre ?: "Desconocido"}")
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `find` devuelve el primero que cumple la condición o `null` si no hay ninguno. Con `null`, `?.` (llamada segura) da `null` en lugar de fallar, y `?:` (Elvis) da `"Desconocido"`.

**11.** Con la lista de la pregunta anterior, `animales.filter { it.urgente }` devuelve el primer animal urgente, Luna, de tipo `Animal?`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Eso es `find`. `filter` devuelve una **lista** con todos los que cumplen la condición (Luna y Kira), de tipo `List<Animal>`.

**12.** Este código escribe `1 y 1`: al activar el filtro, Misi se borra de la lista de animales.

```kotlin
val estado = AcogidaUiState(
    animales = listOf(
        Animal(1, "Luna", "Perro", 3, R.drawable.ic_launcher_foreground, urgente = true),
        Animal(2, "Misi", "Gato", 1, R.drawable.ic_launcher_foreground, urgente = false)
    )
)
val urgente = estado.copy(soloUrgentes = true)
Log.d("Pregunta", "${urgente.animales.size} y ${urgente.animalesVisibles.size}")
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Escribe `2 y 1`. `copy` solo cambia `soloUrgentes`: la lista `animales` sigue con los dos. `animalesVisibles` se calcula cada vez a partir de `animales` y del filtro, y solo deja a Luna. Filtrar no borra animales, solo cambia los que se ven.

**13.** En `AcogidaViewModel` hay dos variables para el estado de la lista. Así solo el ViewModel puede cambiar el estado, y las pantallas leen `uiState`, de solo lectura, con `collectAsState()`.

```kotlin
private val _uiState = MutableStateFlow(AcogidaUiState())
val uiState: StateFlow<AcogidaUiState> = _uiState.asStateFlow()
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `_uiState` es modificable, pero privado; `uiState` es la misma información, pública y de solo lectura. Solo el ViewModel la cambia, con `_uiState.update { it.copy(…) }`.

**14.** Une cada forma de guardar un dato con lo que aguanta.

| | Dónde se guarda | | Qué aguanta |
|---|---|---|---|
| 1 | `remember` | a | Sigue ahí al cerrar y volver a abrir la app |
| 2 | `rememberSaveable` | b | Sobrevive a la recomposición, pero se pierde al girar el móvil |
| 3 | ViewModel | c | Sobrevive también al giro: es el estado de un composable que no debe perderse |
| 4 | Room | d | Sobrevive al giro y guarda el estado de la pantalla y su lógica, pero se pierde al cerrar la app |
| | | e | No es observable: cambiarlo no actualiza la pantalla |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* Por eso las solicitudes (en Room) siguen al cerrar la app y el interruptor «Adopciones urgentes» (en el ViewModel) no. La e es un `var` normal, sin `mutableStateOf`.

**15.** `PantallaLista` recibe el ViewModel y el `navController`, y con ellos cambia el filtro y abre el detalle de un animal.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Recibe el **estado** (`uiState`) y **lambdas** (`onCambiarUrgentes`, `onAnimalClick`…). Es el flujo unidireccional de datos: el estado baja y los eventos suben. Quien decide qué hacer es `AcogidaApp`, que conecta las lambdas con el ViewModel y la navegación. Así la pantalla se puede previsualizar y probar por separado.

**16.** En la lista se pulsa en Misi y, en su detalle, «Solicitar adopción». En la pila de navegación están la lista, el detalle de Misi y la solicitud. Con `popBackStack("lista", inclusive = false)` se quitan las pantallas que hay encima de la lista y se vuelve a ella.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `inclusive = false` quiere decir que la lista no se quita. En cambio, `popBackStack()` solo quita la de arriba: volvería al detalle de Misi.

**17.** Con este destino, si se navega a `detalle/99` y no hay ningún animal con ese id, la app se cierra.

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `buscarAnimal(99)` devuelve `null`, y `PantallaDetalle`, que recibe un `Animal?`, trata ese caso: muestra «Animal no encontrado» en la barra y «No se ha encontrado el animal.».

**18.** En un móvil en vertical, de unos 400 dp de ancho, esta cuadrícula muestra una columna; en una tableta, dos o tres. No hace falta ningún `if`.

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

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `GridCells.Adaptive(minSize = 320.dp)` mete tantas columnas como quepan, de al menos 320 dp cada una, con el ancho que hay en cada momento, también al girar.

**19.** Con este estado del formulario, `form.esValido` vale `true`.

```kotlin
val form = FormularioUiState(
    nombre = "Ana", email = "ana@correo.es",
    telefono = "612345678", aceptaCondiciones = true
)
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El nombre no está vacío, el correo cumple la expresión regular (tiene una `@` y un punto después), el teléfono tiene 9 cifras y se aceptan las condiciones: los cuatro `error…` son `null`, y `esValido` solo es `true` en ese caso.

**20.** En el ViewModel está esta función. Con el formulario vacío, se llama a `cambiarTelefono("612")` y después a `cambiarTelefono("612a")`. Al final, el teléfono del formulario es `612a`.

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

### Pruebas en emuladores y documentar

**21.** Esta vista previa dibuja la lista con 840 dp de ancho sin ejecutar la app, y en ella se ve la cuadrícula con varias columnas.

```kotlin
@Preview(name = "Tableta", widthDp = 840, heightDp = 1200, showBackground = true)
@Composable
fun ListaTabletaPreview() {
    CentroAcogidaTheme {
        PantallaLista(uiState = AcogidaUiState(), onCambiarUrgentes = {}, onAnimalClick = {})
    }
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `widthDp = 840` le dice que la pantalla tiene 840 dp de ancho, el de una tableta: con columnas de al menos 320 dp, caben dos.

**22.** Si al probar la app en el emulador aparece `FATAL EXCEPTION` en Logcat, la app se ha cerrado, y la primera línea del error dice por qué.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Logcat muestra los mensajes de la app mientras funciona y sus errores; `FATAL EXCEPTION` quiere decir que la app se ha cerrado.

**23.** Para probar la app basta con un emulador de móvil y datos correctos: el giro, la tableta y el formulario con datos erróneos no hace falta probarlos.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Se prueban las tareas reales, como las usaría una persona: navegar, rellenar el formulario con datos **buenos y malos**, **girar** el móvil y volver atrás, en **varios tamaños** (móvil y tableta) y con el teclado en pantalla.

**24.** `.widthIn(max = 600.dp)` en la columna del detalle hace que, en el móvil, la columna mida 600 dp de ancho.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Limita el ancho a **600 dp como máximo**. En el móvil, más estrecho, no cambia nada; en la tableta, evita que los textos y los campos ocupen todo el ancho, con líneas larguísimas.

## UD3 · Persistencia, conectividad y servicios del dispositivo móvil

### Persistencia: Room y preferencias

**25.** Une cada pieza de Room con lo que es.

| | Pieza | | Qué es |
|---|---|---|---|
| 1 | `@Entity` | a | Las operaciones, como `@Insert` y `@Query("SELECT …")` |
| 2 | `@Dao` | b | Une las entidades y los DAO (*Data Access Object*, objeto de acceso a datos); hay una sola instancia para toda la app |
| 3 | `@Database` | c | Una tabla: cada objeto es una fila |
| 4 | KSP (*Kotlin Symbol Processing*) | d | Genera, al compilar, el código que abre la base de datos y hace las consultas |
| | | e | Guarda unos pocos valores sueltos de clave y valor, como las preferencias |

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **a** &nbsp;&nbsp;&nbsp; 3 → **b** &nbsp;&nbsp;&nbsp; 4 → **d**

*Por qué:* En el proyecto, la entidad es `Solicitud.kt`, el DAO es `SolicitudDao.kt` y la base de datos, `AcogidaDatabase.kt`. KSP escribe el código a partir de sus anotaciones. La e es **DataStore**.

**26.** Para guardar el último filtro elegido basta con DataStore; para las solicitudes de adopción enviadas se usa Room.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* DataStore es para **unos pocos valores sueltos** de clave y valor; Room, para datos con estructura y muchos registros que se consultan con SQL (*Structured Query Language*).

**27.** En `Solicitud`, el id lo pone la base de datos al insertar la fila: 1, 2, 3… El `= 0` es solo el valor por defecto, para poder crear una `Solicitud` sin inventarse un id.

```kotlin
@Entity(tableName = "solicitudes")
data class Solicitud(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val animalId: Int,
    …
)
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Con `autoGenerate = true`, Room entiende el 0 como «sin id todavía» y pone el siguiente. Así los ids nunca se repiten.

### Permisos, tareas en segundo plano y localización

**28.** El permiso `INTERNET` se declara en el manifiesto y, además, se pide a la persona con el diálogo del sistema la primera vez que la app descarga algo.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `INTERNET` es un permiso **normal**: se declara y se concede solo al instalar. Los **peligrosos** (cámara, ubicación) se declaran y, además, se piden mientras se usa la app.

**29.** Une cada tarea con lo que se usa para hacerla.

| | Tarea | | Con qué |
|---|---|---|---|
| 1 | Cargar la lista de animales al abrir la pantalla | a | Un servicio de primer plano, con su notificación |
| 2 | Recordar mañana una solicitud pendiente, aunque se cierre la app o se reinicie el móvil | b | Una corrutina (`viewModelScope.launch`) |
| 3 | Una audioguía del centro que sigue sonando con la pantalla apagada | c | WorkManager |
| 4 | Responder cuando se conecta el cargador | d | Un receptor de difusión (`BroadcastReceiver`) |
| | | e | Un `SensorEventListener` |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **d**

*Por qué:* La corrutina es para lo que tarda mientras se usa la pantalla, y se cancela si se sale. WorkManager hace el trabajo aunque se cierre la app, cuando se cumplan sus condiciones. El servicio de primer plano sigue con su notificación visible. El receptor de difusión responde a avisos del sistema. La e recibe los valores de un sensor.

**30.** Desde Android 12, aunque la app pida la ubicación precisa, la persona puede dar solo la aproximada, y la app tiene que funcionar igual. Por eso el proyecto pide a la vez `ACCESS_FINE_LOCATION` y `ACCESS_COARSE_LOCATION`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Para calcular la distancia al centro basta con la aproximada. Si se deniegan las dos, la app no se cierra: avisa «Sin permiso de ubicación no se puede calcular la distancia.».

### Conexiones HTTP y sensores

**31.** La función `animales()` de Retrofit es `suspend` y se llama desde `viewModelScope.launch` porque, si la petición HTTP (*HyperText Transfer Protocol*) se hiciera en el hilo principal, Android lanzaría `NetworkOnMainThreadException`.

```kotlin
interface ServicioAnimales {
    @GET("animales.json")
    suspend fun animales(): List<Animal>
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* La petición tarda. Como es `suspend`, se puede pausar mientras espera la respuesta sin bloquear el hilo principal, que es el que dibuja la pantalla.

**32.** En `cargarAnimales()`, sin conexión, la app se cierra, porque `animales()` lanza una excepción.

```kotlin
viewModelScope.launch {
    try {
        val lista = Red.servicio.animales()
        _uiState.update { it.copy(animales = lista, aviso = "Lista actualizada: ${lista.size} animales") }
    } catch (e: Exception) {
        Log.e("CentroAcogida", "No se ha podido cargar la lista", e)
        _uiState.update { it.copy(aviso = "No se ha podido actualizar la lista: se muestran los animales guardados en la app") }
    } finally {
        _uiState.update { it.copy(cargando = false) }
    }
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* La excepción se lanza, pero el `catch` la recoge: escribe el error en Logcat, pone el aviso y la lista sigue con los animales que ya tenía. Por eso la app no se cierra.

**33.** Si el servidor responde con un 404, Retrofit lanza una `HttpException`, que trae el código en `e.code()`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Cada problema lanza una excepción distinta: sin conexión, `IOException`; el servidor responde con un error (404, 500…), `HttpException`; la respuesta no es el JSON (*JavaScript Object Notation*) esperado, `SerializationException`.

**34.** Este código falla, porque el JSON trae un campo, `chip`, que `Animal` no tiene.

```kotlin
val json = Json { ignoreUnknownKeys = true }
val texto = """{"id": 11, "nombre": "Bimba", "especie": "Perro", "edad": 2, "urgente": true, "chip": "941000123"}"""
val a = json.decodeFromString<Animal>(texto)
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Con `ignoreUnknownKeys = true`, los campos que `Animal` no tiene se ignoran, y se crea a Bimba. La descripción queda en su valor por defecto, `""`, y la imagen también, porque es `@Transient`. Sin `ignoreUnknownKeys`, sí fallaría, con `JsonDecodingException`.

**35.** En `AlAgitar`, con el móvil quieto, `g` vale unos 9,8.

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

**36.** Une cada necesidad del centro con la tecnología que se usaría.

| | Necesidad | | Tecnología |
|---|---|---|---|
| 1 | Una etiqueta en cada jaula que, al acercar el móvil, abre la ficha del animal | a | Bluetooth de baja energía (BLE, *Bluetooth Low Energy*) |
| 2 | Una báscula que envía el peso de cada animal al móvil, de vez en cuando y con poco consumo | b | NFC (*Near Field Communication*) |
| 3 | Unos auriculares que reciben audio continuo | c | `ConnectivityManager` |
| 4 | Saber si hay conexión, y de qué tipo, antes de cargar la lista | d | Bluetooth clásico |
| | | e | WorkManager |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **a** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **c**

*Por qué:* NFC funciona a unos 4 cm, sin emparejar, y la etiqueta no necesita batería. BLE envía pocos datos con poco consumo; el Bluetooth clásico, mucho tráfico continuo, como el audio. `ConnectivityManager` dice si hay red y de qué tipo. La e es para el trabajo en segundo plano.

**37.** Desde Android 12, para buscar dispositivos Bluetooth y conectarse a ellos, la app pide `BLUETOOTH_SCAN` y `BLUETOOTH_CONNECT` mientras se usa.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `BLUETOOTH_SCAN` es para buscar y `BLUETOOTH_CONNECT`, para conectarse. Para probarlo hacen falta dos dispositivos reales.

**38.** Para ejecutar la app desde Android Studio en un móvil real basta con conectarlo por USB (*Universal Serial Bus*): no hay que activar nada en el móvil.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Hay que activar las **opciones de desarrollador** y la **depuración USB**. La otra forma es copiar el APK (*Android Package*) al móvil y abrirlo, permitiendo instalar apps de esa fuente.

## UD4 · Desarrollo de aplicaciones multimedia

### Captura, procesado y conversión de imágenes

**39.** En `Multimedia.kt`, `recortarCuadrado` convierte la foto y `guardarComoJpeg` la procesa.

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

**40.** Con `private const val CALIDAD = 30` en lugar de 80, el archivo JPEG ocuparía más y la foto se vería mejor.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* JPEG comprime con pérdida, y la calidad va de 0 a 100. Con menos calidad, el archivo es **más pequeño**, pero se nota **más la pérdida** (bloques, bordes borrosos).

**41.** Una foto de 12 megapíxeles ocupa en memoria unos 48 MB, a 4 bytes por píxel. Mostrarla tal cual en una tarjeta pequeña puede cerrar la app, y por eso se reduce antes.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* 12 millones de píxeles × 4 bytes = 48 MB. Sin reducirla, gasta memoria y puede dar `OutOfMemoryError`.

**42.** Une cada pieza con lo que hace.

| | Pieza | | Qué hace |
|---|---|---|---|
| 1 | `TakePicturePreview` | a | La galería compartida: lo que se guarda ahí lo ven otras apps |
| 2 | `TakePicture` | b | Abre la cámara del sistema y devuelve una foto pequeña |
| 3 | CameraX | c | Abre la cámara del sistema y guarda la foto entera en un archivo |
| 4 | `MediaStore` | d | La cámara con vista previa dentro de la app |
| | | e | Reproduce efectos de sonido cortos |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* El proyecto usa `TakePicturePreview`, que devuelve un `Bitmap` pequeño. La e es `SoundPool`.

**43.** La foto de cada animal se guarda en `filesDir`, en `foto_1.jpg` para el animal de id 1: solo la ve la app, sigue ahí al cerrarla y volver a abrirla, y se borra al desinstalarla.

```kotlin
fun archivoFoto(context: Context, animalId: Int): File =
    File(context.filesDir, "foto_$animalId.jpg")
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `filesDir` es la carpeta **propia** de la app. Al abrir el detalle, `cargarFoto` lee ese archivo con `BitmapFactory.decodeFile`, y por eso la foto no se pierde. Lo que tienen que ver otras apps se guarda en `MediaStore`.

### Reproducción de audio y vídeo, eventos y animaciones

**44.** Une cada clase o librería con para qué se usa.

| | Clase o librería | | Para qué |
|---|---|---|---|
| 1 | `SoundPool` | a | Grabar del micrófono, con el permiso `RECORD_AUDIO` |
| 2 | `MediaPlayer` | b | Efectos cortos que suenan al instante, varias veces y a la vez; se cargan antes en memoria |
| 3 | Media3 (ExoPlayer) | c | Audio largo, uno por reproductor; al terminar se libera con `release()` |
| 4 | `MediaRecorder` | d | La librería actual de Google para reproducir audio y vídeo, también por *streaming* |
| | | e | Abrir la cámara del sistema y devolver una foto pequeña |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* `SoundPool` es para efectos; `MediaPlayer` y Media3, para música, audio largo y vídeo. La e es `TakePicturePreview`.

**45.** En `PantallaSolicitud`, el sonido va dentro de `LaunchedEffect(form.enviado)` para que suene una vez, al enviar, y no cada vez que la pantalla se vuelve a dibujar.

```kotlin
LaunchedEffect(form.enviado) {
    if (form.enviado) reproducirSonido(context, R.raw.adoptado)
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `LaunchedEffect` ejecuta el bloque solo cuando cambia `form.enviado`. Al escribir en un campo, la pantalla se recompone, pero `form.enviado` no cambia y no suena.

**46.** En `TarjetaAnimal`, la transparencia de «Adopción urgente» va de 1 a 0,3 y vuelve, sin parar, y cada ida o vuelta dura 800 ms.

```kotlin
val latido = rememberInfiniteTransition(label = "urgente")
val transparencia by latido.animateFloat(
    initialValue = 1f,
    targetValue = 0.3f,
    animationSpec = infiniteRepeatable(tween(800), RepeatMode.Reverse),
    label = "transparencia"
)
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `rememberInfiniteTransition` es una animación que se repite sin fin; `tween(800)` da la duración y `RepeatMode.Reverse` hace que vuelva de 0,3 a 1.

### Desplegar, depurar y documentar

**47.** Une cada mensaje de Logcat con su nivel.

| | Mensaje | | Nivel |
|---|---|---|---|
| 1 | `Log.v` | a | Error, por ejemplo, con la excepción que no deja cargar la lista |
| 2 | `Log.d` | b | Detalle |
| 3 | `Log.w` | c | Depuración: información para quien programa |
| 4 | `Log.e` | d | Aviso |
| | | e | Información |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* *verbose*, *debug*, *warning* y *error*. La e es `Log.i`.

**48.** En Logcat, el filtro `tag:CentroAcogida` muestra solo los mensajes cuya etiqueta es exactamente `CentroAcogida`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `tag:` también muestra los que el sistema escribe sobre la app, como los de la memoria («GC freed…»), porque su etiqueta contiene el nombre. Para que sea exactamente esa etiqueta: `tag~:^CentroAcogida$`, una expresión regular.

**49.** Para publicar en Google Play se sube un AAB (*Android App Bundle*) de la versión *release*, firmado con la clave propia, que hay que guardar: sin ella no se puede actualizar la app.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El **APK** es el archivo que se instala en un móvil; el **AAB**, el formato para Google Play. La versión *debug* es para probar y va firmada con una clave de prueba.

**50.** En `DOCUMENTACION.md`, «Qué hace» y «Cómo se usa» son para quien mantiene la app, y «Cómo se compila e instala», para quien la usa.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Es al revés: «Qué hace» y «Cómo se usa» son para quien **usa** la app; «Cómo se compila e instala», «Permisos» y «Pruebas», para quien la **mantiene** o la revisa.

## Preguntas adicionales

Optativas, con las mismas reglas, para sustituir preguntas que no se sepan.

**51.** Une cada pieza de ValoraFlutter con lo que hace lo mismo en Android nativo.

| | Flutter | | Android nativo |
|---|---|---|---|
| 1 | `Navigator.pushNamed(context, '/nota')` | a | `Modifier.clickable` |
| 2 | `ListView.builder` con `ListTile` | b | `navigate("nota/5")`, de Navigation Compose |
| 3 | `pubspec.yaml`, con paquetes de pub.dev | c | `LazyColumn` con `items` |
| 4 | `InkWell(onTap: …)` | d | Gradle y `libs.versions.toml` |
| | | e | Room |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* La e no tiene pareja: ValoraFlutter no guarda nada en el móvil (haría falta un paquete como `sqflite`), y sin conexión avisa.

**52.** Este código de Dart escribe `3` y `3`, como en Kotlin.

```dart
print(7 / 2);
print(7 ~/ 2);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Escribe `3.5` y `3`. En Dart, `/` siempre da un `double`, y la división entera tiene su propio operador, `~/`. En Kotlin, `7 / 2` da `3`.

**53.** Con el *hot reload*, al guardar un cambio en el código, la app vuelve a empezar y el contador vuelve a 0.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Eso es el *hot restart*. El *hot reload* aplica el cambio a la app en marcha **sin perder el estado**: el contador sigue en el mismo número.

**54.** En ValoraFlutter, la descarga empieza en `initState`, y no en `build`, porque `initState` se ejecuta una sola vez y `build`, cada vez que hay que redibujar la pantalla.

```dart
@override
void initState() {
  super.initState();
  _carga = cargarEvaluaciones();
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Si la descarga estuviera en `build`, se repetiría en cada redibujado (al girar, al cambiar de pestaña…). El botón de recargar hace una descarga nueva con `setState(() { _carga = cargarEvaluaciones(); })`, que hace que se vuelva a ejecutar `build`.

**55.** Este código escribe `Iguales: true, false`.

```kotlin
val luna = Animal(1, "Luna", "Perro", 3, R.drawable.ic_launcher_foreground, urgente = true)
val copia = luna.copy(edad = 4)
Log.d("Pregunta", "Iguales: ${luna == luna.copy()}, ${luna == copia}")
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* En una `data class`, `==` compara los datos: `luna.copy()` tiene los mismos y es igual; `copia` tiene otra edad y no.

**56.** En `items(uiState.animalesVisibles, key = { it.id })`, si dos animales tienen el mismo id, la app se cierra.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `key` identifica cada elemento por su id, para que Compose no los confunda cuando la lista cambia. Las claves tienen que ser únicas.

**57.** Con este código, en `PantallaSolicitud`, el error «Escribe tu nombre» se ve desde que se abre el formulario vacío.

```kotlin
val errorNombre = if (form.intentadoEnviar) form.errorNombre else null
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Mientras no se pulsa «Enviar», `intentadoEnviar` es `false` y `errorNombre` vale `null`. Al pulsar, `enviarSolicitud` pone `intentadoEnviar = true` y se ven los errores.

**58.** Antes de abrir el formulario se llama a `viewModel.reiniciarFormulario()` porque el ViewModel es el mismo para toda la app: sin ello, al abrir el formulario de otro animal saldrían los datos del anterior.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El ViewModel se crea fuera del `NavHost`, así que todas las pantallas comparten el mismo, y con él el mismo formulario.

**59.** Documentar el desarrollo de una app es explicar qué hace cada archivo, cómo se ejecuta y qué se ha probado.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Es lo que dicen los apuntes de la UD2, apartado 7. En el proyecto, es `DOCUMENTACION.md`.

**60.** «Mis solicitudes» se actualiza sola al guardar una solicitud, sin volver a pedirla, porque `todas()` devuelve un `Flow`. Además, las más recientes salen primero.

```kotlin
@Query("SELECT * FROM solicitudes ORDER BY fecha DESC")
fun todas(): Flow<List<Solicitud>>
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El `Flow` da la lista cada vez que cambia la tabla. `ORDER BY fecha DESC` ordena de la fecha más alta, la más reciente, a la más baja.

**61.** En `cargarAnimales()` (pregunta 32), el bloque `finally` solo se ejecuta si la descarga ha ido bien.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* El `finally` se ejecuta **siempre**, haya ido bien o mal, y quita la barra de progreso (`cargando = false`).

**62.** Para leer una etiqueta NFC, el móvil y la etiqueta se tienen que emparejar una vez, como con Bluetooth.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* NFC no empareja: basta con acercar el móvil, a unos 4 cm. Con Bluetooth sí se emparejan los dispositivos una vez.

**63.** HTTPS es HTTP cifrado con TLS (*Transport Layer Security*). Desde Android 9, las apps no pueden usar HTTP sin cifrar salvo que se configure expresamente.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Con HTTPS, nadie puede leer ni cambiar los datos por el camino, y el servidor demuestra quién es con un certificado.

**64.** Si se cierra la cámara sin hacer la foto, `bitmap` es `null` y no se guarda nada.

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

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `TakePicturePreview` devuelve una foto pequeña, o `null` si se cancela. El `if` solo procesa y guarda cuando hay foto.

**65.** En el Profiler, el modo *profileable* da todo el detalle de cada objeto en memoria, aunque la app vaya más lenta mientras mide.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Eso es *debuggable*, que sirve para buscar fugas de memoria. *Profileable* mide con poco impacto, con tiempos parecidos a los de un móvil real.

**66.** MP4 es un códec, así que un vídeo MP4 se reproduce en cualquier móvil.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* MP4 es un **contenedor**: el archivo que junta las pistas. El **códec** es cómo está comprimida cada pista (H.264 para el vídeo, AAC para el audio), y un MP4 puede no reproducirse si su códec no está en el móvil.
