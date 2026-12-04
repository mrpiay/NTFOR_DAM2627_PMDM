# PMDM · Preguntas de práctica de la 1ª evaluación

Setenta y dos preguntas para practicar, sin las respuestas. Las 25 primeras son las del examen parcial (P2); las demás son del mismo tipo, ordenadas por proyectos. Tienen las mismas reglas que el examen y no tienen duración. Las respuestas, con su explicación, están en [banco-preguntas-solucion.md](banco-preguntas-solucion.md).

- **Verdadero o falso** (1 punto): se marca V o F. Cada acierto suma 1 punto, cada error resta 0,5 y una pregunta en blanco vale 0. Los errores solo restan dentro de esta parte, que nunca baja de 0: no quitan puntos de unir pares.
- **Unir pares** (1 punto): cada elemento de la izquierda va con uno de la derecha. La derecha tiene una opción de más, que no va con ninguno. Cada pareja bien unida vale 0,25, y las mal unidas no restan.
- Las preguntas son de los tres proyectos guiados: **Centro de acogida** (Android, con Kotlin y Compose), **Hola Flutter** y **ValoraDart**. El título de cada pregunta dice de qué proyecto es, y el texto, de qué archivo.
- En las de verdadero o falso, lo que se marca es si la **Afirmación** es verdadera o falsa.

---

## El examen parcial (P2)

### 1. Centro de acogida · Los archivos del proyecto

Une cada archivo del proyecto con lo que contiene.

| | Archivo | | Qué contiene |
|---|---|---|---|
| 1 | `SolicitudDao.kt` | a | La `data class` con los datos de un animal: id, nombre, especie, edad… |
| 2 | `Animal.kt` | b | Los textos de la app, para poder traducirlos |
| 3 | `AcogidaViewModel.kt` | c | Las consultas a la base de datos de Room: guardar una solicitud y leerlas todas |
| 4 | `DatosAnimales.kt` | d | La lista de animales que trae la propia app |
| | | e | El estado de la lista y del formulario, y las funciones que lo cambian |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

### 2. Centro de acogida · Un animal y su copia

En `Animal.kt` (aquí, sin la imagen ni la descripción):

```kotlin
data class Animal(
    val id: Int,
    val nombre: String,
    val especie: String,
    val edad: Int,
    val urgente: Boolean
)
```

**Afirmación:** como todas las propiedades son `val`, a un `Animal` ya creado no se le puede cambiar la edad. Para tener el mismo animal con otra edad, se crea una copia con `copy(edad = 4)`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 3. Centro de acogida · El interruptor de urgentes

En `AcogidaUiState.kt`, la lista que se dibuja es `animalesVisibles`:

```kotlin
val animalesVisibles: List<Animal>
    get() = animales
        .filter { !soloUrgentes || it.urgente }
        .filter { it.nombre.contains(textoBusqueda.trim(), ignoreCase = true) }
```

- `soloUrgentes: Boolean` es el interruptor «Adopciones urgentes» de la pantalla de la lista.
- `urgente: Boolean` es una propiedad de cada `Animal`.

**Afirmación:** el primer `filter` deja pasar los mismos animales que este:

```kotlin
.filter { animal ->
    if (soloUrgentes) animal.urgente
    else true
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 4. Centro de acogida · El buscador

El mismo código de la pregunta 3, en `AcogidaUiState.kt`. La segunda línea con `filter` es la del buscador:

```kotlin
.filter { it.nombre.contains(textoBusqueda.trim(), ignoreCase = true) }
```

- `textoBusqueda: String` es lo que se escribe en «Buscar por nombre».
- En la lista están Luna, Misi, Toby, Nala, Rocky, Coco, Kira y Simba, y el interruptor de urgentes está apagado.

**Afirmación:** al escribir «na », con un espacio al final, en la lista salen Luna y Nala.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 5. Centro de acogida · Quién cambia el estado

En `AcogidaViewModel.kt`:

```kotlin
private val _uiState = MutableStateFlow(AcogidaUiState())
val uiState: StateFlow<AcogidaUiState> = _uiState.asStateFlow()

fun cambiarBusqueda(texto: String) {
    _uiState.update { it.copy(textoBusqueda = texto) }
}
```

**Afirmación:** la pantalla de la lista puede cambiar el texto de búsqueda escribiendo directamente en `uiState`, porque es público.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 6. Centro de acogida · Ir al detalle de un animal

En `AcogidaApp.kt`, al pulsar una tarjeta de la lista:

```kotlin
onAnimalClick = { animal -> navController.navigate("detalle/${animal.id}") }
```

Y la ruta del detalle:

```kotlin
composable(
    route = "detalle/{animalId}",
    arguments = listOf(navArgument("animalId") { type = NavType.IntType })
) { entrada ->
    val id = entrada.arguments?.getInt("animalId") ?: -1
    PantallaDetalle(animal = viewModel.buscarAnimal(id), …)
}
```

**Afirmación:** al pulsar la tarjeta de Toby, que tiene `id = 3`, este código, sin `arguments`, hace lo mismo que el de arriba: `id` vale 3 y la pantalla de detalle recibe a Toby.

```kotlin
composable("detalle/{animalId}") { entrada ->
    val id = entrada.arguments?.getString("animalId")?.toInt() ?: -1
    PantallaDetalle(animal = viewModel.buscarAnimal(id), …)
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 7. Centro de acogida · Lo que se ve en la lista

Une cada elemento de Compose de `PantallaLista.kt` con lo que se ve en la pantalla de la lista.

| | Elemento | | Lo que se ve |
|---|---|---|---|
| 1 | `LazyVerticalGrid` | a | Una barra que se mueve mientras se carga la lista |
| 2 | `Switch` | b | El interruptor «Adopciones urgentes» |
| 3 | `OutlinedTextField` | c | Las tarjetas de los animales, en una o más columnas, según el ancho |
| 4 | `LinearProgressIndicator` | d | El cuadro «Buscar por nombre» |
| | | e | Una barra abajo, con botones para ir a cada pantalla |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

### 8. Centro de acogida · Dónde se guarda la foto

En `Multimedia.kt`:

```kotlin
// El archivo de la foto de un animal, en la carpeta privada de la app
fun archivoFoto(context: Context, animalId: Int): File =
    File(context.filesDir, "foto_$animalId.jpg")
```

- Luna tiene `id = 1`.

**Afirmación:** la foto de Luna se guarda en la galería del móvil, como `foto_1.jpg`, y se ve desde la app de fotos.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 9. Centro de acogida · Las solicitudes en Room

En `Solicitud.kt`:

```kotlin
@Entity(tableName = "solicitudes")
data class Solicitud(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val animalId: Int,
    val animalNombre: String,
    val nombre: String,
    val email: String,
    val telefono: String,
    val fecha: Long = System.currentTimeMillis()
)
```

**Afirmación:** cada `Solicitud` es una fila de la tabla `solicitudes`, y al guardarla Room le da un `id` nuevo, aunque en el ViewModel se cree sin escribir el `id`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 10. Centro de acogida · Mis solicitudes

En `AcogidaViewModel.kt`, al enviar una solicitud válida:

```kotlin
viewModelScope.launch {
    dao.insertar(Solicitud(animalId = animal.id, animalNombre = animal.nombre,
        nombre = f.nombre, email = f.email, telefono = f.telefono))
}
```

Y la pantalla «Mis solicitudes» las lee con esta consulta, en `SolicitudDao.kt`:

```kotlin
@Query("SELECT * FROM solicitudes ORDER BY fecha DESC")
fun todas(): Flow<List<Solicitud>>
```

**Afirmación:** las solicitudes de «Mis solicitudes» se borran al cerrar la app y volver a abrirla.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 11. Centro de acogida · Sin Internet

En `AcogidaUiState.kt`, la lista empieza con los animales que trae la app:

```kotlin
val animales: List<Animal> = DatosAnimales.animales,
```

Y en `AcogidaViewModel.kt`, al abrir la app se pide la lista a Internet:

```kotlin
try {
    val lista = Red.servicio.animales()
    _uiState.update { it.copy(animales = lista, aviso = "Lista actualizada: ${lista.size} animales") }
} catch (e: Exception) {
    _uiState.update { it.copy(aviso = "No se ha podido actualizar la lista: se muestran los animales guardados en la app") }
}
```

**Afirmación:** si se abre la app sin conexión a Internet, la lista de animales sale vacía.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 12. Hola Flutter · Las piezas del contador

Une cada pieza del código de `lib/main.dart` con lo que es.

| | Pieza | | Qué es |
|---|---|---|---|
| 1 | `setState` | a | Avisa a Flutter de que el estado ha cambiado, para que vuelva a ejecutar `build` y redibuje |
| 2 | `MyApp` | b | El número del contador: el estado de la pantalla |
| 3 | `Scaffold` | c | La estructura de la pantalla: la barra de arriba, el contenido y el botón flotante |
| 4 | `_counter` | d | El widget raíz, sin estado: el título, los colores y la pantalla de inicio |
| | | e | El archivo con las librerías que usa el proyecto |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

### 13. Hola Flutter · Sin setState

En `lib/main.dart`, en `_MyHomePageState`:

```dart
int _counter = 0;

void _incrementCounter() {
  setState(() {
    _counter++;
  });
}
```

**Afirmación:** si se quitara `setState` y quedara solo `_counter++;`, el número aumentaría, pero la pantalla seguiría mostrando el de antes.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 14. Hola Flutter · El hot reload

Con el contador en marcha en el emulador:

1. Se pulsa **+** cuatro veces: el número está en **4**.
2. En `lib/main.dart`, se cambia `'Flutter Demo Home Page'` por `'Ejemplo de aplicación Flutter'`.
3. Se guarda con **Ctrl + S**, y se hace el *hot reload*.

**Afirmación:** el título cambia en el emulador, y el número vuelve a 0.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 15. Hola Flutter · El botón +

En `lib/main.dart`, el botón flotante:

```dart
floatingActionButton: FloatingActionButton(
  onPressed: _incrementCounter,
  tooltip: 'Increment',
  child: const Icon(Icons.add),
),
```

- `_incrementCounter` es la función `void _incrementCounter()` de la pregunta 13.

**Afirmación:** `_incrementCounter` va sin paréntesis porque se pasa la función al botón, para que la llame cada vez que se pulse.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 16. Hola Flutter · Y en el iPhone

El contador se ha ejecutado en el emulador de Android y en Chrome, desde un ordenador con Windows. Para iOS existe la orden:

```powershell
flutter create --platforms ios .
```

**Afirmación:** desde ese ordenador con Windows, con esa orden y `flutter run`, se compila y se prueba la app de iOS.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 17. Hola Flutter · La cinta DEBUG

Al ejecutar el contador con **Run**, en la esquina de arriba a la derecha sale una cinta con la palabra **DEBUG**.

**Afirmación:** la cinta sale porque **Run** compila la app en modo *debug*, y no sale en la versión final, la que genera `flutter build apk`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 18. Hola Flutter · El contenido de la pantalla

En `lib/main.dart`, se cambia el contenido de la pantalla por este:

```dart
body: Center(
  child: Row(
    mainAxisAlignment: .center,
    children: [
      const Text('You have pushed the button this many times:'),
      Text('$_counter', style: Theme.of(context).textTheme.headlineMedium),
    ],
  ),
),
```

**Afirmación:** los dos textos salen uno al lado del otro.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 19. ValoraDart · Los archivos del proyecto

Une cada archivo de ValoraDart con lo que contiene.

| | Archivo | | Qué contiene |
|---|---|---|---|
| 1 | `bin/valora_dart.dart` | a | Las clases `Valoracion` y `Evaluacion`, con la media y el recuento: solo datos y cálculos |
| 2 | `pubspec.yaml` | b | La descarga de cada archivo JSON, con el paquete `http` |
| 3 | `lib/valoracion.dart` | c | El nombre del proyecto y las librerías que usa, como `http` |
| 4 | `lib/servicio_valora.dart` | d | `main`, que descarga las tres evaluaciones y escribe el resumen de cada una |
| | | e | El proyecto de Android en el que se mete el código al compilar |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

### 20. ValoraDart · Crear una valoración

En `lib/valoracion.dart`:

```dart
class Valoracion {
  final int id;
  final int nota;

  Valoracion({required this.id, required this.nota});
}
```

**Afirmación:** `Valoracion(4, 1)` crea una valoración con el id 4 y la nota 1.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 21. ValoraDart · Un getter

En `lib/valoracion.dart`, en la clase `Evaluacion`:

```dart
int get total => valoraciones.length;
```

**Afirmación:** `total` se usa con paréntesis, `evaluacion.total()`, porque es una función.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 22. ValoraDart · Las notas con map y reduce

En `lib/valoracion.dart`, en el getter `media` de la clase `Evaluacion`:

```dart
final suma = valoraciones.map((v) => v.nota).reduce((a, b) => a + b);
```

- `valoraciones` es una `List<Valoracion>`, y cada `Valoracion` tiene `final int nota;`.
- La evaluación tiene tres valoraciones, con las notas 2, 5 y 4.

**Afirmación:** `map` saca la nota de cada valoración, `(2, 5, 4)`, y `reduce` llama una sola vez a `(a, b) => a + b`, con las tres notas juntas, para sumarlas todas de golpe.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 23. ValoraDart · La evaluación sin archivo

En `lib/servicio_valora.dart`:

```dart
Future<List<Valoracion>?> descargar(int evaluacion) async {
  final url = Uri.parse('${urlBase}valora$evaluacion.json');
  final respuesta = await http.get(url);

  if (respuesta.statusCode == 404) {
    return null;
  }
  …
```

- En la carpeta de GitHub no hay archivo `valora3.json`: el servidor responde con el código 404.

**Afirmación:** `descargar(3)` lanza una excepción, y el programa se cierra sin mostrar nada de la 3ª evaluación.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 24. ValoraDart · Esperar a la respuesta

En `lib/servicio_valora.dart`, dentro de `descargar`, que es `async`:

```dart
final respuesta = await http.get(url);

if (respuesta.statusCode == 404) {
```

**Afirmación:** sin `await`, `respuesta` sería un `Future`, todavía sin resolver, en lugar de la respuesta del servidor, y `respuesta.statusCode` no compilaría.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 25. ValoraDart · El recuento de las notas

En `lib/valoracion.dart`, en el getter `recuento`:

```dart
final veces = {5: 0, 4: 0, 3: 0, 2: 0, 1: 0};
for (final valoracion in valoraciones) {
  veces[valoracion.nota] = veces[valoracion.nota]! + 1;
}
```

- `veces` es un `Map<int, int>`: cada nota, con las veces que se ha dado.

**Afirmación:** leer de un mapa da un `int?`, porque la clave podría no estar; el `!` dice que aquí el valor no es `null`, y sin él no compilaría.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

## Más preguntas · Centro de acogida

### 26. Centro de acogida · Las rutas de la navegación

Une cada ruta del `NavHost` de `AcogidaApp.kt` con la pantalla que muestra.

| | Ruta | | Pantalla |
|---|---|---|---|
| 1 | `"solicitud/{animalId}"` | a | La lista de animales, con el buscador y el interruptor de urgentes |
| 2 | `"lista"` | b | La cámara del sistema, para hacer una foto del animal |
| 3 | `"solicitudes"` | c | El formulario para pedir la adopción de un animal |
| 4 | `"detalle/{animalId}"` | d | «Mis solicitudes»: las solicitudes enviadas |
| | | e | Los datos de un animal, con el botón «Solicitar adopción» |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

### 27. Centro de acogida · Un animal que no está

En `PantallaDetalle.kt`, que recibe `animal: Animal?`, la barra de arriba:

```kotlin
TopAppBar(
    title = { Text(animal?.nombre ?: "Animal no encontrado") },
    …
)
```

- `animal` es lo que devuelve `buscarAnimal(id)`: el animal con ese id, o `null` si no hay ninguno.

**Afirmación:** si `buscarAnimal` devuelve `null`, la barra de arriba dice «Animal no encontrado», y la app no se cierra.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 28. Centro de acogida · Año o años

En `TarjetaAnimal.kt`:

```kotlin
val anios = if (animal.edad == 1) "año" else "años"
Text("${animal.especie} · ${animal.edad} $anios")
```

- Misi es un gato con `edad = 1`.

**Afirmación:** la tarjeta de Misi dice «Gato · 1 años».

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 29. Centro de acogida · Los errores del formulario

En `PantallaSolicitud.kt`, con `form: FormularioUiState`:

```kotlin
// Los errores solo se muestran después de pulsar «Enviar»
val errorNombre = if (form.intentadoEnviar) form.errorNombre else null
```

- `intentadoEnviar: Boolean` empieza en `false`, y pasa a `true` al pulsar «Enviar».
- `errorNombre: String?` es «Escribe tu nombre» si el nombre está vacío, y `null` si no.

**Afirmación:** al abrir el formulario, con todo vacío, el campo del nombre ya sale en rojo con «Escribe tu nombre».

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 30. Centro de acogida · Solo cifras en el teléfono

En `AcogidaViewModel.kt`, cada vez que cambia el campo del teléfono:

```kotlin
fun cambiarTelefono(valor: String) {
    // Solo se aceptan cifras y como mucho 9
    if (valor.all { it.isDigit() } && valor.length <= 9) {
        _formulario.update { it.copy(telefono = valor) }
    }
}
```

**Afirmación:** si se intenta escribir una letra en el teléfono, no aparece: el campo se queda como estaba.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 31. Centro de acogida · El ciclo de vida

En `MainActivity.kt`, cada función del ciclo de vida escribe su nombre en Logcat:

```kotlin
override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    Log.d(TAG, "onCreate")
    …
}
override fun onStart() { super.onStart(); Log.d(TAG, "onStart") }
override fun onResume() { super.onResume(); Log.d(TAG, "onResume") }
override fun onPause() { super.onPause(); Log.d(TAG, "onPause") }
```

**Afirmación:** al abrir la app, en Logcat salen `onCreate`, `onStart` y `onResume`, en ese orden.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 32. Centro de acogida · La foto y el sonido

Une cada pieza de `PantallaDetalle.kt` y `Multimedia.kt` con lo que hace en la app.

| | Pieza | | Qué hace |
|---|---|---|---|
| 1 | `MediaPlayer` | a | Pide el permiso para usar la cámara |
| 2 | `RequestPermission()` | b | Guarda la solicitud de adopción en la base de datos |
| 3 | `TakePicturePreview()` | c | Recorta el centro de la foto en un cuadrado y lo deja en 300 × 300 píxeles |
| 4 | `recortarCuadrado` | d | Abre la cámara del sistema y devuelve una foto pequeña |
| | | e | Reproduce el sonido al enviar la solicitud |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

### 33. Centro de acogida · Agitar el móvil

En `PantallaLista.kt`:

```kotlin
// Agitar el móvil recarga la lista
AlAgitar(onSacudida = onRecargar)
```

Y en la barra de arriba de la misma pantalla:

```kotlin
IconButton(onClick = onRecargar) {
    Icon(Icons.Filled.Refresh, contentDescription = "Recargar la lista")
}
```

- En `AcogidaApp.kt`, `onRecargar = viewModel::cargarAnimales`.

**Afirmación:** agitar el móvil hace lo mismo que pulsar el botón de recargar: vuelve a pedir la lista de animales a Internet.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 34. Centro de acogida · Varias sacudidas seguidas

En `AcogidaViewModel.kt`, al principio de `cargarAnimales`:

```kotlin
fun cargarAnimales() {
    // Si ya se está cargando, no se empieza otra carga
    if (_uiState.value.cargando) return
    _uiState.update { it.copy(cargando = true, aviso = null) }
    …
}
```

- Al terminar la carga, `cargando` vuelve a `false`.

**Afirmación:** si se agita el móvil tres veces seguidas mientras se carga la lista, se hacen tres descargas a la vez.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 35. Centro de acogida · Una sola base de datos

En `AcogidaDatabase.kt`:

```kotlin
@Volatile private var instancia: AcogidaDatabase? = null

// Una sola base de datos para toda la app
fun obtener(context: Context): AcogidaDatabase =
    instancia ?: synchronized(this) {
        instancia ?: Room.databaseBuilder(context, AcogidaDatabase::class.java, "acogida.db")
            .build()
            .also { instancia = it }
    }
```

**Afirmación:** `obtener` crea una base de datos nueva cada vez que se llama.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 36. Centro de acogida · El aviso de la lista

En `PantallaLista.kt`, debajo del interruptor de urgentes:

```kotlin
uiState.aviso?.let { Text(it, style = MaterialTheme.typography.bodySmall) }
```

- `aviso: String?` es una propiedad de `AcogidaUiState`. Empieza en `null`.

**Afirmación:** mientras `aviso` vale `null`, en ese sitio de la pantalla no se dibuja ningún texto.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 37. Centro de acogida · La barra de carga

En `AcogidaViewModel.kt`, dentro de `cargarAnimales()`:

```kotlin
_uiState.update { it.copy(cargando = true, aviso = null) }
viewModelScope.launch {
    try {
        val lista = Red.servicio.animales()
        _uiState.update { it.copy(animales = lista, aviso = "Lista actualizada: ${lista.size} animales") }
    } catch (e: Exception) {
        _uiState.update { it.copy(aviso = "No se ha podido actualizar la lista: se muestran los animales guardados en la app") }
    } finally {
        _uiState.update { it.copy(cargando = false) }
    }
}
```

- La barra que se mueve, `LinearProgressIndicator`, se dibuja mientras `cargando: Boolean` vale `true`.

**Afirmación:** sin conexión a Internet, la barra de carga se queda moviéndose y no desaparece.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 38. Centro de acogida · Volver a la lista

En `AcogidaApp.kt`, al terminar una solicitud:

```kotlin
onTerminar = { navController.popBackStack("lista", inclusive = false) }
```

- Para llegar al formulario se ha pasado por la lista, el detalle del animal y el formulario, en ese orden.
- `inclusive = false` quiere decir que la pantalla `"lista"` no se quita.

**Afirmación:** al terminar, se vuelve a la lista, y si después se pulsa el botón Atrás del móvil, no se vuelve al formulario.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 39. Centro de acogida · La imagen de cada animal

En `Animal.kt`:

```kotlin
@Serializable
data class Animal(
    val id: Int,
    val nombre: String,
    val especie: String,
    val edad: Int,
    @Transient @DrawableRes val imagen: Int = R.drawable.ic_launcher_foreground,
    val urgente: Boolean,
    val descripcion: String = ""
)
```

- El archivo `animales.json` de Internet trae `id`, `nombre`, `especie`, `edad`, `urgente` y `descripcion`, pero no `imagen`.

**Afirmación:** como el JSON no trae `imagen`, los animales de Internet no se pueden leer y se ejecuta el `catch` de `cargarAnimales()`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 40. Centro de acogida · El permiso de ubicación

En `PantallaLista.kt`, el botón de la distancia al centro pide a la vez el permiso de ubicación precisa y el de ubicación aproximada:

```kotlin
val pedirPermiso = rememberLauncherForActivityResult(
    ActivityResultContracts.RequestMultiplePermissions()
) { respuesta ->
    if (respuesta.values.any { it }) calcular()
    else texto = "Sin permiso de ubicación no se puede calcular la distancia."
}
```

- `respuesta` es un `Map<String, Boolean>`: cada permiso, con `true` si se ha dado y `false` si no.
- `calcular()` busca la ubicación y escribe la distancia.

**Afirmación:** si la persona da solo el permiso de ubicación aproximada, la distancia se calcula igual.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 41. Centro de acogida · Las piezas de Room

Une cada anotación de Room del proyecto con lo que hace.

| | Anotación | | Qué hace |
|---|---|---|---|
| 1 | `@Entity(tableName = "solicitudes")` | a | Guarda un objeto como una fila nueva, sin escribir el SQL |
| 2 | `@PrimaryKey(autoGenerate = true)` | b | Convierte la clase en una tabla de la base de datos |
| 3 | `@Query("SELECT * FROM solicitudes ORDER BY fecha DESC")` | c | Borra la tabla al cerrar la app |
| 4 | `@Insert` | d | Hace que el número que distingue cada fila lo ponga Room |
| | | e | Lee las filas con una consulta SQL escrita a mano |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

### 42. Centro de acogida · El orden de «Mis solicitudes»

En `Solicitud.kt`, la fecha se pone sola al crear cada solicitud:

```kotlin
val fecha: Long = System.currentTimeMillis()
```

Y en `SolicitudDao.kt`:

```kotlin
@Query("SELECT * FROM solicitudes ORDER BY fecha DESC")
fun todas(): Flow<List<Solicitud>>
```

- `System.currentTimeMillis()` da el momento actual, en milisegundos: cuanto más tarde, mayor es el número.

**Afirmación:** en «Mis solicitudes», la primera de la lista es la solicitud más antigua.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 43. Centro de acogida · Metros y kilómetros

En `Ubicacion.kt`:

```kotlin
fun distanciaAlCentroKm(ubicacion: Location): Float {
    val resultado = FloatArray(1)
    Location.distanceBetween(
        ubicacion.latitude, ubicacion.longitude, CENTRO_LATITUD, CENTRO_LONGITUD, resultado
    )
    return resultado[0] / 1000f
}
```

- `Location.distanceBetween` calcula la distancia entre los dos puntos, **en metros**, y la deja en `resultado[0]`.

**Afirmación:** si el móvil está a 2500 metros del centro, `distanciaAlCentroKm` devuelve `2.5`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 44. Centro de acogida · Sin GPS ni red

En `Ubicacion.kt`, `obtenerUbicacion(context: Context): Location?` devuelve `null` cuando la ubicación del dispositivo está desactivada. En `PantallaLista.kt`:

```kotlin
val ubicacion = obtenerUbicacion(context)
texto = if (ubicacion == null) {
    "No se ha podido saber dónde estás: activa la ubicación del dispositivo."
} else {
    "Estás a %.1f km del centro.".format(distanciaAlCentroKm(ubicacion))
}
```

**Afirmación:** con la ubicación del dispositivo desactivada, al pulsar el botón de la distancia la app se cierra con un error.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

## Más preguntas · Hola Flutter

### 45. Hola Flutter · Las órdenes de flutter

Une cada orden de la terminal con lo que hace.

| | Orden | | Qué hace |
|---|---|---|---|
| 1 | `flutter build apk` | a | Revisa el equipo y dice qué falta para usar Flutter |
| 2 | `flutter devices` | b | Crea un proyecto nuevo, solo para Android |
| 3 | `flutter doctor` | c | Genera el instalable de la app para Android |
| 4 | `flutter create --platforms android hola_flutter` | d | Cambia el número del contador |
| | | e | Muestra los dispositivos donde se puede ejecutar la app |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

### 46. Hola Flutter · Las carpetas del proyecto

`flutter create` genera, entre otras, estas carpetas y archivos:

- `lib`, con `main.dart`;
- `pubspec.yaml`;
- `android`;
- `build`.

**Afirmación:** el código de la app está en `lib/main.dart`, y la carpeta `build` no hace falta llevarla a otro ordenador, porque se vuelve a generar al compilar.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 47. Hola Flutter · Con o sin estado

En `lib/main.dart`:

```dart
class MyApp extends StatelessWidget { … }

class MyHomePage extends StatefulWidget { … }

class _MyHomePageState extends State<MyHomePage> {
  int _counter = 0;
  …
}
```

**Afirmación:** `MyApp` es la que guarda el número del contador.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 48. Hola Flutter · Los dos textos

En `lib/main.dart`, el contenido de la pantalla:

```dart
body: Center(
  child: Column(
    mainAxisAlignment: .center,
    children: [
      const Text('You have pushed the button this many times:'),
      Text('$_counter', style: Theme.of(context).textTheme.headlineMedium),
    ],
  ),
),
```

**Afirmación:** los dos `Text` salen en la misma línea, uno al lado del otro.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 49. Hola Flutter · El const de los Text

En el mismo trozo de la pregunta 48 hay dos `Text`:

```dart
const Text('You have pushed the button this many times:'),
Text('$_counter', style: Theme.of(context).textTheme.headlineMedium),
```

**Afirmación:** el primer `Text` lleva `const` porque su texto no cambia nunca, y el segundo no lo lleva porque muestra `_counter`, que cambia.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 50. Hola Flutter · El número en un texto

En `lib/main.dart`:

```dart
Text('$_counter', style: Theme.of(context).textTheme.headlineMedium),
```

- `_counter` es un `int`.

**Afirmación:** `'$_counter'` mete el valor del número dentro del texto: con `_counter` valiendo 3, en la pantalla sale 3.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 51. Hola Flutter · Las palabras de Flutter

Une cada palabra con lo que es.

| | Palabra | | Qué es |
|---|---|---|---|
| 1 | Widget | a | El método que devuelve el árbol de widgets con el que se dibuja |
| 2 | `StatefulWidget` | b | Las librerías que usa el proyecto |
| 3 | `build` | c | Cada pieza de la interfaz: un texto, un botón, una columna, la pantalla entera |
| 4 | *Hot restart* | d | Vuelve a arrancar la app con el código nuevo y pierde el estado |
| | | e | Un widget con datos que cambian, que guarda en una clase aparte, `State` |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

### 52. Hola Flutter · Volver a arrancar

Con el contador en marcha en el emulador, se pulsa **+** cuatro veces: el número está en **4**. Después, se hace el *hot restart*, con la flecha circular verde de la barra de depuración de VS Code.

**Afirmación:** después del *hot restart*, el número sigue en 4.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 53. Hola Flutter · El color de la app

En `lib/main.dart`, dentro de `MaterialApp`:

```dart
theme: ThemeData(
  colorScheme: .fromSeed(seedColor: Colors.deepPurple),
),
```

Con el número del contador en **4**, se cambia `Colors.deepPurple` por `Colors.green`, se guarda con **Ctrl + S** y se hace el *hot reload*.

**Afirmación:** los colores de toda la app pasan a tonos verdes, y el número sigue en 4.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 54. Hola Flutter · La app en el navegador

El proyecto se creó solo para Android, con `flutter create --platforms android hola_flutter`. Para abrirlo en Chrome, en la carpeta del proyecto se ejecuta:

```powershell
flutter create --platforms web .
flutter run -d chrome
```

**Afirmación:** para que el contador funcione en Chrome, además de esas dos órdenes hay que cambiar el código de `lib/main.dart`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 55. Hola Flutter · El título de la pestaña

En `lib/main.dart`:

```dart
return MaterialApp(
  title: 'Flutter Demo',
  …
  home: const MyHomePage(title: 'Flutter Demo Home Page'),
);
```

**Afirmación:** al abrir la app en Chrome, en la pestaña del navegador pone «Flutter Demo Home Page».

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 56. Hola Flutter · El título de la barra

En `lib/main.dart`:

```dart
class MyHomePage extends StatefulWidget {
  const MyHomePage({super.key, required this.title});
  final String title;
  …
}
```

Y en `_MyHomePageState`, dentro de `build`:

```dart
appBar: AppBar(
  title: Text(widget.title),
),
```

**Afirmación:** `_MyHomePageState` escribe `widget.title` porque el título no es una propiedad suya, sino de `MyHomePage`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 57. Hola Flutter · La versión final para la web

`flutter build web` genera en `build\web` la versión final de la app para la web: `index.html`, `main.dart.js` y otros archivos.

**Afirmación:** si se abre `build\web\index.html` con doble clic, el navegador muestra la página en blanco; para verla, hace falta un servidor, como el que arranca `python -m http.server 8000` en esa carpeta.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 58. Hola Flutter · Android y la web

El mismo `lib/main.dart` se ejecuta en el emulador de Android, con **Run**, y en Chrome, con `flutter run -d chrome`.

**Afirmación:** para Android, Dart se compila a código nativo del procesador del móvil, y para la web, a JavaScript, que es lo que entiende el navegador.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

## Más preguntas · ValoraDart

### 59. ValoraDart · Los tipos

Une cada tipo de ValoraDart con lo que guarda.

| | Tipo | | Qué guarda |
|---|---|---|---|
| 1 | `Future<List<Valoracion>?>` | a | Las valoraciones de una evaluación |
| 2 | `Map<int, int>` | b | Lo que devuelve la descarga: llegará más adelante, y puede no haber lista |
| 3 | `double?` | c | Cuántas veces se ha dado cada nota |
| 4 | `List<Valoracion>` | d | El nombre de quien hace cada valoración |
| | | e | La media, que puede faltar si no hay valoraciones |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

### 60. ValoraDart · Del JSON al objeto

En `lib/valoracion.dart`, en la clase `Valoracion`:

```dart
Valoracion({required this.id, required this.nota});

Valoracion.fromJson(Map<String, dynamic> json)
    : id = json['id'] as int,
      nota = json['nota'] as int;
```

**Afirmación:** `Valoracion.fromJson({'id': 1, 'nota': 4})` crea la misma valoración que `Valoracion(id: 1, nota: 4)`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 61. ValoraDart · Escribir una valoración

En `lib/valoracion.dart`, en la clase `Valoracion`:

```dart
@override
String toString() => 'Valoración $id: $nota';
```

**Afirmación:** sin este `toString`, `print(valoracion)` escribiría igual `Valoración 1: 4`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 62. ValoraDart · Las estrellas

En `lib/valoracion.dart`:

```dart
String estrellas(double media) {
  final llenas = media.round();
  return '*' * llenas + '-' * (5 - llenas);
}
```

- `round()` redondea al entero más cercano.
- En Dart, un texto por un número lo repite: `'*' * 3` es `'***'`.

**Afirmación:** `estrellas(3.8)` devuelve `'****-'`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 63. ValoraDart · Sin conexión

En `bin/valora_dart.dart`:

```dart
for (var numero = 1; numero <= 3; numero++) {
  try {
    final valoraciones = await descargar(numero);
    …
  } catch (e) {
    print('\nEvaluación $numero: no se ha podido descargar ($e)');
  }
}
```

- Sin conexión, `http.get` lanza una excepción.

**Afirmación:** sin conexión, el programa escribe «no se ha podido descargar» para cada evaluación, y no se cierra.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 64. ValoraDart · El paquete http

En `lib/servicio_valora.dart`:

```dart
import 'dart:convert';

import 'package:http/http.dart' as http;
```

**Afirmación:** `http` viene con Dart, como `dart:convert`: no hace falta añadirlo al proyecto.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 65. ValoraDart · Una evaluación sin valoraciones

En `lib/valoracion.dart`, en la clase `Evaluacion`:

```dart
int get total => valoraciones.length;

double? get media {
  if (valoraciones.isEmpty) {
    return null;
  }
  final suma = valoraciones.map((v) => v.nota).reduce((a, b) => a + b);
  return suma / total;
}
```

- `valoraciones` es una `List<Valoracion>`.

**Afirmación:** con una evaluación que tiene la lista de valoraciones vacía, `media` da un error al dividir entre 0.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 66. ValoraDart · La línea de la media

En `bin/valora_dart.dart`, en la función `mostrar`:

```dart
final media = evaluacion.media;
final textoMedia = media == null ? '-' : media.toStringAsFixed(1);
final textoEstrellas = media == null ? '' : estrellas(media);
print('  Media: $textoMedia  $textoEstrellas');
```

- `media` es un `double?`.

**Afirmación:** con una evaluación sin valoraciones, la línea de la media sale con una raya, `-`, y sin estrellas.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 67. ValoraDart · Crear una evaluación

En `lib/valoracion.dart`:

```dart
class Evaluacion {
  final int numero;
  final List<Valoracion> valoraciones;
  Evaluacion(this.numero, this.valoraciones);
  …
}
```

- `valoraciones` es una `List<Valoracion>` ya descargada.

**Afirmación:** `Evaluacion(1, valoraciones)` crea la evaluación nº 1 con esas valoraciones.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 68. ValoraDart · Un error del servidor

En `lib/servicio_valora.dart`, en `descargar`:

```dart
if (respuesta.statusCode == 404) {
  return null;
}
if (respuesta.statusCode != 200) {
  throw Exception('error del servidor (${respuesta.statusCode})');
}
```

Y en `bin/valora_dart.dart`, para cada evaluación:

```dart
try {
  final valoraciones = await descargar(numero);
  if (valoraciones == null) {
    print('\nEvaluación $numero: sin archivo (404)');
  } else {
    mostrar(Evaluacion(numero, valoraciones));
  }
} catch (e) {
  print('\nEvaluación $numero: no se ha podido descargar ($e)');
}
```

**Afirmación:** si el servidor responde con el código 500 al pedir la evaluación 2, sale «Evaluación 2: sin archivo (404)».

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 69. ValoraDart · De la lista de mapas a la lista de valoraciones

En `lib/servicio_valora.dart`, al final de `descargar`, que devuelve un `Future<List<Valoracion>?>`:

```dart
final lista = jsonDecode(respuesta.body) as List;
return lista
    .map((elemento) => Valoracion.fromJson(elemento as Map<String, dynamic>))
    .toList();
```

**Afirmación:** sin el `.toList()` del final, el código compilaría igual, porque `map` ya da una `List<Valoracion>`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 70. ValoraDart · Las barras del recuento

En `bin/valora_dart.dart`, en la función `mostrar`:

```dart
evaluacion.recuento.forEach((nota, veces) {
  final barra = '#' * veces;
  print('  $nota | ${barra.padRight(evaluacion.total)} $veces');
});
```

- `recuento` es un `Map<int, int>`: cada nota, con las veces que se ha dado.
- `total` es un `int`: el nº de valoraciones de la evaluación.

**Afirmación:** `padRight(evaluacion.total)` añade espacios a la derecha de cada barra hasta que todas tienen la misma longitud, y así los números del final salen en columna.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐

### 71. ValoraDart · Las palabras de Dart

Une cada palabra del código de ValoraDart con lo que hace.

| | Palabra | | Qué hace |
|---|---|---|---|
| 1 | `async`, en `Future<void> main() async` | a | Hace que un argumento con nombre sea obligatorio |
| 2 | `final`, en `final suma = …` | b | Indica que el valor puede ser `null` |
| 3 | `required`, en `{required this.id, required this.nota}` | c | Repite un texto tantas veces como se diga |
| 4 | `?`, en `double?` | d | Permite usar `await` dentro, y hace que la función devuelva un `Future` |
| | | e | Crea una variable que se asigna una sola vez |

1 → ☐ &nbsp;&nbsp;&nbsp; 2 → ☐ &nbsp;&nbsp;&nbsp; 3 → ☐ &nbsp;&nbsp;&nbsp; 4 → ☐

### 72. ValoraDart · Una descarga detrás de otra

En `bin/valora_dart.dart`:

```dart
Future<void> main() async {
  for (var numero = 1; numero <= 3; numero++) {
    try {
      final valoraciones = await descargar(numero);
      …
    } catch (e) {
      …
    }
  }
}
```

- `descargar(int evaluacion)` es `async` y devuelve un `Future<List<Valoracion>?>`.

**Afirmación:** como `main` es `async`, las tres evaluaciones se descargan a la vez.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☐
