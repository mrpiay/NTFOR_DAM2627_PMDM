# PMDM · Preguntas de práctica de la 1ª evaluación

Sesenta y seis preguntas para practicar, con la respuesta correcta marcada y una explicación de cada una. Al final de cada explicación, entre paréntesis, dónde repasarlo. Tienen las mismas reglas que el examen y no tienen duración; el [simulacro](simulacro-P2-PMDM.md) tiene el tamaño del examen.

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

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **a** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **b**

*Por qué:* Las carpetas con sufijo son **recursos alternativos**: hay varias versiones del mismo recurso y Android elige sola la que corresponde al dispositivo, sin que el código haga nada. `values-es` tiene los textos en español; `values-night`, los colores del modo oscuro; `drawable-xxhdpi`, las imágenes para pantallas de mucha densidad. Los iconos de la app van en `mipmap`. La e no tiene pareja: los permisos se declaran en el **manifiesto** (`AndroidManifest.xml`), que no es una carpeta de recursos. *(Apuntes de la UD1, apartados 5 y 7.)*

**2.** Los textos se dan en sp (*scale-independent pixels*) y no en dp (*density-independent pixels*) porque los sp, además de medir lo mismo a la vista en cualquier pantalla, crecen o encogen con el tamaño de letra que la persona elige en los ajustes del móvil.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Las pantallas tienen densidades distintas (píxeles por pulgada), y un tamaño en píxeles se vería grande en una y diminuto en otra. Los **dp** miden lo mismo a la vista en cualquier pantalla: Android los convierte en más o menos píxeles según la densidad. Los **sp** hacen lo mismo y, además, crecen o encogen con el tamaño de letra que la persona elige en los ajustes, por accesibilidad. Por eso los tamaños van en dp y los textos en sp. *(Apuntes de la UD1, apartado 7.)*

**3.** Al girar el móvil, la actividad pasa por `onPause` y `onStop`, pero no se destruye: después vuelve directamente a `onStart` y `onResume`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Al girar, la pantalla se vuelve a crear: la actividad **se destruye** y se crea otra. En Logcat, con el filtro `tag:Ciclo`, sale `onPause`, `onStop`, `onDestroy` y otra vez `onCreate`, `onStart`, `onResume`. Lo que se confunde es pensar que la actividad solo se pausa: si fuera así, el interruptor guardado con `remember` no se perdería. Se pierde porque vive dentro de la actividad destruida; el ViewModel, en cambio, sobrevive al giro. *(Apuntes de la UD1, apartado 6; proyecto, paso 4.)*

**4.** Como un móvil tiene menos memoria que un ordenador, el sistema puede cerrar una app que está en segundo plano para liberar memoria.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Un móvil tiene menos memoria y procesador que un ordenador, y el sistema puede cerrar las apps que no están a la vista para liberar memoria. Las demás limitaciones: la **batería** (evitar trabajo innecesario en segundo plano), la **pantalla** pequeña y de muchos tamaños, la **red**, que puede ser lenta, cara o no estar, la **interacción** con el dedo y con interrupciones, y la **fragmentación**, con miles de modelos y versiones de Android a la vez. *(Apuntes de la UD1, apartado 1.)*

### Entorno, modificar una app y emuladores

**5.** Las bibliotecas de Compose (`ui`, `material3`, los iconos) se escriben sin versión en `app/build.gradle.kts` porque la versión la pone el Compose BOM (*Bill of Materials*, lista de materiales): `platform(libs.androidx.compose.bom)`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El **BOM** es una lista de versiones de las bibliotecas de Compose que funcionan bien juntas. Se escribe una vez, `implementation(platform(libs.androidx.compose.bom))`, y las bibliotecas de Compose se escriben sin versión: la toman del BOM. Así no hay que ajustarlas una a una ni se mezclan versiones incompatibles. Las bibliotecas que no son de Compose, como Navigation, Room o Retrofit, sí llevan su versión en `libs.versions.toml`. *(Apuntes de la UD1, apartado 4; cuestionario C1, pregunta 2.)*

**6.** Une cada archivo o herramienta con lo que hace.

| | Archivo o herramienta | | Qué hace |
|---|---|---|---|
| 1 | `gradle/libs.versions.toml` | a | Lee los archivos de Gradle, descarga las dependencias que faltan y prepara el proyecto con ellas |
| 2 | `app/build.gradle.kts` | b | Da un nombre a cada biblioteca y a su versión: es el catálogo de versiones |
| 3 | *Sync Now* | c | Crea los emuladores (AVD, *Android Virtual Device*) |
| 4 | *Device Manager* | d | Dice qué bibliotecas usa la app, en `dependencies { }` |
| | | e | Muestra los mensajes que escribe la app mientras funciona |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **d** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **c**

*Por qué:* Gradle construye la app y descarga las bibliotecas. En `gradle/libs.versions.toml` se da un nombre a cada biblioteca y a su versión (`[versions]` y `[libraries]`); en `app/build.gradle.kts` se dice cuáles usa la app, con esos nombres: `implementation(libs.androidx.navigation.compose)`. Después de cambiarlos, *Sync Now* descarga lo que falta; sin él, las clases nuevas salen en rojo. Los emuladores se crean en el *Device Manager*. La e es **Logcat**. *(Apuntes de la UD1, apartado 4; cuestionario C1, pregunta 1.)*

**7.** En `MainActivity`, con `private val TAG = "Ciclo"`, el filtro `tag:Ciclo` de Logcat muestra solo los errores de la app (`FATAL EXCEPTION`).

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `Log.d(TAG, "onStart")` escribe un mensaje de **depuración** con la etiqueta `TAG`, que en `MainActivity` vale `"Ciclo"`. El filtro `tag:Ciclo` deja ver solo los mensajes con esa etiqueta, sean del nivel que sean, entre los muchos que escribe el sistema. Lo que se confunde es la **etiqueta** (para filtrar) con el **nivel** (`d`, `e`…): el filtro no deja solo los errores, sino todo lo escrito con esa etiqueta. *(Apuntes de la UD1, apartado 4; cuestionario C1, pregunta 4.)*

### Tecnologías de desarrollo: nativas y multiplataforma (Flutter)

**8.** En Flutter, la interfaz la dibuja el propio motor de Flutter, y no los controles de Android o de iOS. Por eso una app se ve igual en todos los sistemas.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Flutter no usa los controles de Android ni los de iOS: dibuja los suyos con su propio motor gráfico. Por eso la app se ve igual en todos los sistemas. Lo contrario es React Native, que usa los controles nativos de cada sistema. Y en Android nativo, con Compose, quien dibuja es Android. *(Apuntes de la semana del 16 al 20, UD1 multiplataforma, apartados 1 y 2; guía de Hola Flutter, apartado 1.)*

**9.** Une cada pieza de una app de Flutter con lo que hace lo mismo en Android nativo.

| | Flutter | | Android nativo |
|---|---|---|---|
| 1 | `Navigator.pushNamed(context, '/nota')` | a | `Modifier.clickable` |
| 2 | `ListView.builder` con `ListTile` | b | `navigate("nota/5")`, de Navigation Compose |
| 3 | `pubspec.yaml`, con paquetes de pub.dev | c | `LazyColumn` con `items` |
| 4 | `InkWell(onTap: …)` | d | Gradle y `libs.versions.toml` |
| | | e | Room |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* Son las mismas ideas con otros nombres. `Navigator.pushNamed` pone encima de la pila la pantalla de esa ruta, como `navigate` en Navigation Compose, y `Navigator.pop` vuelve, como `popBackStack()`. `ListView.builder` crea cada fila cuando hace falta, como `LazyColumn`. Las librerías se apuntan en `pubspec.yaml`, desde pub.dev, como en Gradle con `libs.versions.toml`. `InkWell(onTap: …)` hace que algo responda al toque, como `Modifier.clickable`. La e no tiene pareja: ValoraFlutter no guarda nada en el móvil (haría falta un paquete como `sqflite`), y sin conexión avisa. *(Guía de ValoraFlutter, apartado 7.)*

**10.** Este código de Dart escribe `3` y `3`, como en Kotlin.

```dart
print(7 / 2);
print(7 ~/ 2);
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* En Dart, `/` **siempre** da un `double`, aunque los dos números sean enteros: `7 / 2` es `3.5`. La división entera tiene su propio operador, `~/`: `7 ~/ 2` es `3`. En Kotlin y en Java es al revés: dos enteros dan una división entera, y `7 / 2` es `3`; para tener decimales hace falta `7.0 / 2` o `7.toDouble() / 2`. Por eso ValoraDart calcula la media con `suma / total`, sin convertir nada. *(kotlin-dart-java.md, apartado 1.)*

**11.** Con el *hot reload*, al guardar un cambio en el código, la app vuelve a empezar y el contador vuelve a 0.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Hay dos formas de ver un cambio sin compilar de nuevo. El *hot reload* (tecla `r`) aplica el cambio a la app en marcha **sin perder el estado**: si el contador estaba en 4, sigue en 4. El *hot restart* (tecla `R`) vuelve a arrancar la app con el código nuevo y **pierde el estado**: el contador vuelve a 0. La pregunta describe el *hot restart*. *(Guía de Hola Flutter, apartado 5 y paso 7.)*

**12.** En una pantalla de Flutter que descarga datos de internet, la descarga empieza en `initState`, y no en `build`, porque `initState` se ejecuta una sola vez y `build`, cada vez que hay que redibujar la pantalla.

```dart
@override
void initState() {
  super.initState();
  _carga = cargarEvaluaciones();
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* En un `StatefulWidget`, `initState` se ejecuta **una sola vez**, al crear el estado, y `build`, cada vez que hay que dibujar el widget (al girar, al cambiar de pestaña, tras un `setState`…). Si la descarga se creara en `build`, empezaría otra en cada redibujado. Por eso el `Future` se guarda en el estado (`_carga`) y el `FutureBuilder` lo espera. El botón de recargar hace `setState(() { _carga = cargarEvaluaciones(); })`: cambia el estado, se vuelve a ejecutar `build` y el `FutureBuilder` espera la descarga nueva. *(Guía de ValoraFlutter, apartados 2.2 y 2.5, y paso 6.)*

## UD2 · Desarrollo de aplicaciones móviles e interfaces de usuario

### Kotlin y Compose: estructura de clases e interfaz

**13.** `Animal` es una `data class` con los datos `id`, `nombre`, `especie`, `edad`, `imagen` y `urgente`. Este código escribe `4 y 4` en Logcat: `copy` cambia también el animal original.

```kotlin
val toby = Animal(1, "Toby", "Perro", 3, R.drawable.ic_launcher_foreground, urgente = true)
val copia = toby.copy(edad = 4)
Log.d("Pregunta", "${toby.edad} y ${copia.edad}")
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `toby.copy(edad = 4)` crea **otro** `Animal` con los mismos datos y la edad cambiada; `toby` no se toca, porque sus propiedades son `val`. Escribe `3 y 4`. Lo que se suele confundir es pensar que `copy` modifica el original: en el proyecto, por eso el estado se cambia con `_uiState.update { it.copy(…) }`, que crea un estado nuevo en lugar de modificar el que hay. *(Apuntes de la UD2, apartado 1; cuestionario C1, pregunta 9.)*

**14.** `Animal` es una `data class` con los datos `id`, `nombre`, `especie`, `edad`, `imagen` y `urgente`. Este código escribe `Iguales: true, false`.

```kotlin
val toby = Animal(1, "Toby", "Perro", 3, R.drawable.ic_launcher_foreground, urgente = true)
val copia = toby.copy(edad = 4)
Log.d("Pregunta", "Iguales: ${toby == toby.copy()}, ${toby == copia}")
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* En una `data class`, `==` compara los **datos**, no si es el mismo objeto. `toby.copy()` sin argumentos tiene todos los datos iguales, así que `toby == toby.copy()` es `true`. `copia` tiene la edad 4, y `toby == copia` es `false`. Si `copia` se creara con `copy(edad = 3)`, sería igual a `toby` y saldría `true, true`. *(Apuntes de la UD2, apartado 1; cuestionario C1, pregunta 9.)*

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

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `find { it.id == 7 }` busca el primer animal con id 7. Como no hay ninguno, devuelve `null`, y por eso `buscado` es `Animal?`. Con `null`, la llamada segura `?.nombre` da `null` en lugar de fallar, y el operador Elvis `?:` da el valor de la derecha, `"Desconocido"`. Con `find { it.id == 2 }` encontraría a Nube y escribiría `id 2: Nube`: el `?:` solo actúa si lo de la izquierda es `null`. *(Apuntes de la UD2, apartado 1; cuestionario C1, pregunta 10.)*

**16.** Con la lista de la pregunta 15, `animales.filter { it.urgente }` devuelve el primer animal urgente, Toby, de tipo `Animal?`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `filter` y `find` se confunden mucho. `filter { it.urgente }` devuelve una **lista** con **todos** los que cumplen la condición, de tipo `List<Animal>`: aquí, Toby y Coco. Si no cumple ninguno, da una lista vacía, no `null`. `find` devuelve **el primero** que la cumple, o `null` si no hay ninguno, de tipo `Animal?`. *(Apuntes de la UD2, apartado 1, tabla «Compara».)*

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `estado.copy(soloUrgentes = true)` solo cambia el filtro: la lista `animales` sigue con Toby y Nube, así que `urgente.animales.size` es 2. `animalesVisibles` no se guarda: es una propiedad calculada (`get()`) que, cada vez que se lee, filtra `animales` según `soloUrgentes` y el texto de búsqueda; con el filtro activado, solo queda Toby. Escribe `2 y 1`. Filtrar no borra animales: al desactivar el interruptor vuelven a verse todos. *(Cuestionario C1, pregunta 13; `UiState.kt`.)*

**18.** Un ViewModel tiene dos variables para el estado de la lista. Así solo el ViewModel puede cambiar el estado, y las pantallas leen `uiState`, de solo lectura, con `collectAsState()`.

```kotlin
private val _uiState = MutableStateFlow(UiState())
val uiState: StateFlow<UiState> = _uiState.asStateFlow()
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `_uiState` es un `MutableStateFlow`: se puede cambiar, pero es **privado**, y solo el ViewModel lo toca, con `_uiState.update { it.copy(…) }`. `uiState` es la misma información como `StateFlow` **público y de solo lectura** (`asStateFlow()`). `MiApp` lo lee con `collectAsState()` y Compose recompone cada vez que cambia. Así ninguna pantalla puede cambiar el estado por su cuenta: tiene que pedírselo al ViewModel con una función. *(Apuntes de la UD2, apartado 4; cuestionario C1, pregunta 12.)*

**19.** Une cada forma de guardar un dato con lo que aguanta.

| | Dónde se guarda | | Qué aguanta |
|---|---|---|---|
| 1 | `remember` | a | Sigue ahí al cerrar y volver a abrir la app |
| 2 | `rememberSaveable` | b | Sobrevive a la recomposición, pero se pierde al girar el móvil |
| 3 | ViewModel | c | Sobrevive también al giro: es el estado de un composable que no debe perderse |
| 4 | Room | d | Sobrevive al giro y guarda el estado de la pantalla y su lógica, pero se pierde al cerrar la app |
| | | e | No es observable: cambiarlo no actualiza la pantalla |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* Cada forma aguanta más que la anterior. `remember` conserva el valor entre recomposiciones, pero vive dentro de la actividad y se pierde al girar. `rememberSaveable` lo conserva también al girar. El **ViewModel** sobrevive al giro y guarda el estado de la pantalla y su lógica, pero está en memoria y se pierde al cerrar la app. **Room** lo guarda en un archivo del móvil (`acogida.db`), que sigue ahí al cerrar y volver a abrir la app. Por eso las solicitudes siguen y el interruptor «Adopciones urgentes» no. La e es un `var` normal, sin `mutableStateOf`: no es observable y vuelve a su valor inicial en cada recomposición. *(Apuntes de la UD2, apartado 3; cuestionario C2, pregunta 19.)*

**20.** Con esta firma, `PantallaLista` recibe el ViewModel y el `navController`, y con ellos cambia el filtro y abre el detalle de un animal.

```kotlin
@Composable
fun PantallaLista(
    uiState: UiState,
    onCambiarUrgentes: (Boolean) -> Unit,
    onAnimalClick: (Animal) -> Unit
)
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Es el **flujo unidireccional de datos**: el estado **baja** (del ViewModel a las pantallas) y los eventos **suben** (las pantallas avisan con lambdas). `PantallaLista` recibe `uiState` y lambdas como `onCambiarUrgentes` y `onAnimalClick`; no conoce el ViewModel ni el `navController`. Es `MiApp` quien conecta cada lambda: `onCambiarUrgentes = viewModel::cambiarSoloUrgentes` y `onAnimalClick = { animal -> navController.navigate("detalle/${animal.id}") }`. Así la pantalla se puede previsualizar y probar por separado, pasándole un estado cualquiera. *(Apuntes de la UD2, apartado 4; cuestionario C1, pregunta 14.)*

**21.** Desde la lista, cuya ruta es `lista`, se abre el detalle de un animal y, desde el detalle, el formulario de solicitud. En la pila de navegación están la lista, el detalle y la solicitud. Con `popBackStack("lista", inclusive = false)` se quitan las pantallas que hay encima de la lista y se vuelve a ella.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El `NavController` guarda las pantallas en una **pila**: abajo la lista, encima el detalle de Nube y arriba la solicitud. `popBackStack("lista", inclusive = false)` quita todas las que hay encima de la lista y deja la lista, porque `inclusive = false` quiere decir «sin incluirla». Es lo que hace el botón «Volver a la lista». En cambio, `popBackStack()` sin argumentos solo quita la de arriba, como la flecha de volver o el botón Atrás: volvería al detalle de Nube. *(Apuntes de la UD2, apartado 5; cuestionario C1, pregunta 16.)*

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* La ruta `"detalle/{animalId}"` recoge el número de, por ejemplo, `"detalle/99"` en el argumento `animalId`, de tipo `Int`, y `getInt("animalId")` lo lee (si no lo hay, `-1`). `buscarAnimal(99)` usa `find`, que devuelve `null` si no hay ningún animal con ese id. Como `PantallaDetalle` recibe un `Animal?`, el compilador obliga a tratar el `null`: muestra «Animal no encontrado» en la barra y «No se ha encontrado el animal.», y la app no se cierra. *(Apuntes de la UD2, apartado 5; cuestionario C1, pregunta 15.)*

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

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `GridCells.Adaptive(minSize = 320.dp)` mete tantas columnas como quepan en el ancho disponible, con al menos 320 dp cada una. Un móvil en vertical tiene unos 400 dp: cabe una. Una tableta tiene más del doble: caben dos o tres, según la orientación. No hace falta ningún `if`, porque la cuadrícula calcula las columnas con el ancho que tiene en cada momento, también al girar. *(Proyecto, paso 8; cuestionario C2, pregunta 2.)*

**24.** En `items(uiState.animalesVisibles, key = { it.id })`, si dos animales tienen el mismo id, la app se cierra.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `key = { it.id }` identifica cada elemento de la lista por su id. Así, cuando la lista cambia (al filtrar o buscar), Compose sabe qué tarjeta es cada una y no las confunde. Por eso las claves tienen que ser **únicas**: si dos animales tienen el mismo id, la app se cierra. `LazyColumn` y `LazyVerticalGrid` solo dibujan lo que se ve. *(Apuntes de la UD2, apartado 2; cuestionario C1, pregunta 11.)*

**25.** En `FormularioUiState`, `esValido` es `true` si el nombre no está vacío, el correo tiene algo, una `@`, algo, un punto y algo, el teléfono tiene exactamente 9 cifras y se aceptan las condiciones. Con este estado del formulario, `form.esValido` vale `true`.

```kotlin
val form = FormularioUiState(
    nombre = "Ana", email = "ana@correo.es",
    telefono = "612345678", aceptaCondiciones = true
)
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `FormularioUiState` calcula cada error con un `get()`: `errorNombre` es `null` si el nombre no está vacío; `errorEmail`, si el correo cumple la expresión regular (algo, una `@`, algo, un punto y algo); `errorTelefono`, si tiene exactamente 9 cifras; `errorCondiciones`, si se aceptan. `esValido` solo es `true` si los cuatro son `null`, y aquí lo son. Con `ana@correo`, sin punto después de la `@`, el correo no sería válido; y sin `aceptaCondiciones = true`, que por defecto es `false`, tampoco. *(Apuntes de la UD2, apartado 6; cuestionario C1, pregunta 17.)*

**26.** En el ViewModel está esta función. Con el formulario vacío, se llama a `cambiarTelefono("612")` y después a `cambiarTelefono("612a")`. Al final, el teléfono del formulario es `612a`.

```kotlin
fun cambiarTelefono(valor: String) {
    // Solo se aceptan cifras y como mucho 9
    if (valor.all { it.isDigit() } && valor.length <= 9) {
        _formulario.update { it.copy(telefono = valor) }
    }
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `cambiarTelefono` **filtra** lo que entra: solo guarda el valor si son todo cifras (`all { it.isDigit() }`) y como mucho 9. `"612"` cumple y se guarda; `"612a"` tiene una letra, el `if` no se cumple y el estado no cambia: sigue en `612`. Tampoco se guardaría `"6123456789"`, de 10 cifras. El `OutlinedTextField` no guarda nada por sí mismo: muestra `value = form.telefono` y avisa con `onValueChange`. Como el estado no cambia, el campo sigue mostrando el teléfono anterior, y por eso no se puede escribir una letra. *(Apuntes de la UD2, apartados 3 y 6; cuestionario C1, preguntas 18 y 19.)*

**27.** En un formulario, `form.intentadoEnviar` empieza en `false` y pasa a `true` al pulsar «Enviar», y `form.errorNombre` vale «Escribe tu nombre» si el nombre está vacío. El campo del nombre muestra `errorNombre` cuando no es `null`. Con este código, el error «Escribe tu nombre» se ve desde que se abre el formulario vacío.

```kotlin
val errorNombre = if (form.intentadoEnviar) form.errorNombre else null
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Los errores están siempre calculados en el estado, pero `PantallaFormulario` solo los muestra si `form.intentadoEnviar` es `true`. Al abrir el formulario vale `false`, así que `errorNombre` es `null` y no se ve nada en rojo. Al pulsar «Enviar», `enviarSolicitud()` pone `intentadoEnviar = true`, la pantalla se recompone y salen los errores junto a cada campo (`isError` y `supportingText`). Es lo que dicen los apuntes: los errores se muestran **después** de intentar enviar. *(Apuntes de la UD2, apartado 6; cuestionario C1, pregunta 20.)*

**28.** Una app crea un solo ViewModel fuera del `NavHost`, y en él guarda también el formulario de solicitud. Antes de abrir el formulario se llama a `viewModel.reiniciarFormulario()` porque el ViewModel es el mismo para toda la app: sin ello, al abrir el formulario de otro animal saldrían los datos del anterior.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El ViewModel se crea en `MiApp`, fuera del `NavHost`, así que todas las pantallas comparten el mismo, y con él el mismo `formulario`. Si no se reiniciara, al abrir el formulario de otro animal saldrían los datos escritos antes, e incluso la confirmación «Solicitud enviada». Por eso `onSolicitar` llama a `viewModel.reiniciarFormulario()` antes de `navigate("solicitud/$id")`. *(Apuntes de la UD2, apartado 5; cuestionario C1, pregunta 20.)*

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

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `@Preview` dibuja un composable en Android Studio sin ejecutar la app. `widthDp = 840` le dice que la pantalla tiene 840 dp de ancho, el de una tableta: con columnas de al menos 320 dp caben dos, y se ve la cuadrícula. Con `widthDp = 400`, el de un móvil, solo cabría una. Para verla, la vista *Split*. *(Proyecto, paso 8; cuestionario C2, pregunta 1.)*

**30.** Si al probar la app en el emulador aparece `FATAL EXCEPTION` en Logcat, la app se ha cerrado, y la primera línea del error dice por qué.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Logcat muestra los mensajes de la app mientras funciona y sus errores. `FATAL EXCEPTION` quiere decir que la app se ha cerrado, y la primera línea del error dice por qué; más abajo sale la línea del código donde ocurrió. Es lo primero que se mira cuando la app se cierra sola en una prueba. *(Apuntes de la UD2, apartado 7, y de la UD4, apartado 6.)*

**31.** Para probar la app basta con un emulador de móvil y datos correctos: el giro, la tableta y el formulario con datos erróneos no hace falta probarlos.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Se prueban las **tareas reales**, como las usaría una persona: navegar, rellenar el formulario con datos **buenos y malos**, **girar** el móvil y volver atrás. Y en **varios tamaños**, móvil y tableta, y con el teclado en pantalla. Con un solo emulador y datos correctos no se ven los fallos más habituales, como un estado que se pierde al girar o un error que no aparece. *(Apuntes de la UD2, apartado 7.)*

**32.** `.widthIn(max = 600.dp)` en la columna del detalle hace que, en el móvil, la columna mida 600 dp de ancho.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `widthIn(max = 600.dp)` es un **máximo**, no un tamaño fijo. En el móvil, que tiene menos de 600 dp de ancho, no cambia nada. En la tableta, sin él, los textos y los campos ocuparían todo el ancho, con líneas larguísimas y difíciles de leer. *(Proyecto, paso 8; cuestionario C2, pregunta 4.)*

**33.** Documentar el desarrollo de una app es explicar qué hace cada archivo, cómo se ejecuta y qué se ha probado.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Documentar el desarrollo es explicar qué hace cada archivo, cómo se ejecuta y qué se ha probado. En el proyecto, `DOCUMENTACION.md` tiene partes para quien usa la app y partes para quien la mantiene, y una tabla de pruebas con lo que se probó, cómo, el resultado esperado y el obtenido. *(Apuntes de la UD2, apartado 7, y de la UD4, apartado 6.)*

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

1 → **c** &nbsp;&nbsp;&nbsp; 2 → **a** &nbsp;&nbsp;&nbsp; 3 → **b** &nbsp;&nbsp;&nbsp; 4 → **d**

*Por qué:* Room usa una base de datos **SQLite** dentro del dispositivo, con tres piezas. La **entidad** (`@Entity`) es una tabla: `Solicitud`, y cada solicitud es una fila. El **DAO** (`@Dao`) tiene las operaciones, con anotaciones: `@Insert` y `@Query("SELECT …")`. La **base de datos** (`@Database`) une las entidades y los DAO, y hay **una sola** instancia para toda la app. Room no se escribe a mano: **KSP** lee las anotaciones al compilar y genera el código. La e es **DataStore**. *(Apuntes de la semana del 9 al 13, UD3, apartados 1 y 2; cuestionario C2, preguntas 5 y 7.)*

**35.** Para guardar el último filtro elegido basta con DataStore; para las solicitudes de adopción enviadas se usa Room.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Lo que solo está en memoria (el ViewModel, `remember`) se pierde al cerrar la app. Para que siga ahí: **DataStore**, para unos pocos valores sueltos de clave y valor, sin consultas (el último filtro, el modo oscuro); **Room**, para datos con estructura y muchos registros que se consultan con SQL (las solicitudes); y **archivos**, para fotos y documentos. *(Apuntes de la semana del 9 al 13, UD3, apartado 1, tabla «Compara».)*

**36.** En `Solicitud`, el id lo pone la base de datos al insertar la fila: 1, 2, 3… El `= 0` es solo el valor por defecto, para poder crear una `Solicitud` sin inventarse un id.

```kotlin
@Entity(tableName = "solicitudes")
data class Solicitud(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val animalId: Int,
    …
)
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `autoGenerate = true` hace que sea la **base de datos** quien pone el id al insertar la fila: 1, 2, 3… El `= 0` es el valor por defecto, para poder crear una `Solicitud` sin inventarse un id; Room entiende el 0 como «sin id todavía». Por eso, en el cuestionario, una `Solicitud` recién creada tiene `id: 0`, y las guardadas tienen los ids 1 y 2. Los ids nunca se repiten. *(Cuestionario C2, preguntas 8, 9 y 13.)*

**37.** La pantalla que muestra las solicitudes guardadas, que lee `todas()`, se actualiza sola al guardar una solicitud, sin volver a pedirla, porque `todas()` devuelve un `Flow`. Además, las más recientes salen primero.

```kotlin
@Query("SELECT * FROM solicitudes ORDER BY fecha DESC")
fun todas(): Flow<List<Solicitud>>
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Una consulta de Room que devuelve un `Flow` no da la lista una vez: la vuelve a dar **cada vez que cambia la tabla**. En el ViewModel, `stateIn` la convierte en un `StateFlow` (con `emptyList()` como valor inicial), y la pantalla la lee con `collectAsState()`. Así «Mis solicitudes» se actualiza sola al guardar. `insertar`, en cambio, es `suspend`: hace un trabajo que termina. `ORDER BY fecha DESC` ordena de la fecha más alta a la más baja, las más recientes primero; con `ASC` saldrían primero las más antiguas. *(Apuntes de la semana del 9 al 13, UD3, apartado 2; cuestionario C2, preguntas 10 y 15.)*

### Permisos, tareas en segundo plano y localización

**38.** El permiso `INTERNET` se declara en el manifiesto y, además, se pide a la persona con el diálogo del sistema la primera vez que la app descarga algo.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Todos los permisos se declaran en `AndroidManifest.xml` con `<uses-permission …/>`. Los **normales**, como `INTERNET`, se conceden solos al instalar. Los **peligrosos** (cámara, ubicación, micrófono) se declaran y, además, se piden mientras se usa la app, justo cuando hacen falta, con el diálogo del sistema, y la persona puede concederlos, concederlos solo esta vez o denegarlos. *(Apuntes de la semana del 9 al 13, UD3, apartado 4.)*

**39.** Une cada tarea con lo que se usa para hacerla.

| | Tarea | | Con qué |
|---|---|---|---|
| 1 | Cargar la lista de animales al abrir la pantalla | a | Un servicio de primer plano, con su notificación |
| 2 | Recordar mañana una solicitud pendiente, aunque se cierre la app o se reinicie el móvil | b | Una corrutina (`viewModelScope.launch`) |
| 3 | Una audioguía que sigue sonando con la pantalla apagada | c | WorkManager |
| 4 | Responder cuando se conecta el cargador | d | Un receptor de difusión (`BroadcastReceiver`) |
| | | e | Un `SensorEventListener` |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **a** &nbsp;&nbsp;&nbsp; 4 → **d**

*Por qué:* Cada mecanismo sirve para un caso. La **corrutina** es para lo que tarda mientras se usa la pantalla, y se cancela sola si se sale: cargar la lista. **WorkManager** hace un trabajo que tiene que hacerse aunque se cierre la app o se reinicie el móvil, cuando se cumplan sus condiciones, y lo reintenta si falla: el recordatorio. El **servicio de primer plano** sigue con la app cerrada y una notificación visible: la audioguía, como un reproductor de música. El **receptor de difusión** responde a avisos del sistema, como que se ha conectado el cargador. La e recibe los valores de un sensor. *(Apuntes de la semana del 16 al 20, UD3, apartado 2; cuestionario C3, pregunta 7.)*

**40.** Desde Android 12, aunque la app pida la ubicación precisa, la persona puede dar solo la aproximada, y la app tiene que funcionar igual. Por eso una app que calcula a qué distancia está la persona de un lugar pide a la vez `ACCESS_FINE_LOCATION` y `ACCESS_COARSE_LOCATION`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* La ubicación es un permiso peligroso: revela dónde está la persona. `ACCESS_COARSE_LOCATION` da una ubicación **aproximada** (unos cientos de metros) y `ACCESS_FINE_LOCATION`, una **precisa** (unos metros). Desde Android 12, aunque se pida la precisa, la persona puede dar solo la aproximada, y para calcular la distancia al centro basta con ella. Por eso `DistanciaAlCentro` pide las dos y calcula si se concede cualquiera (`respuesta.values.any { it }`). Si se deniegan las dos, avisa «Sin permiso de ubicación no se puede calcular la distancia.» y lo demás funciona. *(Apuntes de la semana del 16 al 20, UD3, apartado 4; cuestionario C3, pregunta 4.)*

### Conexiones HTTP y sensores

**41.** La función `animales()` de Retrofit es `suspend` y se llama desde `viewModelScope.launch` porque, si la petición HTTP (*HyperText Transfer Protocol*) se hiciera en el hilo principal, Android lanzaría `NetworkOnMainThreadException`.

```kotlin
interface ServicioAnimales {
    @GET("animales.json")
    suspend fun animales(): List<Animal>
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El **hilo principal** dibuja la pantalla y atiende los toques; si se bloquea esperando una respuesta de la red, la app se congela, y Android no lo permite: lanza `NetworkOnMainThreadException`. Por eso la función de Retrofit es `suspend`: se puede pausar mientras espera sin bloquear el hilo. Se llama desde una corrutina, `viewModelScope.launch` en `cargarAnimales()`, que además se cancela sola si el ViewModel desaparece. La dirección completa es la URL (*Uniform Resource Locator*) base del objeto `Retrofit` más la ruta de `@GET`, `animales.json`. *(Apuntes de la semana del 16 al 20, UD3, apartado 1; cuestionario C3, pregunta 1.)*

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Sin conexión, `Red.servicio.animales()` **lanza** una excepción, pero está dentro de un `try`, y el `catch` la **recoge**: escribe el error en Logcat con `Log.e` y pone el aviso «No se ha podido actualizar la lista…». La lista no cambia: sigue con los animales que ya tenía (al abrir la app, los de `DatosAnimales`). Una excepción solo cierra la app si nadie la recoge. *(Apuntes de la semana del 16 al 20, UD3, apartado 1; cuestionario C3, pregunta 1.)*

**43.** En `cargarAnimales()` (pregunta 42), el bloque `finally` solo se ejecuta si la descarga ha ido bien.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* El `finally` se ejecuta **siempre**, haya ido bien o mal, después del `try` o del `catch`. Por eso es ahí donde se pone `cargando = false`: la barra de progreso tiene que desaparecer tanto si llega la lista como si falla. Además, `cargarAnimales()` empieza con `if (_uiState.value.cargando) return`, para no empezar dos descargas a la vez (por ejemplo, al agitar el móvil dos veces). El código es el de la pregunta 42. *(Apuntes de la semana del 16 al 20, UD3, apartado 1; cuestionario C3, pregunta 1.)*

**44.** Si el servidor responde con un 404, Retrofit lanza una `HttpException`, que trae el código en `e.code()`.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Cada problema lanza un tipo de excepción distinto, y se pueden recoger por separado para dar un aviso más preciso: **sin conexión** (modo avión, sin Wi-Fi, servidor que no existe), `IOException`; el servidor **responde con un error** (404, no existe; 500, error del servidor), `HttpException`, de Retrofit, con el código en `e.code()`; la respuesta llega pero **no tiene la forma esperada** (falta un campo, un tipo no coincide), `SerializationException`. El proyecto los recoge todos juntos con `catch (e: Exception)`. *(Apuntes de la semana del 16 al 20, UD3, apartado 1.)*

**45.** Este código falla, porque el JSON (*JavaScript Object Notation*) trae un campo, `chip`, que `Animal` no tiene.

```kotlin
val json = Json { ignoreUnknownKeys = true }
val texto = """{"id": 11, "nombre": "Bimba", "especie": "Perro", "edad": 2, "urgente": true, "chip": "941000123"}"""
val a = json.decodeFromString<Animal>(texto)
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Los nombres de los campos del JSON tienen que coincidir con los de la clase. Con `Json { ignoreUnknownKeys = true }`, los campos que `Animal` no tiene, como `chip`, se **ignoran**, y Bimba se crea bien. La `descripcion` no viene en el JSON y toma su valor por defecto, `""`; la `imagen` es `@Transient`: nunca se lee del JSON y siempre toma su valor por defecto. Sin `ignoreUnknownKeys` (con `Json.decodeFromString` directamente), un campo desconocido hace fallar la conversión con `JsonDecodingException`. *(Proyecto, paso 11.3; cuestionario C3, pregunta 2.)*

**46.** HTTPS es HTTP cifrado con TLS (*Transport Layer Security*). Desde Android 9, las apps no pueden usar HTTP sin cifrar salvo que se configure expresamente.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* HTTPS es HTTP **cifrado** con TLS: nadie puede leer ni cambiar los datos por el camino, y el servidor demuestra quién es con un **certificado** firmado por una autoridad en la que confía Android. Desde Android 9, las apps no pueden usar HTTP sin cifrar salvo que se configure expresamente: siempre HTTPS. La URL base del proyecto empieza por `https://`. *(Apuntes de la semana del 16 al 20, UD3, apartado 1.)*

**47.** En `AlAgitar`, con el móvil quieto, `g` vale unos 9,8.

```kotlin
val (x, y, z) = event.values
val g = sqrt(x * x + y * y + z * z) / SensorManager.GRAVITY_EARTH
if (g > UMBRAL && ahora - ultima > ESPERA_MS) {
    ultima = ahora
    accion()
}
```

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* El acelerómetro da la aceleración en m/s² en los ejes x, y, z. Su módulo, `√(x² + y² + z²)`, vale unos 9,8 en reposo: la gravedad. Pero el código lo **divide** entre `SensorManager.GRAVITY_EARTH`, así que `g` está en «gravedades» y en reposo vale **1**. Lo que se confunde es quedarse con el 9,8 de los apuntes sin ver la división. `UMBRAL = 2.7f` es a partir de cuánto se considera una sacudida, para que mover el móvil normalmente no recargue, y `ESPERA_MS` (1 segundo) evita contar varias sacudidas por un solo gesto. *(Apuntes de la semana del 16 al 20, UD3, apartado 3; cuestionario C3, pregunta 3.)*

### Bluetooth y desplegar en un móvil real

**48.** Une cada necesidad con la tecnología que se usaría.

| | Necesidad | | Tecnología |
|---|---|---|---|
| 1 | Una etiqueta en cada jaula que, al acercar el móvil, abre la ficha del animal | a | Bluetooth de baja energía (BLE, *Bluetooth Low Energy*) |
| 2 | Una báscula que envía el peso de cada animal al móvil, de vez en cuando y con poco consumo | b | NFC (*Near Field Communication*) |
| 3 | Unos auriculares que reciben audio continuo | c | `ConnectivityManager` |
| 4 | Saber si hay conexión, y de qué tipo, antes de cargar la lista | d | Bluetooth clásico |
| | | e | WorkManager |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **a** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **c**

*Por qué:* Cada tecnología tiene su alcance. **NFC** funciona a unos 4 cm, sin emparejar: basta con acercar el móvil, y la etiqueta no necesita batería. El **Bluetooth** llega a unos 10 m y los dispositivos se emparejan una vez; hay dos tipos: el de **baja energía** (BLE), para pocos datos con poco consumo (pulseras, sensores, la báscula), y el **clásico**, para mucho tráfico continuo, como el audio. El **`ConnectivityManager`** dice si hay red y de qué tipo, con el permiso `ACCESS_NETWORK_STATE`. La e es para el trabajo en segundo plano. *(Apuntes de la semana del 16 al 20, UD3, apartado 5; cuestionario C3, pregunta 8.)*

**49.** Desde Android 12, para buscar dispositivos Bluetooth y conectarse a ellos, la app pide `BLUETOOTH_SCAN` y `BLUETOOTH_CONNECT` mientras se usa.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Desde Android 12, Bluetooth tiene dos permisos que se piden mientras se usa la app: `BLUETOOTH_SCAN`, para **buscar** dispositivos, y `BLUETOOTH_CONNECT`, para **conectarse**. Los dos dispositivos se vinculan una vez; después se buscan, se conectan y abren un canal para enviar y recibir datos. Para probarlo hacen falta dos dispositivos reales: el emulador no basta. *(Apuntes de la semana del 16 al 20, UD3, apartado 5.)*

**50.** Para leer una etiqueta NFC, el móvil y la etiqueta se tienen que emparejar una vez, como con Bluetooth.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* NFC **no empareja**: basta con acercar el móvil a unos 4 cm, y la etiqueta, que no necesita batería, se lee al momento. Es lo que lo hace útil para pagar o para una etiqueta en la jaula. Con **Bluetooth** sí se emparejan los dispositivos, una vez, y con Wi-Fi hace falta la contraseña de la red. *(Apuntes de la semana del 16 al 20, UD3, apartado 5, tabla «Compara».)*

**51.** Para ejecutar la app desde Android Studio en un móvil real basta con conectarlo por USB (*Universal Serial Bus*): no hay que activar nada en el móvil.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Para ejecutar desde Android Studio en un móvil real hay que activar en el móvil las **opciones de desarrollador** y, dentro, la **depuración USB**; después se conecta y se ejecuta con *Run*. La otra forma, sin Android Studio, es copiar el APK (*Android Package*) al móvil, abrirlo y permitir instalar apps de esa fuente. En un móvil real se puede agitar de verdad, y la distancia sale con la ubicación real. *(Apuntes de la UD4, apartado 6; proyecto, paso 15.2.)*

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

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* **Procesar** es cambiar el **contenido** de la imagen (tamaño, giro, recorte, filtros) y **convertir** es cambiar su **formato** de archivo. `recortarCuadrado` procesa: recorta el centro con `createBitmap` y lo escala a 300 × 300 con `createScaledBitmap`, y sigue siendo un `Bitmap`. `guardarComoJpeg` convierte: `compress(Bitmap.CompressFormat.JPEG, CALIDAD, salida)` escribe el `Bitmap` en un archivo, en ese formato. La pregunta dice lo contrario. *(Apuntes de la UD4, apartado 2, tabla «Compara»; cuestionario C3, pregunta 5.)*

**53.** Con `private const val CALIDAD = 30` en lugar de 80, el archivo JPEG (*Joint Photographic Experts Group*) ocuparía más y la foto se vería mejor.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* JPEG comprime **con pérdida**: descarta información que apenas se nota, y la **calidad** (de 0 a 100) dice cuánta. Con menos calidad, el archivo es **más pequeño**, pero se nota más la pérdida: bloques y bordes borrosos. Con `CALIDAD = 30` ocuparía menos que con 80, no más. Para fotos, JPEG o WebP con pérdida; para iconos con transparencia, PNG. *(Apuntes de la UD4, apartados 1 y 2; cuestionario C3, pregunta 5.)*

**54.** Una foto de 12 megapíxeles ocupa en memoria unos 48 MB, a 4 bytes por píxel. Mostrarla tal cual en una tarjeta pequeña puede cerrar la app, y por eso se reduce antes.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Un `Bitmap` es una cuadrícula de píxeles en memoria, a 4 bytes por píxel. 12 megapíxeles × 4 bytes = unos 48 MB, aunque el archivo JPEG ocupe mucho menos. Mostrarla tal cual en una tarjeta pequeña gasta memoria sin necesidad y puede cerrar la app con `OutOfMemoryError`. Por eso se **reduce** antes de guardarla o mostrarla: en el proyecto, a 300 × 300. *(Apuntes de la UD4, apartado 2.)*

**55.** Une cada pieza con lo que hace.

| | Pieza | | Qué hace |
|---|---|---|---|
| 1 | `TakePicturePreview` | a | La galería compartida: lo que se guarda ahí lo ven otras apps |
| 2 | `TakePicture` | b | Abre la cámara del sistema y devuelve una foto pequeña |
| 3 | CameraX | c | Abre la cámara del sistema y guarda la foto entera en un archivo |
| 4 | `MediaStore` | d | La cámara con vista previa dentro de la app |
| | | e | Reproduce efectos de sonido cortos |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* Hay varias formas de capturar una foto. `TakePicturePreview` abre la cámara del sistema y devuelve una foto **pequeña**, como `Bitmap`: es la del proyecto. `TakePicture` guarda la foto **entera** en un archivo. **CameraX** da la cámara con **vista previa dentro de la app**, y también vídeo. `MediaStore` es la **galería compartida**: lo que se guarda ahí lo ven otras apps. La e es `SoundPool`. *(Apuntes de la UD4, apartados 1 y 2.)*

**56.** La foto de cada animal se guarda en `filesDir`, en `foto_1.jpg` para el animal de id 1: solo la ve la app, sigue ahí al cerrarla y volver a abrirla, y se borra al desinstalarla.

```kotlin
fun archivoFoto(context: Context, animalId: Int): File =
    File(context.filesDir, "foto_$animalId.jpg")
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `filesDir` es la carpeta **propia** de la app: solo ella la ve y se borra al desinstalarla. `archivoFoto` da `foto_1.jpg` para el animal de id 1. La foto sigue ahí al volver porque está en un archivo: al abrir el detalle, `cargarFoto` lo lee con `BitmapFactory.decodeFile`. Lo que tienen que ver otras apps, como la galería, se guarda en `MediaStore`. *(Apuntes de la UD4, apartado 2; `Multimedia.kt`.)*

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

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Un lanzador (`rememberLauncherForActivityResult`) abre algo del sistema y recibe su resultado. Con `TakePicturePreview`, el resultado es una foto pequeña, o `null` si se cierra la cámara sin hacerla. El `if (bitmap != null)` solo procesa, guarda y muestra cuando hay foto. Antes de lanzar la cámara, el botón comprueba el permiso `CAMERA` y, si no está, lo pide con `RequestPermission`. *(Apuntes de la semana del 9 al 13, UD3, apartado 4; `PantallaDetalle.kt`.)*

### Reproducción de audio y vídeo, eventos y animaciones

**58.** Une cada clase o librería con para qué se usa.

| | Clase o librería | | Para qué |
|---|---|---|---|
| 1 | `SoundPool` | a | Grabar del micrófono, con el permiso `RECORD_AUDIO` |
| 2 | `MediaPlayer` | b | Efectos cortos que suenan al instante, varias veces y a la vez; se cargan antes en memoria |
| 3 | Media3 (ExoPlayer) | c | Audio largo, uno por reproductor; al terminar se libera con `release()` |
| 4 | `MediaRecorder` | d | La librería actual de Google para reproducir audio y vídeo, también por *streaming* |
| | | e | Abrir la cámara del sistema y devolver una foto pequeña |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* **`SoundPool`** es para **efectos cortos** que tienen que sonar al instante, varias veces y a la vez: se cargan antes en memoria (`load`) y se lanzan con `play`. **`MediaPlayer`** es para **audio largo**, uno por reproductor, con su ciclo de vida: `create`, `start`, `pause`, `stop` y, al terminar, `release()`. **Media3 (ExoPlayer)** es la librería actual de Google para reproducir audio y vídeo, también por *streaming*. **`MediaRecorder`** graba del micrófono, con el permiso `RECORD_AUDIO`. La e es `TakePicturePreview`. *(Apuntes de la UD4, apartado 3.)*

**59.** En `PantallaFormulario`, el sonido va dentro de `LaunchedEffect(form.enviado)` para que suene una vez, al enviar, y no cada vez que la pantalla se vuelve a dibujar.

```kotlin
LaunchedEffect(form.enviado) {
    if (form.enviado) reproducirSonido(context, R.raw.adoptado)
}
```

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* Una función `@Composable` se vuelve a ejecutar en cada recomposición: al escribir una letra, al cambiar un estado… Si el sonido estuviera suelto en la función, sonaría cada vez. `LaunchedEffect(form.enviado)` ejecuta su bloque **solo cuando cambia** `form.enviado`. Al enviar, pasa a `true` y suena una vez; al escribir, `form.enviado` no cambia y no suena. `reproducirSonido` libera el reproductor al terminar, en `setOnCompletionListener { it.release() }`. *(Cuestionario C3, pregunta 5; apuntes de la UD4, apartado 3.)*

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

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* `rememberInfiniteTransition` es una animación que se repite **sin fin**. `animateFloat` lleva la transparencia de `initialValue = 1f` a `targetValue = 0.3f`. `tween(800)` dice que cada tramo dura 800 ms, y `RepeatMode.Reverse` hace que, al llegar a 0,3, vuelva a 1. El valor se aplica con `Modifier.alpha(transparencia)` al texto «Adopción urgente». Con `tween(500)`, cada tramo duraría 500 ms. *(Apuntes de la UD4, apartado 5; `TarjetaAnimal.kt`.)*

**61.** MP4 es un códec, así que un vídeo MP4 se reproduce en cualquier móvil.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* Un vídeo tiene un **contenedor** y unos **códecs**. El **contenedor** es el archivo que junta todas las pistas (MP4, WebM, MKV). El **códec** es cómo está comprimida cada pista: H.264 o H.265 para el vídeo, AAC para el audio. Un MP4 puede **no** reproducirse si su códec no está en el móvil. Para convertir vídeo (otro formato, recortar, bajar la resolución) está Media3 Transformer. *(Apuntes de la UD4, apartados 1 y 4.)*

### Desplegar, depurar y documentar

**62.** Une cada mensaje de Logcat con su nivel.

| | Mensaje | | Nivel |
|---|---|---|---|
| 1 | `Log.v` | a | Error, por ejemplo, con la excepción que no deja cargar la lista |
| 2 | `Log.d` | b | Detalle |
| 3 | `Log.w` | c | Depuración: información para quien programa |
| 4 | `Log.e` | d | Aviso |
| | | e | Información |

1 → **b** &nbsp;&nbsp;&nbsp; 2 → **c** &nbsp;&nbsp;&nbsp; 3 → **d** &nbsp;&nbsp;&nbsp; 4 → **a**

*Por qué:* Cada mensaje de Logcat tiene una **etiqueta** (para filtrar) y un **nivel**: `Log.v`, detalle; `Log.d`, depuración; `Log.i`, información; `Log.w`, aviso; `Log.e`, error. En el proyecto, `Log.d("App", "Animales cargados de Internet: …")` informa de la carga, y `Log.e("App", "No se ha podido cargar la lista", e)` escribe el error con la excepción. La e es `Log.i`. *(Apuntes de la UD4, apartado 6; cuestionario C3, pregunta 6.)*

**63.** En Logcat, el filtro `tag:App` muestra solo los mensajes cuya etiqueta es exactamente `App`.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* `tag:App` muestra los mensajes cuya etiqueta **contiene** ese texto, y también salen los que el sistema escribe sobre la app, como los de la memoria («GC freed…»). Para que la etiqueta sea **exactamente** `App` se usa una expresión regular: `tag~:^App$`, donde `^` es el principio y `$` el final. *(Proyecto, paso 15.1.)*

**64.** Para publicar en Google Play se sube un AAB (*Android App Bundle*) de la versión *release*, firmado con la clave propia, que hay que guardar: sin ella no se puede actualizar la app.

**V** ☒ &nbsp;&nbsp;&nbsp; **F** ☐

*Por qué:* El **APK** es el archivo que se instala en un móvil; *Build > Generate App Bundles or APKs > Generate APKs* deja el de depuración en `app/build/outputs/apk/debug/`. El **AAB** es el formato para publicar en Google Play, que genera un APK a medida de cada móvil. La versión **debug** es para probar y va firmada con una clave de prueba; la **release** es para publicar y va firmada con la **clave propia**, que hay que guardar: sin ella no se puede actualizar la app. *(Apuntes de la UD4, apartado 6; cuestionario C3, pregunta 6.)*

**65.** En el Profiler, el modo *profileable* da todo el detalle de cada objeto en memoria, aunque la app vaya más lenta mientras mide.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* El Profiler ejecuta la app midiendo cuánta memoria y procesador usa, para encontrar lo que va lento o gasta demasiado. Tiene dos modos: *profileable* mide con poco impacto, con tiempos parecidos a los de un móvil real; *debuggable* da todo el detalle (cada objeto en memoria), pero la app va más lenta mientras mide, y sirve para buscar **fugas de memoria**. La pregunta describe *debuggable*. *(Apuntes de la UD4, apartado 6.)*

**66.** En `DOCUMENTACION.md`, «Qué hace» y «Cómo se usa» son para quien mantiene la app, y «Cómo se compila e instala», para quien la usa.

**V** ☐ &nbsp;&nbsp;&nbsp; **F** ☒

*Por qué:* La documentación tiene dos públicos. «Qué hace» y «Cómo se usa» son para quien **usa** la app. «Cómo se compila e instala», «Permisos que pide y para qué» y «Pruebas» son para quien la **mantiene** o la revisa. Para quien mantiene el código están también el `README` y los comentarios KDoc (`/** … */`) en las clases y funciones que usan otros. *(Apuntes de la UD4, apartado 6; cuestionario C3, pregunta 6.)*
