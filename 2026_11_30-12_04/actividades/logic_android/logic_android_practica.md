# PMDM · Repaso · Puertas lógicas · práctica en Android

**puertas-logicas-android** es una calculadora de puertas lógicas: dos entradas, A y B, que valen 0 o 1, una puerta que se elige deslizando y, abajo, la salida: lo que da la puerta con esas entradas.

| Al abrir la app | Con A = 1 y la puerta XOR | Con la puerta NOT |
|---|---|---|
| ![Al abrir](img/inicio.png) | ![XOR](img/xor.png) | ![NOT](img/not.png) |

Es una app pequeña, de siete archivos, pero tiene todo lo que tiene una app Android bien hecha:

- un **modelo** con clases de Kotlin;
- un **ViewModel** que guarda el estado;
- una **pantalla** de Compose que solo dibuja.

Esta práctica sirve, sobre todo, para entender **cómo se conectan esas tres capas**: qué pasa, pieza a pieza, desde que se pulsa un panel hasta que cambia lo que se ve.

## Con qué se hace

| Herramienta | Para qué |
|---|---|
| [Android Studio](logic_android_teoria.md#android-studio) | El entorno de desarrollo: se escribe el código, se compila y se ejecuta |
| [Kotlin](logic_android_teoria.md#2-kotlin) | El lenguaje en el que está escrita la app |
| [Jetpack Compose](logic_android_teoria.md#3-jetpack-compose) y [Material 3](logic_android_teoria.md#material-3-y-el-tema) | La forma de hacer la pantalla, con funciones de Kotlin, y sus componentes |
| [Gradle](logic_android_teoria.md#gradle) | Compila el proyecto y descarga las librerías |
| El [emulador](logic_android_teoria.md#el-emulador) | Un móvil Android dentro del ordenador, para probar la app |

## Cómo se lee esta práctica

La **Parte 1** cuenta qué hace la app y cómo está pensada, sin programar nada. Conviene leerla entera antes de empezar: los pasos de la Parte 2 tienen sentido cuando se sabe adónde se va.

Cada paso de la **Parte 2** explica lo mismo:

- **Qué se quiere:** el requisito que cumple el paso.
- **Dónde:** en qué archivo o en qué ventana de Android Studio se trabaja.
- **Cómo:** el código o lo que se hace y, debajo, **lo importante**.
- **Comprueba que…:** cómo se sabe que el paso está bien.

Cada palabra técnica enlaza, la primera vez que aparece, con su explicación en la [teoría](logic_android_teoria.md). Aquí se explica **por qué se usa**; allí, **qué es**.

**Cada pieza de la pantalla trae su vista previa** (pasos 4 a 8): lo que se añade se ve en Android Studio al momento, sin ejecutar la app ([la vista previa](logic_android_teoria.md#la-vista-previa)). El emulador queda para lo que la vista previa no puede hacer, como girar el móvil.

**El código de los pasos no lleva los `import`.** Nadie se los sabe de memoria: Android Studio los escribe a medida que hacen falta. Al escribir o pegar un nombre que el archivo aún no conoce, como `Box`, `dp` o `Color`, sale en rojo. Con el cursor encima se pulsa **Alt + Intro** › **Import**, y Android Studio añade la línea al principio del archivo ([paquetes e imports](logic_android_teoria.md#paquetes-e-imports)). Si propone varias con el mismo nombre, se elige la que empieza por `androidx`. Los `import` que sobran salen en gris y se quitan con **Ctrl + Alt + O**.

## Índice

- [Parte 1 · Diseño](#parte-1--diseño)
  - [1. Qué hace la app](#1-qué-hace-la-app)
  - [2. Qué necesita cada requisito](#2-qué-necesita-cada-requisito)
  - [3. Las capas: quién sabe qué](#3-las-capas-quién-sabe-qué)
  - [4. La conexión entre capas](#4-la-conexión-entre-capas)
  - [5. Decisiones de diseño](#5-decisiones-de-diseño)
- [Parte 2 · Implementación](#parte-2--implementación)
  - [Paso 0 · Crear el proyecto](#paso-0--crear-el-proyecto)
  - [Paso 1 · Preparar el proyecto](#paso-1--preparar-el-proyecto)
  - [Paso 2 · Las puertas](#paso-2--las-puertas)
  - [Paso 3 · El circuito](#paso-3--el-circuito)
  - [Paso 4 · El panel](#paso-4--el-panel)
  - [Paso 5 · El esqueleto de la pantalla](#paso-5--el-esqueleto-de-la-pantalla)
  - [Paso 6 · Las piezas](#paso-6--las-piezas)
  - [Paso 7 · El carrusel de puertas](#paso-7--el-carrusel-de-puertas)
  - [Paso 8 · El ViewModel](#paso-8--el-viewmodel)
  - [Paso 9 · Probar la app](#paso-9--probar-la-app)
  - [Paso 10 · Generar el APK](#paso-10--generar-el-apk)
- [Si algo falla](#si-algo-falla)
- [Los archivos del proyecto](#los-archivos-del-proyecto)

---

# Parte 1 · Diseño

## 1. Qué hace la app

La pantalla tiene, de arriba abajo, el título y tres paneles de color:

1. **El título**, «Puertas lógicas», en negro y sin panel.
2. **Las entradas A y B**, una al lado de la otra. Cada una muestra 0 o 1; al pulsarla, cambia.
3. **La puerta**, en un marco fijo en el centro. Los nombres de las puertas, AND, OR, NOT y XOR, están en fila y se deslizan con el dedo, pasando por el marco: la que cuenta es la del marco, en negro, y a los lados se ven las vecinas, en gris.
4. **La salida**, 0 o 1, del mismo ancho que una entrada y en el centro.

Los colores dicen el valor de un vistazo, como un LED: **verde encendido es 1 y verde casi negro, apagado, es 0**.

Una puerta lógica recibe valores de 0 o 1 y da otro ([operadores lógicos](logic_android_teoria.md#operadores-lógicos)):

| A | B | A AND B | A OR B | A XOR B | NOT A |
|---|---|---|---|---|---|
| 0 | 0 | 0 | 0 | 0 | 1 |
| 0 | 1 | 0 | 1 | 1 | 1 |
| 1 | 0 | 0 | 1 | 1 | 0 |
| 1 | 1 | 1 | 1 | 0 | 0 |

- **AND** da 1 solo si las dos son 1.
- **OR** da 1 si alguna es 1.
- **XOR** da 1 si son distintas.
- **NOT** solo mira A y le da la vuelta.

Lo que tiene que hacer la app son sus [requisitos](logic_android_teoria.md#requisitos-y-decisiones-de-diseño):

| | Requisito |
|---|---|
| **R1** | Al abrir la app, A y B valen 0 y la puerta es AND: la salida es 0 |
| **R2** | Al pulsar A o B, su valor cambia de 0 a 1 o de 1 a 0. El panel se ve encendido si vale 1 y apagado si vale 0 |
| **R3** | Los nombres de las puertas se deslizan horizontalmente; la que queda en el marco del centro se ve en negro y es la que se usa |
| **R4** | Abajo se ve la salida, encendida o apagada según su valor. Con NOT, que no usa B, la entrada B no se ve, y A sigue ocupando la mitad del ancho |
| **R5** | Al girar el móvil no se pierde nada: ni las entradas ni la puerta |
| **R6** | La app se puede instalar en cualquier móvil sin Android Studio |

## 2. Qué necesita cada requisito

Antes de programar, cada requisito se dice en palabras técnicas, y de ahí sale qué pieza lo hace.

| Requisito | Qué necesita, en palabras técnicas | Con qué se hace | Paso |
|---|---|---|---|
| R1, R4 | Saber qué puertas hay y cómo calcula cada una | Una [`enum class`](logic_android_teoria.md#enum-class) con una función que usa [`when`](logic_android_teoria.md#if-y-when-como-expresiones) | 2 |
| R1, R2, R4 | Un objeto con todo lo que hay que dibujar: A, B, la puerta y la salida | Una [`data class`](logic_android_teoria.md#data-class-y-copy) con [propiedades calculadas](logic_android_teoria.md#propiedades-calculadas) | 3 |
| R2, R4 | Un rectángulo de color con un texto que se lea sobre él, y que se pueda pulsar | Un [composable](logic_android_teoria.md#funciones-composables) con [`Box`](logic_android_teoria.md#column-row-y-box), [`background`](logic_android_teoria.md#color-y-formas), [la luminancia](logic_android_teoria.md#color-y-formas) y [`clickable`](logic_android_teoria.md#clickable) | 4 |
| R1 a R4 | La pantalla dividida en cuatro piezas con nombre, una debajo de otra, que se reparten el alto | [La pantalla en piezas](logic_android_teoria.md#la-pantalla-en-piezas-de-arriba-abajo), con [`Column`](logic_android_teoria.md#column-row-y-box) y [`weight`](logic_android_teoria.md#weight) | 5 |
| R2 a R4 | Que la pantalla se redibuje sola cuando cambian los datos | El [estado](logic_android_teoria.md#el-estado-y-la-recomposición): [`remember` y `mutableStateOf`](logic_android_teoria.md#remember-y-mutablestateof) | 5 |
| R2, R4 | Las entradas, una al lado de otra; B solo si la puerta la usa, y la salida centrada, a la mitad del ancho | [`Row`](logic_android_teoria.md#column-row-y-box), un `if` con [`Spacer`](logic_android_teoria.md#spacer) y [`fillMaxWidth(0.5f)`](logic_android_teoria.md#modifier) | 6 |
| R3 | Un marco fijo y, encima, nombres que se deslizan; saber cuál queda en el centro | [`border`](logic_android_teoria.md#color-y-formas), [`HorizontalPager`](logic_android_teoria.md#horizontalpager) y [`LaunchedEffect`](logic_android_teoria.md#launchedeffect) | 7 |
| R5 | Guardar el estado fuera de la pantalla, porque al girar se destruye | El [ViewModel](logic_android_teoria.md#el-viewmodel), con [`StateFlow`](logic_android_teoria.md#stateflow-y-mutablestateflow) ([el giro](logic_android_teoria.md#el-ciclo-de-vida-y-el-giro-de-pantalla)) | 8 |
| R6 | Un archivo instalable | El [APK](logic_android_teoria.md#el-apk) | 10 |

## 3. Las capas: quién sabe qué

El código se reparte en tres [capas](logic_android_teoria.md#las-capas). Cada una tiene un solo trabajo y **solo conoce la de debajo**.

```
┌──────────────────────────────────────────────────────────────┐
│ PANTALLA (Compose)                              pasos 4 a 8  │
│   MainActivity.kt     abre la pantalla                       │
│   PantallaPuertas.kt  la pantalla y sus piezas               │
│   SelectorPuerta.kt   el marco y el carrusel de puertas      │
│   Panel.kt            un rectángulo de color con un texto    │
└───────────────┬─────────────────────────────▲────────────────┘
                │ avisa: cambiarA(),          │ entrega el circuito
                │ cambiarB(), elegirPuerta()  │ (StateFlow<Circuito>)
┌───────────────▼─────────────────────────────┴────────────────┐
│ VIEWMODEL                                       paso 8       │
│   CircuitoViewModel.kt   guarda el circuito y lo cambia      │
└───────────────┬──────────────────────────────────────────────┘
                │ crea copias de Circuito
┌───────────────▼──────────────────────────────────────────────┐
│ MODELO (Kotlin, sin Android)                    pasos 2 y 3  │
│   Puerta.kt     las puertas y cómo calcula cada una          │
│   Circuito.kt   A, B y la puerta; la salida                  │
└──────────────────────────────────────────────────────────────┘
```

Lo que sabe y lo que no sabe cada pieza:

| Pieza | Capa | Lo que sabe | Lo que **no** sabe |
|---|---|---|---|
| `Puerta` | Modelo | Qué puertas hay, si usan B y cómo calcula cada una | Que hay una pantalla, colores o paneles |
| `Circuito` | Modelo | Cuánto valen A y B, qué puerta hay y cuál es la salida | Quién lo cambia ni cómo se dibuja |
| `CircuitoViewModel` | ViewModel | Cuál es el circuito ahora y cómo cambiarlo | Que se dibuja con paneles, qué colores hay o cuándo se gira el móvil |
| `PantallaPuertas` | Pantalla | Qué piezas hay, en qué orden y cuánto alto ocupa cada una. Da a cada pieza el circuito y a quién avisar | Cómo se dibuja cada pieza por dentro |
| `Titulo`, `Entradas`, `Entrada` y `Resultado` | Pantalla | Cómo se dibuja su parte: qué paneles hay, con qué texto y qué color | Quién guarda el circuito ni qué pasa al pulsar: solo avisan |
| `SelectorPuerta` | Pantalla | Cómo se deslizan los nombres de las puertas y cuál queda en el marco | Qué pasa cuando se elige una: solo avisa |
| `Panel` | Pantalla | Dibujar un rectángulo de color con un texto que se lea sobre él | Qué es un circuito o una puerta: recibe el texto hecho |

Los `import` que Android Studio va añadiendo a cada archivo lo confirman:

- `Puerta.kt` y `Circuito.kt` no importan nada: son Kotlin puro, sin Android.
- `CircuitoViewModel.kt` importa `ViewModel` y `StateFlow`, pero nada de Compose.
- Solo los archivos de la pantalla importan Compose.

Por eso **el modelo se puede cambiar sin tocar la pantalla**, y al revés. Por ejemplo, para añadir la puerta NAND basta con una línea más en la lista de `Puerta` y otra en su `when`: el carrusel y la salida la incluyen solos.

## 4. La conexión entre capas

Es la parte más importante de la práctica. Se sigue, pieza a pieza, qué pasa en tres momentos: al pulsar un panel, al deslizar una puerta y al girar el móvil.

### Al pulsar el panel A (R2)

Se parte del inicio: A = 0, B = 0, puerta AND.

**1 · `Panel` recibe el toque.** Lo que tiene que hacer le llega de arriba, de pieza en pieza. Cada una lo pasa a la siguiente sin saber qué hace:

```
PantallaPuertas   Entradas(…, onA = viewModel::cambiarA)
 └─ Entradas      Entrada(…, onClick = onA)
     └─ Entrada   Panel(…, onClick = onClick)
         └─ Panel .clickable(enabled = onClick != null) { onClick?.invoke() }
```

`Panel` solo llama a la función que recibió: es `viewModel::cambiarA`.

**2 · El ViewModel cambia el circuito.** `cambiarA()` no modifica el circuito que hay: crea una **copia** con `a` cambiado y la pone en su lugar.

```kotlin
_circuito.update { it.copy(a = !it.a) }
//   it      = Circuito(a=false, b=false, puerta=AND)
//   la copia = Circuito(a=true,  b=false, puerta=AND)
```

**3 · El `StateFlow` avisa.** `_circuito` es un [`MutableStateFlow`](logic_android_teoria.md#stateflow-y-mutablestateflow): cuando su valor cambia, avisa a quien lo esté mirando. Lo mira la pantalla, con [`collectAsState`](logic_android_teoria.md#collectasstate):

```kotlin
val circuito by viewModel.circuito.collectAsState()
```

**4 · Compose vuelve a ejecutar la pantalla.** Como `circuito` ha cambiado, Compose vuelve a llamar a `PantallaPuertas`, y ella a las piezas que reciben el circuito: es la [recomposición](logic_android_teoria.md#el-estado-y-la-recomposición). Cada pieza calcula otra vez su panel con el circuito nuevo:

| Pieza | Lo que se calcula | Antes | Después |
|---|---|---|---|
| `Entrada` de A | `valor.comoBit()`, con `valor = circuito.a` | `"0"` | `"1"` |
| `Entrada` de A | `colorDe(valor)` | `APAGADO` | `ENCENDIDO` |
| `Resultado` | `circuito.salida`, es decir, `Puerta.AND.calcular(true, false)` | `false` | `false` |
| `Resultado` | `circuito.salida.comoBit()` | `"0"` | `"0"` |
| `Resultado` | `colorDe(circuito.salida)` | `APAGADO` | `APAGADO` |

**5 · Se ve el cambio.** El panel A se enciende con un 1. La salida sigue apagada, con un 0, porque 1 AND 0 es 0.

Nadie ha dicho «enciende el panel A». La pantalla **siempre dibuja lo que dice el circuito**: para cambiar lo que se ve, se cambia el circuito.

### Al deslizar hasta otra puerta (R3, R4)

**1 · El carrusel se detiene.** Los nombres se deslizan por detrás del marco, que no se mueve. `SelectorPuerta` crea el estado del carrusel, `carrusel`, que sabe en qué página está, y se lo da a sus dos piezas:

```
SelectorPuerta        carrusel = rememberPagerState(…)
 ├─ AvisarAlParar     mira carrusel.settledPage: cambia solo cuando el carrusel se DETIENE
 └─ CarruselDePuertas el Marco y, encima, el HorizontalPager
     └─ PaginaPuerta  enElCentro = pagina == carrusel.currentPage: cambia MIENTRAS se desliza
```

- Con `currentPage`, `PaginaPuerta` escribe en negro el nombre del marco, y los demás en gris.
- Con `settledPage`, `AvisarAlParar` avisa.

**2 · `AvisarAlParar` avisa.** El bloque de su [`LaunchedEffect`](logic_android_teoria.md#launchedeffect) se ejecuta cada vez que cambia `settledPage`, y llama a `onPuerta` con la puerta de esa página:

```kotlin
LaunchedEffect(carrusel.settledPage) { onPuerta(Puerta.entries[carrusel.settledPage]) }
```

**3 · El ViewModel cambia el circuito.** `onPuerta` es `viewModel::elegirPuerta`, que pone una copia con la puerta nueva: `it.copy(puerta = puerta)`.

**4 · La pantalla se redibuja.** Si la puerta es NOT, `circuito.puerta.usaB` es `false`:

- `Entradas` no dibuja la entrada B: en su lugar pone un `Spacer`, un hueco del mismo ancho, y A sigue a la mitad;
- `Resultado` muestra `circuito.salida`, que con NOT solo depende de A.

El carrusel tiene **su propio estado**, la página en la que está, pero **no decide** qué puerta usa el circuito: solo avisa. Quien lo decide es el ViewModel.

### Al girar el móvil (R5)

**1 · Android destruye la pantalla y la vuelve a crear.** Al girar, la [Activity](logic_android_teoria.md#la-activity) se destruye y se crea otra ([el ciclo de vida](logic_android_teoria.md#el-ciclo-de-vida-y-el-giro-de-pantalla)). `MainActivity` vuelve a llamar a `PantallaPuertas()`, y todo lo que se guardaba con `remember` dentro de la pantalla se pierde.

**2 · El ViewModel sigue ahí.** `viewModel()` no crea uno nuevo: devuelve **el mismo** `CircuitoViewModel` de antes, que no se destruye al girar.

```kotlin
fun PantallaPuertas(viewModel: CircuitoViewModel = viewModel()) {
```

**3 · La pantalla nueva recibe el circuito de siempre.** `collectAsState()` empieza con el valor actual del `StateFlow`, el que había antes de girar. Se ven las mismas A, B y puerta.

**4 · El carrusel empieza en la puerta del circuito**, porque `SelectorPuerta` lo crea con `initialPage = puerta.ordinal`. Al crearse, `AvisarAlParar` avisa de esa puerta, y `elegirPuerta` pone la misma que ya había: no cambia nada.

### El dibujo completo: el flujo unidireccional

Los tres recorridos tienen la misma forma, el [flujo unidireccional de datos](logic_android_teoria.md#el-flujo-unidireccional-de-datos):

```
               ┌──────────────────────────┐
               │  CircuitoViewModel       │
               │  _circuito: Circuito     │
               └───▲──────────────────┬───┘
  los eventos      │                  │   el estado
  SUBEN            │                  │   BAJA
  cambiarA()       │                  │   StateFlow<Circuito>
  cambiarB()       │                  │   → collectAsState()
  elegirPuerta()   │                  │
               ┌───┴──────────────────▼───┐
               │  PantallaPuertas         │
               │  Titulo · Entradas ·     │
               │  SelectorPuerta ·        │
               │  Resultado               │
               └──────────────────────────┘
```

- **El estado baja**: el ViewModel entrega el circuito y la pantalla lo dibuja.
- **Los eventos suben**: la pantalla no cambia el circuito; avisa al ViewModel, que lo cambia.

Lo mismo pasa dentro de la pantalla: `PantallaPuertas` da a cada pieza lo que tiene que mostrar, y las piezas avisan con `onA`, `onB` y `onPuerta`. Es [elevar el estado](logic_android_teoria.md#elevar-el-estado).

## 5. Decisiones de diseño

| Decisión | Por qué |
|---|---|
| La salida es una **propiedad calculada** (`get()`), no un valor guardado | Se calcula cada vez a partir de A, B y la puerta, así que nunca puede quedar desfasada |
| `Circuito` es una **`data class` con `val`**, y cada cambio es una copia con `copy` | Nadie puede cambiar un circuito por dentro. Cada cambio es un objeto nuevo, y el `StateFlow` sabe que ha cambiado porque el nuevo es distinto del anterior |
| Las puertas son una **`enum class`**, y `usaB` va en su **constructor** | Cada puerta es un valor fijo con sus datos. Para añadir una puerta basta con añadirla a la lista y a `when`. Si falta en `when`, el proyecto no compila: no se puede olvidar |
| `_circuito` es **`private`**, y hacia fuera solo se ve `circuito` como `StateFlow` | Solo el ViewModel puede cambiar el circuito. La pantalla puede leerlo, pero no cambiarlo |
| **La pantalla se divide en piezas con nombre**: `Titulo`, `Entradas`, `SelectorPuerta` y `Resultado`. Cada función se queda en un solo nivel | `PantallaPuertas` se lee como el dibujo de la app, de arriba abajo, sin detalles. Cada pieza se entiende sola, tiene su vista previa y se cambia sin tocar las demás |
| **Un solo composable `Panel`** para las entradas y la salida | Las tres son lo mismo: un rectángulo de color con un texto. `Panel` no guarda nada: recibe lo que muestra y, si se puede pulsar, qué hacer. El título no es un panel: es solo un texto |
| El alto se reparte con **`weight`** (1, 2, 2 y 2) | El título y cada fila de paneles ocupan una parte del alto, sea cual sea el tamaño de la pantalla, también en horizontal |
| Los colores, **en constantes**, en un solo sitio, y como un LED: encendido y apagado | Si cambia un color, se cambia en una línea, y se ve qué significa cada uno. El texto del panel se pone oscuro o blanco según lo claro que sea el fondo, así se lee siempre |
| Con NOT, **B no se dibuja**, y en su sitio queda un hueco | Lo que no cuenta no se ve. B conserva su valor en el circuito, y al volver a otra puerta reaparece con él. El hueco hace que A no cambie de tamaño |
| **La puerta es un marco fijo**, y lo que se desliza son los nombres | Siempre hay una sola puerta, la del marco. Los nombres vecinos, en gris y muy cerca, dicen que hay más y que se pueden deslizar |

---

# Parte 2 · Implementación

Primero va el **modelo**, que no depende de nada (pasos 2 y 3), y el panel, el ladrillo de toda la pantalla (paso 4).

La pantalla se construye **de arriba abajo**, por niveles ([la pantalla en piezas](logic_android_teoria.md#la-pantalla-en-piezas-de-arriba-abajo)):

| Paso | Nivel | Qué se ve en la vista previa |
|---|---|---|
| 5 | **El esqueleto**: la pantalla con sus cuatro piezas, que de momento son paneles grises con su nombre | Cuatro paneles, uno debajo de otro |
| 6 | **Las piezas**: el título, las entradas y el resultado de verdad | La app, menos el carrusel |
| 7 | **El detalle**: el marco y el carrusel de puertas | La app entera |

Así, cada paso cambia **un solo nivel**, y lo de arriba ya no se toca: la pantalla del paso 5 se queda como está.

La pantalla guarda primero el circuito ella misma, con [`remember`](logic_android_teoria.md#remember-y-mutablestateof), para ver con los propios ojos que al girar se pierde el estado. El paso 8 lo arregla con el ViewModel.

## Paso 0 · Crear el proyecto

**Qué se quiere.** Un proyecto nuevo de Android con Kotlin y Compose, que se ejecute en el emulador.

**Dónde.** En Android Studio: *File > New > New Project* ([el proyecto y sus carpetas](logic_android_teoria.md#el-proyecto-y-sus-carpetas)).

**Cómo.**

1. Elige la plantilla **Empty Activity** y pulsa *Next*.
2. Rellena:
   - **Name:** `puertas-logicas-android`
   - **Package name:** `com.example.puertaslogicas`
   - **Minimum SDK:** API 24
3. Pulsa *Finish* y espera a que Gradle termine. Abajo, la barra de progreso desaparece.
4. Ejecuta la app en el emulador:
   - Arriba, en la barra de herramientas, el desplegable de dispositivos muestra el emulador, por ejemplo *Pixel 9*. Si dice *No Devices*, se crea uno en *Device Manager* ([el emulador](logic_android_teoria.md#el-emulador)).
   - Pulsa **Run**, el triángulo verde de esa barra (**Mayús + F10**). La primera vez tarda: Gradle compila, el emulador arranca y la app se instala.
   - La app se ve a la derecha, en la ventana *Running Devices*.

**Lo importante.**

- El código está en `app/src/main/java/com/example/puertaslogicas/`. En la vista **Android** del panel *Project* se ve como `kotlin+java > com.example.puertaslogicas`.
- **Después de cada cambio se vuelve a pulsar Run**: Android Studio compila e instala la versión nueva. **Stop**, el cuadrado rojo, para la app.

**Comprueba que…** en el emulador sale una pantalla blanca con «Hello Android!».

## Paso 1 · Preparar el proyecto

**Qué se quiere.** Quitar de la plantilla lo que no se va a usar.

**Dónde.** En el panel *Project*, en el paquete `com.example.puertaslogicas`.

**Cómo.** Borra la carpeta `ui` del paquete (clic derecho > *Delete*).

**Lo importante.**

- **`ui` tiene el tema de la plantilla**, y esta app usa sus propios colores.
- **No hay que añadir ninguna librería a mano.** La plantilla ya trae Kotlin, Compose y Material 3. La única que falta, la del ViewModel, la añade Android Studio en el paso 8, cuando hace falta ([librerías y dependencias](logic_android_teoria.md#librerías-y-dependencias)).
- Al borrar `ui`, `MainActivity.kt` se queda en rojo, porque usaba el tema de la plantilla. Se arregla en el paso 5, al cambiar su contenido.

**Comprueba que…** en el panel *Project* ya no está la carpeta `ui`.

## Paso 2 · Las puertas

**Qué se quiere.** Saber qué puertas hay, si usan la entrada B y cómo calcula cada una su salida (R1, R4).

**Dónde.** En un archivo nuevo, `Puerta.kt`: clic derecho en `com.example.puertaslogicas` > *New > Kotlin Class/File*, escribe `Puerta` y elige **Enum class**.

**Cómo.**

```kotlin
package com.example.puertaslogicas

// Las puertas lógicas. Cada una se crea diciendo si usa la entrada B (por defecto, sí),
// y sabe calcular su salida a partir de las dos entradas
enum class Puerta(val usaB: Boolean = true) {
    AND,
    OR,
    NOT(usaB = false),
    XOR;

    fun calcular(a: Boolean, b: Boolean): Boolean = when (this) {
        AND -> a && b
        OR -> a || b
        NOT -> !a
        XOR -> a != b
    }
}
```

**Lo importante.**

- **Una [`enum class`](logic_android_teoria.md#enum-class) es una lista cerrada de valores**: hay cuatro puertas, ni una más. Cada una es un objeto que ya existe, y se usa con su nombre: `Puerta.AND`.
- **La enum tiene un [constructor](logic_android_teoria.md#clases-y-constructores)**, `(val usaB: Boolean = true)`. Cada puerta se crea con su valor:
  - `AND`, `OR` y `XOR` no dicen nada, así que usan el [valor por defecto](logic_android_teoria.md#parámetros-con-valor-por-defecto-y-con-nombre), `true`;
  - `NOT(usaB = false)` lo cambia, con un argumento con nombre.
- **El `;` después de `XOR`** separa la lista de puertas de lo que viene después, la función.
- **`calcular` usa `when (this)`**: `this` es la puerta con la que se llama. En `Puerta.XOR.calcular(true, false)`, `this` es `XOR`, y se ejecuta `a != b`.
- **`when` devuelve un valor** ([`if` y `when` como expresiones](logic_android_teoria.md#if-y-when-como-expresiones)), que es el que devuelve la función: por eso va después de `=`, sin llaves ni `return`.
- **`&&`, `||`, `!` y `!=`** son los [operadores lógicos](logic_android_teoria.md#operadores-lógicos) de Kotlin. XOR no tiene operador propio, pero «distintas» es justo `a != b`.
- **`when` tiene que cubrir todas las puertas.** Si se añade una puerta a la lista y no a `when`, el proyecto no compila.

**Comprueba que…** `Puerta.kt` no tiene nada en rojo.

## Paso 3 · El circuito

**Qué se quiere.** Un objeto con todo lo que hay que dibujar: cuánto valen A y B, qué puerta hay y cuál es la salida (R1, R2, R4).

**Dónde.** En un archivo nuevo, `Circuito.kt` (*New > Kotlin Class/File*, **Data class**).

**Cómo.**

```kotlin
package com.example.puertaslogicas

// El circuito: dos entradas y una puerta. Es todo lo que hay que saber para dibujar la pantalla
data class Circuito(
    val a: Boolean = false,
    val b: Boolean = false,
    val puerta: Puerta = Puerta.AND
) {
    // La salida no se guarda: se calcula cada vez, a partir de las entradas y la puerta
    val salida: Boolean
        get() = puerta.calcular(a, b)
}

// Un Boolean escrito como 1 o 0
fun Boolean.comoBit(): String = if (this) "1" else "0"
```

**Lo importante.**

- **Una [`data class`](logic_android_teoria.md#data-class-y-copy) es una clase para guardar datos.** Kotlin le añade solo:
  - `copy`, que crea una copia cambiando lo que se diga, como `circuito.copy(a = true)`;
  - `equals`, que compara dos circuitos por su contenido;
  - `toString`, que lo escribe como `Circuito(a=true, b=false, puerta=AND)`.
- **Las tres propiedades son `val`** ([`val` y `var`](logic_android_teoria.md#val-y-var)): un circuito no se puede cambiar. Para «cambiarlo», se hace una copia.
- **Las tres tienen valor por defecto**, así que `Circuito()` es el circuito del inicio: 0, 0 y AND (R1).
- **`salida` es una [propiedad calculada](logic_android_teoria.md#propiedades-calculadas).** No guarda nada: su `get()` se ejecuta cada vez que se lee. Si cambia A, la salida ya es otra.
- **`comoBit` es una [función de extensión](logic_android_teoria.md#funciones-de-extensión)**: se escribe fuera de la clase, pero se usa como si fuera de `Boolean`. Por eso se puede escribir `circuito.a.comoBit()`, y dentro de la función `this` es ese `Boolean`.
- **`Circuito` no sabe nada de Android**: es la misma clase que se usaría en un programa de Kotlin por consola. Hace de **estado de la pantalla**: con él se sabe todo lo que se ve.

**Comprueba que…** `Circuito.kt` no tiene nada en rojo.

## Paso 4 · El panel

**Qué se quiere.** Un rectángulo de color, con las esquinas redondeadas y un texto en el centro, que se pueda pulsar o no. Con él se hacen las entradas y la salida, y, de momento, las piezas provisionales del esqueleto (R2, R4).

**Dónde.** En un archivo nuevo, `Panel.kt` (*New > Kotlin Class/File*, **File**).

**Cómo.**

```kotlin
package com.example.puertaslogicas

// Los colores de la app
val ENCENDIDO = Color(0xFF00FF00)   // 1: verde puro, como un LED encendido
val APAGADO = Color(0xFF1B3A1F)     // 0: verde casi negro, como un LED apagado
val GRIS = Color(0xFFCFD8DC)        // las piezas provisionales, mientras se construye la pantalla

// El color de un valor: encendido si es 1, apagado si es 0
fun colorDe(valor: Boolean): Color = if (valor) ENCENDIDO else APAGADO

// Un rectángulo de color con un texto en el centro.
// No guarda nada: recibe lo que tiene que mostrar y, si se puede pulsar, qué hacer al pulsarlo
@Composable
fun Panel(
    texto: String,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Box(
        modifier = modifier
            .background(color, RoundedCornerShape(16.dp))
            .clickable(enabled = onClick != null) { onClick?.invoke() },
        contentAlignment = Alignment.Center
    ) {
        // Sobre un fondo claro, el texto va oscuro para que se lea; sobre uno oscuro, blanco
        Text(
            texto,
            color = if (color.luminance() > 0.5f) Color.Black else Color.White,
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

// Vista previa: Android Studio dibuja el panel sin ejecutar la app (modo Split o Design)
@Preview(widthDp = 160, heightDp = 120)
@Composable
fun PanelPreview() {
    Panel("1", ENCENDIDO, Modifier.fillMaxSize())
}
```

**Lo importante.**

- **Los colores son constantes**, escritos en [hexadecimal](logic_android_teoria.md#color-y-formas): `0xFF00FF00` es opaco (`FF`) y luego rojo (`00`), verde (`FF`, el máximo) y azul (`00`): verde puro. `colorDe` decide el color de un valor en un solo sitio. `GRIS` es para las piezas provisionales del paso 5.
- **El color del texto depende del fondo.** `color.luminance()` dice lo claro que es un color, de 0 (negro) a 1 (blanco). Sobre un fondo claro, como el verde encendido o el gris, el texto va negro; sobre uno oscuro, blanco.
- **`@Composable`** marca una [función composable](logic_android_teoria.md#funciones-composables): una función que dibuja una parte de la pantalla. Su nombre empieza por mayúscula, como `Panel`, `Box` o `Text`.
- **Los parámetros dicen todo lo que el panel necesita**, y no guarda nada más:
  - `texto` y `color`, obligatorios;
  - `modifier`, para que quien lo use diga su tamaño ([`Modifier`](logic_android_teoria.md#modifier));
  - `onClick`, qué hacer al pulsarlo. Es una [lambda](logic_android_teoria.md#lambdas-y-tipos-función) de tipo `(() -> Unit)?`: el `?` dice que [puede ser `null`](logic_android_teoria.md#tipos-que-admiten-null), y `null` significa que no se puede pulsar.
- **Los modificadores se aplican en orden**: primero el fondo de color con su [forma](logic_android_teoria.md#color-y-formas) y después [`clickable`](logic_android_teoria.md#clickable).
  - `clickable(enabled = onClick != null)` solo deja pulsar si hay algo que hacer.
  - `onClick?.invoke()` llama a la lambda solo si no es `null`.
- **[`Box`](logic_android_teoria.md#column-row-y-box)** pone su contenido uno encima de otro; con `contentAlignment = Alignment.Center`, el texto va en el centro.
- **El texto se mide en [`sp`](logic_android_teoria.md#tamaños-dp-y-sp)** y las esquinas en `dp`.
- **`@Preview`** dibuja `PanelPreview` en Android Studio sin ejecutar la app: es la [vista previa](logic_android_teoria.md#la-vista-previa).

**Comprueba que…** con `Panel.kt` abierto y el modo **Split** (arriba a la derecha del editor), la vista previa muestra un rectángulo verde encendido con un 1, en negro. Si no sale, pulsa *Build & Refresh*.

## Paso 5 · El esqueleto de la pantalla

**Qué se quiere.** La pantalla entera, de arriba abajo, con sus cuatro piezas en su sitio: el título, las entradas, las puertas y el resultado (R1). De momento, cada pieza es un panel gris con su nombre, y la pantalla guarda ella misma el circuito, con `remember`.

**Dónde.** En dos archivos nuevos, `PantallaPuertas.kt` y `SelectorPuerta.kt` (*New > Kotlin Class/File*, **File**), y en `MainActivity.kt`, que ya existe.

**Cómo.**

**5.1 · La pantalla y sus piezas, de momento vacías.** En `PantallaPuertas.kt`:

```kotlin
package com.example.puertaslogicas

// La pantalla, de arriba abajo: el título, las entradas, las puertas y el resultado.
// De momento guarda ella misma el circuito
@Composable
fun PantallaPuertas() {
    var circuito by remember { mutableStateOf(Circuito()) }
    Column(
        modifier = Modifier.fillMaxSize().safeDrawingPadding().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Titulo(Modifier.weight(1f))
        Entradas(
            circuito = circuito,
            onA = { circuito = circuito.copy(a = !circuito.a) },
            onB = { circuito = circuito.copy(b = !circuito.b) },
            modifier = Modifier.weight(2f)
        )
        SelectorPuerta(
            puerta = circuito.puerta,
            onPuerta = { circuito = circuito.copy(puerta = it) },
            modifier = Modifier.weight(2f)
        )
        Resultado(circuito, Modifier.weight(2f))
    }
}

// El título de la app. De momento, un panel gris con su nombre
@Composable
fun Titulo(modifier: Modifier = Modifier) {
    Panel("Título", GRIS, modifier.fillMaxWidth())
}

// Las entradas A y B. De momento, un panel gris con su nombre
@Composable
fun Entradas(
    circuito: Circuito,
    onA: () -> Unit,
    onB: () -> Unit,
    modifier: Modifier = Modifier
) {
    Panel("Entradas", GRIS, modifier.fillMaxWidth())
}

// La salida. De momento, un panel gris con su nombre
@Composable
fun Resultado(circuito: Circuito, modifier: Modifier = Modifier) {
    Panel("Resultado", GRIS, modifier.fillMaxWidth())
}

// Vista previa: la pantalla entera. En modo interactivo se puede pulsar y deslizar
@Preview(showSystemUi = true)
@Composable
fun PantallaPuertasPreview() {
    PantallaPuertas()
}
```

**5.2 · El carrusel, de momento solo la puerta que recibe.** En `SelectorPuerta.kt`:

```kotlin
package com.example.puertaslogicas

// La puerta, con su nombre. De momento, un panel gris con el nombre de la puerta que recibe
@Composable
fun SelectorPuerta(
    puerta: Puerta,
    onPuerta: (Puerta) -> Unit,
    modifier: Modifier = Modifier
) {
    Panel(puerta.name, GRIS, modifier.fillMaxWidth())
}
```

**5.3 · La Activity.** Sustituye todo el contenido de `MainActivity.kt` por:

```kotlin
package com.example.puertaslogicas

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                PantallaPuertas()
            }
        }
    }
}
```

**Lo importante.**

- **`PantallaPuertas` se lee como el dibujo de la app**: un título, las entradas, las puertas y el resultado, uno debajo de otro. No dice cómo se dibuja cada uno: eso lo hace cada pieza ([la pantalla en piezas](logic_android_teoria.md#la-pantalla-en-piezas-de-arriba-abajo)).
- **Las piezas ya tienen su firma completa**: qué reciben y a quién avisan. Lo de dentro es provisional, un panel gris con su nombre, y se cambia en los pasos 6 y 7 **sin tocar `PantallaPuertas`**. Los parámetros que aún no se usan, como `onA`, salen en gris: es normal.
- **`var circuito by remember { mutableStateOf(Circuito()) }`** es el estado de la pantalla ([`remember` y `mutableStateOf`](logic_android_teoria.md#remember-y-mutablestateof)).
  - `mutableStateOf` crea un valor que **Compose vigila**: cuando cambia, vuelve a ejecutar la pantalla.
  - `remember` lo **conserva** entre una ejecución y la siguiente; sin él, cada vez se crearía un `Circuito()` nuevo.
  - [`by`](logic_android_teoria.md#by-getvalue-y-setvalue) deja usar `circuito` como una variable normal. Para eso el archivo necesita los `import` de `getValue` y `setValue`: si `by` sale en rojo, **Alt + Intro** sobre él los añade.
- **Cada aviso crea una copia**: `onA = { circuito = circuito.copy(a = !circuito.a) }`. Al asignar un circuito nuevo, Compose redibuja.
- **`{ circuito = circuito.copy(puerta = it) }`**: en una lambda de un solo parámetro, [`it`](logic_android_teoria.md#lambdas-y-tipos-función) es ese parámetro, aquí la puerta de la que avisa el carrusel.
- **El alto se reparte con [`weight`](logic_android_teoria.md#weight).** Los pesos son 1, 2, 2 y 2, que suman 7: el título ocupa 1/7 del alto y los demás, 2/7 cada uno.
- **El tamaño lo decide quien usa la pieza.** `PantallaPuertas` le pasa `Modifier.weight(2f)`, y la pieza lo completa con `modifier.fillMaxWidth()`. `weight` solo se puede poner ahí, en la `Column`: la pieza no sabe dónde está ([`Modifier`](logic_android_teoria.md#modifier)).
- **[`Column`](logic_android_teoria.md#column-row-y-box)** pone las piezas en columna, y `Arrangement.spacedBy(16.dp)` deja 16 dp entre ellas.
- **[`safeDrawingPadding()`](logic_android_teoria.md#safedrawingpadding)** aparta la pantalla de la barra de estado y de la de navegación, que con `enableEdgeToEdge()` quedan encima de la app.
- **`PantallaPuertasPreview`** dibuja la pantalla entera. Con `showSystemUi = true` sale dentro de un móvil, con la barra de estado.
- **`MainActivity`** es la [Activity](logic_android_teoria.md#la-activity): lo primero que abre Android. `setContent` dice qué se dibuja, y [`MaterialTheme`](logic_android_teoria.md#material-3-y-el-tema) le da el tema de Material 3.

**Comprueba que…** con `PantallaPuertas.kt` abierto y el modo **Split**, la vista previa muestra cuatro paneles grises, uno debajo de otro: «Título», «Entradas», «AND» y «Resultado». El título ocupa la mitad que los demás.

![El esqueleto de la pantalla](img/esqueleto.png)

## Paso 6 · Las piezas

**Qué se quiere.** El título, las entradas A y B y la salida, de verdad: A y B cambian al pulsarlas, B desaparece con una puerta que no la usa, y abajo se ve la salida (R1, R2, R4).

**Dónde.** En `PantallaPuertas.kt`.

**Cómo.** Sustituye las funciones provisionales `Titulo`, `Entradas` y `Resultado` por estas. `Entrada` es nueva: una sola entrada, que `Entradas` usa dos veces. `PantallaPuertas` y la vista previa no cambian.

```kotlin
// El título de la app, centrado y sin panel
@Composable
fun Titulo(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        Text("Puertas lógicas", fontSize = 28.sp, fontWeight = FontWeight.Bold)
    }
}

// Las entradas A y B, una al lado de otra. B solo se dibuja si la puerta la usa
@Composable
fun Entradas(
    circuito: Circuito,
    onA: () -> Unit,
    onB: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Entrada(valor = circuito.a, onClick = onA, modifier = Modifier.weight(1f))
        if (circuito.puerta.usaB) {
            Entrada(valor = circuito.b, onClick = onB, modifier = Modifier.weight(1f))
        } else {
            Spacer(Modifier.weight(1f))   // el hueco de B: A sigue a la mitad del ancho
        }
    }
}

// Una entrada: 0 o 1, encendida o apagada. Se pulsa para cambiarla
@Composable
fun Entrada(valor: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Panel(
        texto = valor.comoBit(),
        color = colorDe(valor),
        modifier = modifier.fillMaxHeight(),
        onClick = onClick
    )
}

// La salida: 1 o 0, encendida o apagada, en el centro y a la mitad del ancho, como una entrada
@Composable
fun Resultado(circuito: Circuito, modifier: Modifier = Modifier) {
    Box(modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        Panel(
            texto = circuito.salida.comoBit(),
            color = colorDe(circuito.salida),
            modifier = Modifier.fillMaxWidth(0.5f).fillMaxHeight()
        )
    }
}
```

**Lo importante.**

- **Cada pieza se queda en su nivel.** `Entradas` dice que hay dos entradas, una al lado de otra; cómo es una entrada lo dice `Entrada`. `Entrada` y `Resultado` usan el `Panel` del paso 4.
- **`Entradas` recibe el circuito entero, y a cada `Entrada` le da solo lo que necesita**: su valor y qué hacer al pulsarla. `Entrada` no sabe qué es un circuito.
- **[`Row`](logic_android_teoria.md#column-row-y-box)** pone las entradas una al lado de otra. Cada una tiene `weight(1f)`: la mitad del ancho.
- **`if (circuito.puerta.usaB)`** decide si B se dibuja. Si no, se pone un [`Spacer`](logic_android_teoria.md#spacer), un hueco vacío, con el mismo `weight(1f)`: así A sigue ocupando la mitad y no se estira. La A siempre se dibuja.
- **`Resultado`** pone el panel de la salida en un `Box` que ocupa todo el ancho, con el contenido en el centro. El panel ocupa la mitad del ancho, con [`fillMaxWidth(0.5f)`](logic_android_teoria.md#modifier): mide lo mismo que una entrada.
- **El título es un [`Text`](logic_android_teoria.md#text) dentro de un `Box`**, sin fondo. El `Box` ocupa su parte del alto, y `contentAlignment = Alignment.Center` pone el texto en el centro. A 28 sp cabe también en horizontal, donde 1/7 del alto es poco.

**Comprueba que…** en la vista previa de `PantallaPuertas.kt`:

1. Se ven el título, A y B apagadas con un 0, el panel gris de AND y, abajo, la salida apagada con un 0 (R1).
2. Con **Start Interactive Mode**, al pulsar A se enciende con un 1; la salida sigue en 0. Al pulsar B, se encienden B y la salida (R2, R4).

## Paso 7 · El carrusel de puertas

**Qué se quiere.** Un marco fijo en el centro y, encima, los nombres de las puertas en fila, que se deslizan con el dedo. El nombre del marco se ve en negro y los vecinos en gris, y cuando el carrusel se detiene se avisa de cuál es (R3).

**Dónde.** En `SelectorPuerta.kt`.

**Cómo.** Sustituye todo el contenido de `SelectorPuerta.kt` por:

```kotlin
package com.example.puertaslogicas

// La puerta: un marco en el centro, con su nombre. Se deslizan los nombres, y cuenta el del marco
@Composable
fun SelectorPuerta(puerta: Puerta, onPuerta: (Puerta) -> Unit, modifier: Modifier = Modifier) {
    val carrusel = rememberPagerState(initialPage = puerta.ordinal) { Puerta.entries.size }
    AvisarAlParar(carrusel, onPuerta)
    CarruselDePuertas(carrusel, modifier)
}

// Cada vez que el carrusel se detiene en una puerta, avisa de cuál es
@Composable
fun AvisarAlParar(carrusel: PagerState, onPuerta: (Puerta) -> Unit) {
    LaunchedEffect(carrusel.settledPage) { onPuerta(Puerta.entries[carrusel.settledPage]) }
}

// Un marco fijo en el centro y, por encima, los nombres de las puertas en fila, que se deslizan.
// Cada nombre ocupa el 30 % del ancho, como el marco, y a los lados se ven los vecinos, muy cerca
@Composable
fun CarruselDePuertas(carrusel: PagerState, modifier: Modifier = Modifier) {
    BoxWithConstraints(modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        Marco(Modifier.fillMaxWidth(0.3f).fillMaxHeight())
        HorizontalPager(
            state = carrusel,
            contentPadding = PaddingValues(horizontal = maxWidth * 0.35f),
            modifier = Modifier.fillMaxSize()
        ) { pagina ->
            PaginaPuerta(Puerta.entries[pagina], enElCentro = pagina == carrusel.currentPage)
        }
    }
}

// El marco de la puerta: un borde negro grueso, que no se mueve
@Composable
fun Marco(modifier: Modifier = Modifier) {
    Box(modifier.border(6.dp, Color.Black, RoundedCornerShape(16.dp)))
}

// Una página del carrusel: el nombre de una puerta, en negro si está en el centro y en gris si no
@Composable
fun PaginaPuerta(puerta: Puerta, enElCentro: Boolean) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            puerta.name,
            color = if (enElCentro) Color.Black else Color.Gray,
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

// Vista previa: la puerta sola, empezando en AND. En modo interactivo se puede deslizar
@Preview(widthDp = 360, heightDp = 160)
@Composable
fun SelectorPuertaPreview() {
    SelectorPuerta(Puerta.AND, onPuerta = {}, modifier = Modifier.fillMaxSize())
}
```

**Lo importante.**

- **`SelectorPuerta` mantiene su firma**: recibe la puerta y avisa con `onPuerta`. Por eso `PantallaPuertas` no cambia.
- **Se lee igual que la pantalla, de arriba abajo.** `SelectorPuerta` crea el estado del carrusel y lo da a sus dos piezas:
  - `AvisarAlParar` avisa de la puerta cuando el carrusel se detiene;
  - `CarruselDePuertas` dibuja el `Marco` y, encima, los nombres en fila; cada nombre es una `PaginaPuerta`.
- **`Puerta.entries`** es la lista de las cuatro puertas, en el orden en que se escribieron, y **`puerta.ordinal`** es la posición de una puerta en esa lista: `AND` es 0 y `XOR` es 3 ([`enum class`](logic_android_teoria.md#enum-class)). Así se pasa de una puerta a una página del carrusel y al revés.
- **`rememberPagerState`** crea el estado del carrusel: la página inicial y cuántas páginas hay (`{ Puerta.entries.size }`). Su tipo es `PagerState`, y se pasa a las piezas como cualquier otro parámetro ([`HorizontalPager`](logic_android_teoria.md#horizontalpager)).
- **[`HorizontalPager`](logic_android_teoria.md#horizontalpager)** pone las páginas en fila y las desliza. Su última lambda dibuja cada página: recibe su número (`pagina`) y dibuja la `PaginaPuerta` de su puerta.
- **[`BoxWithConstraints`](logic_android_teoria.md#boxwithconstraints)** es un `Box`: lo que hay dentro va uno encima de otro, primero el marco y después el carrusel. Además, dice cuánto mide el sitio disponible, `maxWidth`.
- **El marco y cada nombre ocupan el 30 % del ancho.** El marco, con `fillMaxWidth(0.3f)`. Cada nombre, porque `contentPadding` deja un 35 % libre a cada lado: 100 − 35 − 35 = 30. En esos lados se ven los nombres vecinos, muy cerca, y se nota que hay que deslizar.
- **`Marco`** es un `Box` vacío con un borde negro de 6 dp y las esquinas redondeadas, con [`border`](logic_android_teoria.md#color-y-formas). No se mueve, porque no está dentro del carrusel.
- **`currentPage` y `settledPage` no son lo mismo.**
  - `currentPage` cambia mientras se desliza: `CarruselDePuertas` la usa para escribir en negro el nombre del marco.
  - `settledPage` cambia solo cuando el carrusel se detiene: `AvisarAlParar` la usa para avisar.
- **[`LaunchedEffect`](logic_android_teoria.md#launchedeffect)`(carrusel.settledPage)`** ejecuta su bloque al aparecer y cada vez que cambia `settledPage`. Así se avisa **una vez** por cada parada, y no en cada paso del deslizamiento.
- **`SelectorPuertaPreview`** dibuja el carrusel solo, sin pantalla ni circuito. `onPuerta = {}` es una lambda que no hace nada: en la vista previa no hay nadie a quien avisar.

**Comprueba que…**

1. En la vista previa de `SelectorPuerta.kt`, AND sale en negro, dentro del marco, y OR en gris a la derecha. En modo interactivo se desliza con el ratón, y el nombre que queda en el marco pasa a negro.
2. En la vista previa de `PantallaPuertas.kt`, en modo interactivo, al pulsar A y deslizar hasta OR, la salida se enciende con un 1. Al deslizar hasta NOT, B desaparece y A no cambia de tamaño (R3, R4).
3. **El giro, en el emulador**, porque la vista previa no gira. Ejecuta la app con **Run**, pulsa A, desliza hasta OR y gira el emulador: **A vuelve a 0, pero la puerta sigue siendo OR.** R5 no se cumple.

¿Por qué se pierde A y no la puerta?

- **A se pierde** porque estaba en `remember`, dentro de la pantalla. Al girar, Android destruye la Activity y con ella la pantalla, y `remember` empieza de nuevo con `Circuito()` ([el giro](logic_android_teoria.md#el-ciclo-de-vida-y-el-giro-de-pantalla)).
- **La puerta se conserva** porque `rememberPagerState` sí guarda su página al girar. Al volver a crearse el carrusel, `AvisarAlParar` avisa de la puerta de esa página, y el circuito nuevo la recibe.

Es decir: **la pantalla no es un buen sitio para guardar el estado**. El paso 8 lo saca de ella.

## Paso 8 · El ViewModel

**Qué se quiere.** Guardar el circuito **fuera de la pantalla**, en una pieza que no se destruye al girar (R5).

**Dónde.** En un archivo nuevo, `CircuitoViewModel.kt` (*New > Kotlin Class/File*, **Class**), y en `PantallaPuertas.kt`.

**Cómo.**

**8.1 · El ViewModel.**

```kotlin
package com.example.puertaslogicas

// Guarda el circuito fuera de la pantalla, para que no se pierda al girar el móvil
class CircuitoViewModel : ViewModel() {

    // Solo el ViewModel lo cambia; la pantalla lo lee como StateFlow
    private val _circuito = MutableStateFlow(Circuito())
    val circuito: StateFlow<Circuito> = _circuito.asStateFlow()

    // Lo que puede pedir la pantalla. Cada cambio pone una copia nueva del circuito
    fun cambiarA() {
        _circuito.update { it.copy(a = !it.a) }
    }

    fun cambiarB() {
        _circuito.update { it.copy(b = !it.b) }
    }

    fun elegirPuerta(puerta: Puerta) {
        _circuito.update { it.copy(puerta = puerta) }
    }
}
```

**8.2 · La pantalla, con el ViewModel.** En `PantallaPuertas.kt` solo cambian `PantallaPuertas` y su vista previa:

```kotlin
// La pantalla, de arriba abajo: el título, las entradas, las puertas y el resultado.
// Dibuja el circuito del ViewModel y le avisa de lo que se pulsa
@Composable
fun PantallaPuertas(viewModel: CircuitoViewModel = viewModel()) {
    val circuito by viewModel.circuito.collectAsState()
    Column(
        modifier = Modifier.fillMaxSize().safeDrawingPadding().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Titulo(Modifier.weight(1f))
        Entradas(
            circuito = circuito,
            onA = viewModel::cambiarA,
            onB = viewModel::cambiarB,
            modifier = Modifier.weight(2f)
        )
        SelectorPuerta(
            puerta = circuito.puerta,
            onPuerta = viewModel::elegirPuerta,
            modifier = Modifier.weight(2f)
        )
        Resultado(circuito, Modifier.weight(2f))
    }
}

// Vista previa: la pantalla entera, con un ViewModel creado solo para ella
@Preview(showSystemUi = true)
@Composable
fun PantallaPuertasPreview() {
    PantallaPuertas(viewModel = CircuitoViewModel())
}
```

Los cambios son solo estos:

| Con `remember` (pasos 5 a 7) | Con el ViewModel (paso 8) |
|---|---|
| `fun PantallaPuertas()` | `fun PantallaPuertas(viewModel: CircuitoViewModel = viewModel())` |
| `var circuito by remember { mutableStateOf(Circuito()) }` | `val circuito by viewModel.circuito.collectAsState()` |
| `onA = { circuito = circuito.copy(a = !circuito.a) }` | `onA = viewModel::cambiarA` |
| `onB = { circuito = circuito.copy(b = !circuito.b) }` | `onB = viewModel::cambiarB` |
| `onPuerta = { circuito = circuito.copy(puerta = it) }` | `onPuerta = viewModel::elegirPuerta` |
| Vista previa: `PantallaPuertas()` | Vista previa: `PantallaPuertas(viewModel = CircuitoViewModel())` |

**La librería del ViewModel.** `viewModel()` sale en rojo, y aquí no basta con un `import`: su **librería** no está en el proyecto. Con el cursor encima, **Alt + Intro** propone *Add dependency on androidx.lifecycle:…*. Al elegirlo, Android Studio añade la librería a los archivos de Gradle, la descarga y escribe el `import` ([librerías y dependencias](logic_android_teoria.md#librerías-y-dependencias)).

`collectAsState` sale en rojo hasta añadir su `import` con **Alt + Intro**; los de `remember` y `mutableStateOf` quedan en gris y se quitan con **Ctrl + Alt + O**.

Las piezas, el marco, el carrusel y los pesos no cambian. **Cambia quién guarda el circuito**, no cómo se dibuja.

**Lo importante.**

- **`class CircuitoViewModel : ViewModel()`** [hereda](logic_android_teoria.md#herencia) de [`ViewModel`](logic_android_teoria.md#el-viewmodel). Android guarda el ViewModel aparte y no lo destruye al girar el móvil; solo al cerrar la pantalla de verdad.
- **Dos propiedades para el mismo circuito**:
  - `_circuito` es un [`MutableStateFlow`](logic_android_teoria.md#stateflow-y-mutablestateflow), que se puede cambiar. Es [`private`](logic_android_teoria.md#private): solo lo ve el ViewModel. El `_` del nombre es la costumbre para «la versión que se puede cambiar».
  - `circuito` es el mismo flujo visto como `StateFlow`, que solo se puede leer. `asStateFlow()` lo convierte. Es lo que ve la pantalla.
- **`update { it.copy(…) }`** cambia el valor del flujo: recibe el circuito actual (`it`) y pone el que devuelve la lambda, una copia con un cambio.
- **Las funciones públicas son lo que la pantalla puede pedir**: `cambiarA()`, `cambiarB()` y `elegirPuerta(puerta)`. Fuera del ViewModel no hay otra forma de cambiar el circuito.
- **`viewModel()`** da el ViewModel de la pantalla: la primera vez lo crea y después, también al girar, devuelve el mismo. Va como **valor por defecto** del parámetro, así que `MainActivity` sigue llamando a `PantallaPuertas()` sin cambiar nada.
- **[`collectAsState()`](logic_android_teoria.md#collectasstate)** convierte el `StateFlow` en estado de Compose: cada vez que el ViewModel pone un circuito nuevo, la pantalla se redibuja. Ahora es `val`: la pantalla ya no asigna el circuito, solo lo lee.
- **La vista previa crea su propio ViewModel**: `PantallaPuertas(viewModel = CircuitoViewModel())`. En la vista previa no hay una Activity que guarde ViewModels, así que se le da uno nuevo en lugar de pedirlo con `viewModel()`.
- **`viewModel::cambiarA`** es una [referencia a una función](logic_android_teoria.md#referencias-a-funciones): se pasa la función sin llamarla, y `Panel` la llamará al pulsarse. Es lo mismo que `{ viewModel.cambiarA() }`.

**Comprueba que…** la vista previa se ve y funciona igual que en el paso 7, y que en el emulador, al pulsar A, deslizar hasta una puerta y girar, **todo sigue igual** (R5):

![La app girada, con A = 1 y XOR](img/girado.png)

## Paso 9 · Probar la app

**Qué se quiere.** Comprobar cada requisito, uno por uno.

**Dónde.** En el [emulador](logic_android_teoria.md#el-emulador).

**Cómo.** Desinstala la app del emulador, ejecútala con **Run** y sigue este orden:

| Nº | Qué se hace | Qué tiene que pasar | Requisito |
|---|---|---|---|
| 1 | Abrir la app | A y B apagadas con un 0, AND en el marco, la salida apagada con un 0 | R1 |
| 2 | Pulsar A | A encendida con un 1; la salida sigue en 0 | R2 |
| 3 | Pulsar B | B encendida con un 1; la salida, encendida con un 1 | R2, R4 |
| 4 | Deslizar hasta XOR | XOR en negro en el marco, y sus vecinas en gris; la salida, apagada con un 0 | R3, R4 |
| 5 | Deslizar hasta NOT | B desaparece y A sigue a la mitad del ancho; la salida, apagada con un 0 | R4 |
| 6 | Girar el emulador con los botones de girar de su barra | Se ve lo mismo, NOT incluida | R5 |
| 7 | Volver a girarlo y deslizar hasta OR | B reaparece, encendida con el 1 que tenía; la salida, encendida | R4, R5 |

## Paso 10 · Generar el APK

**Qué se quiere.** Un archivo que instale la app en cualquier móvil, sin Android Studio (R6).

**Dónde.** En Android Studio: *Build > Generate App Bundles or APKs > Generate APKs*.

**Cómo.**

1. Al terminar, abajo a la derecha sale un aviso con el enlace **locate**. Ábrelo: lleva a la carpeta donde está `app-debug.apk`, el [APK](logic_android_teoria.md#el-apk).
2. Desinstala la app del emulador.
3. Arrastra `app-debug.apk` a la ventana del emulador. Sale un aviso de que se está instalando.
4. Abre la app desde la lista de apps del emulador. No pulses **Run**, porque volvería a instalarla desde Android Studio.

**Comprueba que…** la app instalada desde el APK hace todo lo del paso 9.

---

## Si algo falla

| Lo que pasa | Lo que suele faltar |
|---|---|
| Un nombre en rojo, como `Box`, `dp` o `Color` (`Unresolved reference`) | Su `import`: **Alt + Intro** › **Import** |
| `Unresolved reference 'viewModel'` y Alt + Intro no propone añadir la librería | Añadirla en *File > Project Structure > Dependencies*: **+** › *Library Dependency*, buscar `lifecycle-viewmodel-compose` y **OK** |
| `MainActivity.kt` en rojo, con `PuertasLogicasTheme` o `Greeting` | Sustituir todo su contenido (paso 5.3) |
| `'when' expression must be exhaustive` | Una puerta de la lista sin su línea en `when` (paso 2) |
| Error en `by` que habla de `getValue` o `setValue` | Sus `import`: **Alt + Intro** sobre `by` (paso 5) |
| `Conflicting overloads` | Una pieza escrita dos veces: la provisional del paso 5 sigue en el archivo (pasos 6 y 7) |
| `Val cannot be reassigned` | `var` en `circuito` con `remember` (paso 5), o asignar el circuito en la pantalla con el ViewModel (paso 8) |
| La vista previa no sale | Pulsar *Build & Refresh*, o que el proyecto compile entero |
| Al pulsar no cambia nada | `onClick` en el panel, o que la pantalla lea el circuito del ViewModel con `collectAsState()` |
| Al girar, A vuelve a 0 | La pantalla sigue con `remember`: falta el paso 8 |

## Los archivos del proyecto

El proyecto terminado está en [`puertas-logicas-android-final.zip`](puertas-logicas-android-final.zip). Para abrirlo, descomprímelo y, en Android Studio, elige *File > Open* y la carpeta `puertas-logicas-android-final`.

| Archivo | Capa | Paso | Qué contiene |
|---|---|---|---|
| `gradle/libs.versions.toml` y `app/build.gradle.kts` | — | 8 | La librería del ViewModel, que añade Android Studio |
| `Puerta.kt` | Modelo | 2 | Las puertas y cómo calcula cada una |
| `Circuito.kt` | Modelo | 3 | El circuito y su salida, y `comoBit` |
| `Panel.kt` | Pantalla | 4 | Los colores y el panel, con su vista previa |
| `PantallaPuertas.kt` | Pantalla | 5, 6 y 8 | La pantalla y sus piezas: el título, las entradas y la salida |
| `SelectorPuerta.kt` | Pantalla | 5 y 7 | El marco, el carrusel de puertas y sus piezas |
| `MainActivity.kt` | Pantalla | 5 | La Activity |
| `CircuitoViewModel.kt` | ViewModel | 8 | El ViewModel |
