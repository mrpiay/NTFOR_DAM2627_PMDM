# PMDM · Repaso · Puertas lógicas · práctica en Flutter

**puertas-logicas-flutter** es una calculadora de puertas lógicas: dos entradas, A y B, que valen 0 o 1, una puerta que se elige deslizando y, abajo, la salida: lo que da la puerta con esas entradas.

| Al abrir la app | Con A = 1 y la puerta XOR | Con la puerta NOT |
|---|---|---|
| ![Al abrir](img/inicio.png) | ![XOR](img/xor.png) | ![NOT](img/not.png) |

Es una app pequeña, de siete archivos, pero tiene todo lo que tiene una app de Flutter bien hecha:

- un **modelo** con clases de Dart;
- un **ViewModel** que guarda el estado;
- una **pantalla** de widgets que solo dibuja.

Esta práctica sirve, sobre todo, para entender **cómo se conectan esas tres capas**: qué pasa, pieza a pieza, desde que se pulsa un panel hasta que cambia lo que se ve.

## Con qué se hace

| Herramienta | Para qué |
|---|---|
| [Visual Studio Code](logic_flutter_teoria.md#visual-studio-code) con la extensión [Flutter](logic_flutter_teoria.md#la-extensión-flutter) | El editor: se escribe el código, se ejecuta la app y se ven los errores |
| [Dart](logic_flutter_teoria.md#2-dart) | El lenguaje en el que está escrita la app |
| [Flutter](logic_flutter_teoria.md#3-flutter) y [Material 3](logic_flutter_teoria.md#material-3-y-materialapp) | La forma de hacer la pantalla, con widgets de Dart, y sus componentes |
| La [terminal](logic_flutter_teoria.md#la-terminal-y-la-orden-flutter) y la orden `flutter` | Crea el proyecto, descarga los paquetes, analiza el código y genera el APK y la versión web |
| [GitHub](https://github.com) | Guarda los archivos de la versión web y los publica en una dirección |
| El [emulador](logic_flutter_teoria.md#el-emulador) | Un móvil Android dentro del ordenador, para probar la app |

## Cómo se lee esta práctica

La **Parte 1** cuenta qué hace la app y cómo está pensada, sin programar nada. Conviene leerla entera antes de empezar: los pasos de la Parte 2 tienen sentido cuando se sabe adónde se va.

Cada paso de la **Parte 2** explica lo mismo:

- **Qué se quiere:** el requisito que cumple el paso.
- **Dónde:** en qué archivo o en qué ventana se trabaja.
- **Cómo:** el código o lo que se hace y, debajo, **lo importante**.
- **Comprueba que…:** cómo se sabe que el paso está bien.

Cada palabra técnica enlaza, la primera vez que aparece, con su explicación en la [teoría](logic_flutter_teoria.md). Aquí se explica **por qué se usa**; allí, **qué es**.

**Cada pieza de la pantalla trae su vista previa** (pasos 4 a 8): lo que se añade se ve en VS Code al momento, sin ejecutar la app ([la vista previa de widgets](logic_flutter_teoria.md#la-vista-previa-de-widgets)). El emulador queda para lo que la vista previa no puede hacer, como girar el móvil.

**El código de los pasos no lleva los `import`.** Nadie se los sabe de memoria: VS Code los escribe a medida que hacen falta. Al escribir o pegar un nombre que el archivo aún no conoce, como `Puerta`, `Container` o `ChangeNotifier`, sale en rojo. Con el cursor encima se pulsa **Ctrl + .** › **Import library…**, y VS Code añade la línea al principio del archivo ([librerías e import](logic_flutter_teoria.md#librerías-e-import)). Para los widgets, se elige `package:material_ui/material_ui.dart`. Los `import` que sobran salen subrayados y se quitan con **Mayús + Alt + O**.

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
  - [Paso 11 · Publicar la app en la web](#paso-11--publicar-la-app-en-la-web)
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

Una puerta lógica recibe valores de 0 o 1 y da otro ([operadores lógicos](logic_flutter_teoria.md#operadores-lógicos)):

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

Lo que tiene que hacer la app son sus [requisitos](logic_flutter_teoria.md#requisitos-y-decisiones-de-diseño):

| | Requisito |
|---|---|
| **R1** | Al abrir la app, A y B valen 0 y la puerta es AND: la salida es 0 |
| **R2** | Al pulsar A o B, su valor cambia de 0 a 1 o de 1 a 0. El panel se ve encendido si vale 1 y apagado si vale 0 |
| **R3** | Los nombres de las puertas se deslizan horizontalmente; la que queda en el marco del centro se ve en negro y es la que se usa |
| **R4** | Abajo se ve la salida, encendida o apagada según su valor. Con NOT, que no usa B, la entrada B no se ve, y A sigue ocupando la mitad del ancho |
| **R5** | Al girar el móvil no se pierde nada: ni las entradas ni la puerta |
| **R6** | La app se puede instalar en cualquier móvil Android sin el entorno de desarrollo |

## 2. Qué necesita cada requisito

Antes de programar, cada requisito se dice en palabras técnicas, y de ahí sale qué pieza lo hace.

| Requisito | Qué necesita, en palabras técnicas | Con qué se hace | Paso |
|---|---|---|---|
| R1, R4 | Saber qué puertas hay y cómo calcula cada una | Un [`enum`](logic_flutter_teoria.md#enum) con una función que usa [`switch`](logic_flutter_teoria.md#el-operador--y-switch-como-expresiones) | 2 |
| R1, R2, R4 | Un objeto con todo lo que hay que dibujar: A, B, la puerta y la salida | Una [clase](logic_flutter_teoria.md#clases-y-constructores) con [getters](logic_flutter_teoria.md#getters-propiedades-calculadas) y `copyWith` | 3 |
| R2, R4 | Un rectángulo de color con un texto que se lea sobre él, y que se pueda pulsar | Un [`StatelessWidget`](logic_flutter_teoria.md#statelesswidget) con [`Container`](logic_flutter_teoria.md#container-y-boxdecoration), [la luminancia](logic_flutter_teoria.md#los-colores) y [`GestureDetector`](logic_flutter_teoria.md#gesturedetector) | 4 |
| R1 a R4 | La pantalla dividida en cuatro piezas con nombre, una debajo de otra, que se reparten el alto | [La pantalla en piezas](logic_flutter_teoria.md#la-pantalla-en-piezas-de-arriba-abajo), con [`Column`](logic_flutter_teoria.md#column-row-y-center) y [`Expanded`](logic_flutter_teoria.md#expanded) | 5 |
| R2 a R4 | Que la pantalla se redibuje sola cuando cambian los datos | El [estado](logic_flutter_teoria.md#el-estado-y-la-reconstrucción): [`setState`](logic_flutter_teoria.md#statefulwidget-y-setstate) | 5 |
| R2, R4 | Las entradas, una al lado de otra; B solo si la puerta la usa, y la salida centrada, a la mitad del ancho | [`Row`](logic_flutter_teoria.md#column-row-y-center), un `if` con [`Spacer`](logic_flutter_teoria.md#spacer) y [`FractionallySizedBox`](logic_flutter_teoria.md#fractionallysizedbox) | 6 |
| R3 | Un marco fijo y, encima, nombres que se deslizan; saber cuál queda en el centro | [`Stack`](logic_flutter_teoria.md#stack), un [borde](logic_flutter_teoria.md#container-y-boxdecoration), [`PageView`](logic_flutter_teoria.md#pageview-y-pagecontroller) y su `PageController`, en un [`StatefulWidget`](logic_flutter_teoria.md#statefulwidget-y-setstate) | 7 |
| R5 | Que el giro no borre el estado | En Flutter, el [giro no destruye la pantalla](logic_flutter_teoria.md#el-giro-de-pantalla-en-flutter) | 7 |
| R2 a R4 | Sacar el estado de la pantalla, a su propia capa | El [ViewModel](logic_flutter_teoria.md#el-viewmodel), con [`ChangeNotifier`](logic_flutter_teoria.md#changenotifier-y-notifylisteners) y [`ListenableBuilder`](logic_flutter_teoria.md#listenablebuilder) | 8 |
| R6 | Un archivo instalable | El [APK](logic_flutter_teoria.md#el-apk) | 10 |

## 3. Las capas: quién sabe qué

El código se reparte en tres [capas](logic_flutter_teoria.md#las-capas). Cada una tiene un solo trabajo y **solo conoce la de debajo**.

```
┌──────────────────────────────────────────────────────────────┐
│ PANTALLA (widgets de Flutter)                   pasos 4 a 8  │
│   main.dart               arranca la app                     │
│   pantalla_puertas.dart   la pantalla y sus piezas           │
│   selector_puerta.dart    el marco y el carrusel de puertas  │
│   panel.dart              un rectángulo de color con texto   │
└───────────────┬─────────────────────────────▲────────────────┘
                │ avisa: cambiarA(),          │ entrega el circuito
                │ cambiarB(), elegirPuerta()  │ (getter circuito)
                │                             │ y avisa de cada cambio
┌───────────────▼─────────────────────────────┴────────────────┐
│ VIEWMODEL                                       paso 8       │
│   circuito_view_model.dart   guarda el circuito y lo cambia  │
└───────────────┬──────────────────────────────────────────────┘
                │ crea copias de Circuito
┌───────────────▼──────────────────────────────────────────────┐
│ MODELO (Dart, sin Flutter)                      pasos 2 y 3  │
│   puerta.dart     las puertas y cómo calcula cada una        │
│   circuito.dart   A, B y la puerta; la salida                │
└──────────────────────────────────────────────────────────────┘
```

Lo que sabe y lo que no sabe cada pieza:

| Pieza | Capa | Lo que sabe | Lo que **no** sabe |
|---|---|---|---|
| `Puerta` | Modelo | Qué puertas hay, si usan B y cómo calcula cada una | Que hay una pantalla, colores o paneles |
| `Circuito` | Modelo | Cuánto valen A y B, qué puerta hay y cuál es la salida | Quién lo cambia ni cómo se dibuja |
| `CircuitoViewModel` | ViewModel | Cuál es el circuito ahora, cómo cambiarlo y que tiene que avisar | Que se dibuja con paneles o qué colores hay |
| `PantallaPuertas` | Pantalla | Qué piezas hay, en qué orden y cuánto alto ocupa cada una. Da a cada pieza el circuito y a quién avisar | Cómo se dibuja cada pieza por dentro |
| `Titulo`, `Entradas`, `Entrada` y `Resultado` | Pantalla | Cómo se dibuja su parte: qué paneles hay, con qué texto y qué color | Quién guarda el circuito ni qué pasa al pulsar: solo avisan |
| `SelectorPuerta` | Pantalla | Cómo se deslizan los nombres de las puertas y cuál queda en el marco | Qué pasa cuando se elige una: solo avisa |
| `Panel` | Pantalla | Dibujar un rectángulo de color con un texto que se lea sobre él | Qué es un circuito o una puerta: recibe el texto hecho |

Los `import` que VS Code va añadiendo a cada archivo lo confirman:

- `puerta.dart` no importa nada, y `circuito.dart` solo importa `puerta.dart`: son Dart puro, sin Flutter.
- `circuito_view_model.dart` importa el modelo y `material_ui`, pero solo para `ChangeNotifier`: no usa ningún widget.
- Solo los archivos de la pantalla usan widgets.

Por eso **el modelo se puede cambiar sin tocar la pantalla**, y al revés. Por ejemplo, para añadir la puerta NAND basta con una línea más en la lista de `Puerta` y otra en su `switch`: el carrusel y la salida la incluyen solos.

## 4. La conexión entre capas

Es la parte más importante de la práctica. Se sigue, pieza a pieza, qué pasa en tres momentos: al pulsar un panel, al deslizar una puerta y al girar el móvil.

### Al pulsar el panel A (R2)

Se parte del inicio: A = 0, B = 0, puerta AND.

**1 · `Panel` recibe el toque.** Lo que tiene que hacer le llega de arriba, de pieza en pieza. Cada una lo pasa a la siguiente sin saber qué hace:

```
PantallaPuertas   Entradas(…, onA: viewModel.cambiarA)
 └─ Entradas      Entrada(…, onTap: onA)
     └─ Entrada   Panel(…, onTap: onTap)
         └─ Panel GestureDetector(onTap: onTap, …)
```

El [`GestureDetector`](logic_flutter_teoria.md#gesturedetector) de `Panel` llama a la función que recibió al pulsar: es `viewModel.cambiarA`.

**2 · El ViewModel cambia el circuito y avisa.** `cambiarA()` no modifica el circuito que hay: crea una **copia** con `a` cambiado, la pone en su lugar y avisa con `notifyListeners()`.

```dart
_circuito = _circuito.copyWith(a: !_circuito.a);
//   antes:    Circuito(a: false, b: false, puerta: Puerta.and)
//   la copia: Circuito(a: true,  b: false, puerta: Puerta.and)
notifyListeners();
```

**3 · `ListenableBuilder` recibe el aviso.** La pantalla escucha al ViewModel con un [`ListenableBuilder`](logic_flutter_teoria.md#listenablebuilder): cada vez que el ViewModel avisa, vuelve a ejecutar su `builder`.

```dart
ListenableBuilder(
  listenable: viewModel,
  builder: (context, child) {
    final circuito = viewModel.circuito;
```

**4 · Flutter vuelve a construir las piezas.** El `builder` lee el circuito nuevo y crea otra vez las piezas que lo reciben: es la [reconstrucción](logic_flutter_teoria.md#el-estado-y-la-reconstrucción). Cada pieza calcula de nuevo su panel:

| Pieza | Lo que se calcula | Antes | Después |
|---|---|---|---|
| `Entrada` de A | `valor.comoBit()`, con `valor: circuito.a` | `'0'` | `'1'` |
| `Entrada` de A | `colorDe(valor)` | `apagado` | `encendido` |
| `Resultado` | `circuito.salida`, es decir, `Puerta.and.calcular(true, false)` | `false` | `false` |
| `Resultado` | `circuito.salida.comoBit()` | `'0'` | `'0'` |
| `Resultado` | `colorDe(circuito.salida)` | `apagado` | `apagado` |

**5 · Se ve el cambio.** El panel A se enciende con un 1. La salida sigue apagada, con un 0, porque 1 AND 0 es 0.

Nadie ha dicho «enciende el panel A». La pantalla **siempre dibuja lo que dice el circuito**: para cambiar lo que se ve, se cambia el circuito.

### Al deslizar hasta otra puerta (R3, R4)

**1 · El carrusel cambia de página.** `SelectorPuerta` tiene un marco fijo y, encima, un [`PageView`](logic_flutter_teoria.md#pageview-y-pagecontroller) con los nombres. Cuando otro nombre pasa a estar en el centro, más de la mitad, ejecuta su `onPageChanged`, que es el método `_avisar`, con el número de esa página:

```dart
onPageChanged: _avisar,
…
void _avisar(int pagina) => widget.onPuerta(Puerta.values[pagina]);
```

**2 · El ViewModel cambia el circuito.** `onPuerta` es `viewModel.elegirPuerta`, que pone una copia con la puerta nueva, `_circuito.copyWith(puerta: puerta)`, y avisa.

**3 · La pantalla se reconstruye.**

- `SelectorPuerta` recibe la puerta nueva en `widget.puerta`, y a cada `PaginaPuerta` le dice si es la elegida: `elegida: Puerta.values[pagina] == widget.puerta`. La elegida se escribe en negro, y las demás en gris.
- Si la puerta es NOT, `circuito.puerta.usaB` es `false`: `Entradas` no crea la entrada B, sino un `Spacer`, un hueco del mismo ancho, y A sigue a la mitad. `Resultado` muestra `circuito.salida`, que con NOT solo depende de A.

El carrusel tiene **su propio estado**, la página en la que está, en su `PageController`. Pero **no decide** qué puerta usa el circuito, ni siquiera cuál se escribe en negro: solo avisa. Quien lo decide es el ViewModel.

### Al girar el móvil (R5)

**1 · Flutter no destruye la pantalla.** En Android, una app de Compose destruye la ventana al girar y la vuelve a crear. Una app de Flutter, no: su manifiesto le dice a Android que ella misma se encarga del giro ([el giro en Flutter](logic_flutter_teoria.md#el-giro-de-pantalla-en-flutter)).

**2 · Flutter reconstruye con el nuevo tamaño.** Los widgets se vuelven a construir para el ancho y el alto nuevos, pero los objetos que guardan el estado siguen siendo los mismos:

- el `CircuitoViewModel`, creado en `main`, con el circuito;
- el estado de `SelectorPuerta`, con su `PageController` en la misma página.

**3 · Se ve lo mismo, en horizontal.** `Expanded` reparte el nuevo alto en la misma proporción.

### El dibujo completo: el flujo unidireccional

Los tres recorridos tienen la misma forma, el [flujo unidireccional de datos](logic_flutter_teoria.md#el-flujo-unidireccional-de-datos):

```
               ┌──────────────────────────┐
               │  CircuitoViewModel       │
               │  _circuito: Circuito     │
               └───▲──────────────────┬───┘
  los eventos      │                  │   el estado
  SUBEN            │                  │   BAJA
  cambiarA()       │                  │   notifyListeners()
  cambiarB()       │                  │   → ListenableBuilder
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

Lo mismo pasa dentro de la pantalla: `PantallaPuertas` da a cada pieza lo que tiene que mostrar, y las piezas avisan con `onA`, `onB` y `onPuerta`. Es [elevar el estado](logic_flutter_teoria.md#elevar-el-estado).

## 5. Decisiones de diseño

| Decisión | Por qué |
|---|---|
| La salida es un **getter** (`get`), no un valor guardado | Se calcula cada vez a partir de A, B y la puerta, así que nunca puede quedar desfasada |
| `Circuito` tiene sus propiedades **`final`**, y cada cambio es una copia con **`copyWith`** | Nadie puede cambiar un circuito por dentro. Dart no escribe `copyWith` solo, así que se escribe a mano: es una función corta |
| Las puertas son un **`enum`**, y `usaB` va en su **constructor** | Cada puerta es un valor fijo con sus datos. Para añadir una puerta basta con añadirla a la lista y al `switch`. Si falta en el `switch`, la app no compila: no se puede olvidar |
| `_circuito` es **privado**, y hacia fuera solo se ve el getter `circuito` | Solo el ViewModel puede cambiar el circuito. La pantalla puede leerlo, pero no cambiarlo |
| **La pantalla se divide en piezas con nombre**: `Titulo`, `Entradas`, `SelectorPuerta` y `Resultado`. Cada clase se queda en un solo nivel | `PantallaPuertas` se lee como el dibujo de la app, de arriba abajo, sin detalles. Cada pieza se entiende sola, tiene su vista previa y se cambia sin tocar las demás |
| **Un solo widget `Panel`** para las entradas y la salida | Las tres son lo mismo: un rectángulo de color con un texto. `Panel` no guarda nada: recibe lo que muestra y, si se puede pulsar, qué hacer. El título no es un panel: es solo un texto |
| El alto se reparte con **`Expanded`** (`flex` 1, 2, 2 y 2) | El título y cada fila de paneles ocupan una parte del alto, sea cual sea el tamaño de la pantalla, también en horizontal |
| Los colores, **en constantes**, en un solo sitio, y como un LED: encendido y apagado | Si cambia un color, se cambia en una línea, y se ve qué significa cada uno. El texto del panel se pone negro o blanco según lo claro que sea el fondo, así se lee siempre |
| El ViewModel se crea **en `main`**, una sola vez | Así hay un solo circuito para toda la app, y ninguna reconstrucción crea otro |
| Con NOT, **B no se dibuja**, y en su sitio queda un hueco | Lo que no cuenta no se ve. B conserva su valor en el circuito, y al volver a otra puerta reaparece con él. El hueco hace que A no cambie de tamaño |
| **La puerta es un marco fijo**, y lo que se desliza son los nombres | Siempre hay una sola puerta, la del marco. Los nombres vecinos, en gris y muy cerca, dicen que hay más y que se pueden deslizar |

---

# Parte 2 · Implementación

Primero va el **modelo**, que no depende de nada (pasos 2 y 3), y el panel, el ladrillo de toda la pantalla (paso 4).

La pantalla se construye **de arriba abajo**, por niveles ([la pantalla en piezas](logic_flutter_teoria.md#la-pantalla-en-piezas-de-arriba-abajo)):

| Paso | Nivel | Qué se ve en la vista previa |
|---|---|---|
| 5 | **El esqueleto**: la pantalla con sus cuatro piezas, que de momento son paneles grises con su nombre | Cuatro paneles, uno debajo de otro |
| 6 | **Las piezas**: el título, las entradas y el resultado de verdad | La app, menos el carrusel |
| 7 | **El detalle**: el marco y el carrusel de puertas | La app entera |

Así, cada paso cambia **un solo nivel**, y lo de arriba ya no se toca: la pantalla del paso 5 se queda como está.

La pantalla guarda primero el circuito ella misma, con [`setState`](logic_flutter_teoria.md#statefulwidget-y-setstate). El paso 8 lo saca de ella, a un ViewModel.

## Paso 0 · Crear el proyecto

**Qué se quiere.** Un proyecto nuevo de Flutter, que se ejecute en el emulador y en Chrome.

**Dónde.** En una [terminal](logic_flutter_teoria.md#la-terminal-y-la-orden-flutter), dentro de `C:\dam2627\pmdm`, la carpeta de los proyectos de PMDM.

**Cómo.**

1. Abre una terminal en VS Code, con *Terminal > New Terminal*, y entra en la carpeta de los proyectos:

   ```
   cd C:\dam2627\pmdm
   ```

2. Crea el proyecto:

   ```
   flutter create --project-name puertas_logicas --org com.example --platforms android,web puertas-logicas-flutter
   ```

3. Ábrelo en VS Code: *File > Open Folder* y la carpeta `puertas-logicas-flutter`.
4. Elige el emulador como dispositivo:
   - Abajo a la derecha, en la barra de estado, se ve el dispositivo elegido. Al pulsarlo se abre la lista: elige el emulador. Si está apagado, al elegirlo arranca.
   - Si no hay ninguno, se crea en el *Device Manager* de Android Studio ([el emulador](logic_flutter_teoria.md#el-emulador)).
   - También se puede elegir **Chrome**: la app se abre en una ventana del navegador, sin emulador ([Flutter en Chrome](logic_flutter_teoria.md#flutter-en-chrome)).
5. Ejecuta la app con *Run > Start Debugging* (**F5**). La primera vez tarda: Flutter compila y la app se instala.
   - La app se ve en la ventana del emulador.
   - Arriba aparece una barra pequeña con los botones de la app en marcha: recargar, reiniciar y parar.

**Lo importante.**

- **La orden de crear, pieza a pieza**, de izquierda a derecha:

  | Pieza | Qué dice |
  |---|---|
  | `flutter create` | Crea un proyecto nuevo, copiando la plantilla de Flutter |
  | `--project-name puertas_logicas` | El nombre del **paquete**: el proyecto es un [paquete de Dart](logic_flutter_teoria.md#el-proyecto-también-es-un-paquete), y este es su nombre. Queda en la primera línea de `pubspec.yaml` (`name: puertas_logicas`), en los `import` de los archivos de `lib/` (`package:puertas_logicas/puerta.dart`) y en el identificador de la app. Solo admite minúsculas, cifras y `_` |
  | `--org com.example` | La organización: el principio del identificador de la app en Android. Con el nombre del paquete detrás, queda `com.example.puertas_logicas`, que distingue la app de cualquier otra en el móvil |
  | `--platforms android,web` | Para qué sistemas se crea: Android y la web, la de Chrome. Van separados por una coma, **sin espacios** |
  | `puertas-logicas-flutter` | La carpeta que se crea, dentro de la carpeta en la que está la terminal |

- **Las opciones empiezan por `--`** y van antes de la carpeta. Su orden entre ellas da igual ([la orden flutter](logic_flutter_teoria.md#la-terminal-y-la-orden-flutter)).
- **La carpeta y el nombre del paquete no son iguales.** El paquete es `puertas_logicas`, con `_`; la carpeta es `puertas-logicas-flutter`, como el programa. Sin `--project-name`, Flutter tomaría el nombre de la carpeta, que lleva `-`, y no podría crear el proyecto.
- **Mientras la app está en marcha, basta con guardar**: el cambio llega solo al emulador (se ve en el paso 7). **Mayús + F5**, o el cuadrado rojo de la barra, para la app.
- El código está en `lib/`. La plantilla trae un único archivo, `main.dart`, con una app de ejemplo: un contador.

**Comprueba que…** en el emulador sale la app de ejemplo, con un contador y un botón **+** que lo aumenta.

## Paso 1 · Preparar el proyecto

**Qué se quiere.** Dejar el proyecto listo: saber qué paquetes trae, quitar lo que no se va a usar y darle a la app su nombre.

**Dónde.** En tres sitios del proyecto:

| Archivo o carpeta | Qué se hace |
|---|---|
| `pubspec.yaml` | Se mira: no hay que añadir nada |
| `test/` | Se borra |
| `android/app/src/main/AndroidManifest.xml` | Se cambia el nombre de la app |

**Cómo.**

**1.1 · Los paquetes.** Abre [`pubspec.yaml`](logic_flutter_teoria.md#pubspecyaml-y-los-paquetes). En `dependencies` ya está `material_ui`, el paquete con los widgets de Material. **No hay que añadir nada**: `ChangeNotifier` y `ListenableBuilder`, que hacen falta en el paso 8, vienen con Flutter.

**1.2 · La carpeta `test`.** Bórrala (clic derecho > *Delete*). Tiene una prueba del contador de la plantilla, que va a desaparecer.

**1.3 · El nombre de la app.** En `AndroidManifest.xml`, cambia `android:label="puertas_logicas"` por:

```xml
android:label="puertas-logicas-flutter"
```

**Lo importante.**

- **`pubspec.yaml` es el archivo de configuración del proyecto**: su nombre, la versión de Dart y los paquetes que usa.
- Si se añadiera un paquete, habría que ejecutar `flutter pub get`, o guardar el archivo en VS Code, que lo hace solo.
- **`android:label`** es el nombre que se ve debajo del icono de la app en el móvil.

**Comprueba que…** en la pestaña **Problems** de VS Code (*View > Problems*) no hay errores.

## Paso 2 · Las puertas

**Qué se quiere.** Saber qué puertas hay, si usan la entrada B y cómo calcula cada una su salida (R1, R4).

**Dónde.** En un archivo nuevo, `lib/puerta.dart`: clic derecho en la carpeta `lib` > *New File*, y escribe `puerta.dart`.

**Cómo.**

```dart
// Las puertas lógicas. Cada una se crea diciendo si usa la entrada B (por defecto, sí),
// y sabe calcular su salida a partir de las dos entradas
enum Puerta {
  and,
  or,
  not(usaB: false),
  xor;

  const Puerta({this.usaB = true});

  final bool usaB;

  // El nombre que se ve en la pantalla: AND, OR, NOT o XOR
  String get nombre => name.toUpperCase();

  bool calcular(bool a, bool b) => switch (this) {
    Puerta.and => a && b,
    Puerta.or => a || b,
    Puerta.not => !a,
    Puerta.xor => a != b,
  };
}
```

**Lo importante.**

- **Un [`enum`](logic_flutter_teoria.md#enum) es una lista cerrada de valores**: hay cuatro puertas, ni una más. Cada una es un objeto que ya existe, y se usa con su nombre: `Puerta.and`.
- **Los valores van en minúscula**, como manda el estilo de Dart, y `nombre` los da en mayúsculas para la pantalla: `Puerta.xor.nombre` es `'XOR'`.
- **El enum tiene un [constructor](logic_flutter_teoria.md#clases-y-constructores)**, `const Puerta({this.usaB = true})`, y una propiedad, `final bool usaB`. Cada puerta se crea con su valor:
  - `and`, `or` y `xor` no dicen nada, así que usan el [valor por defecto](logic_flutter_teoria.md#parámetros-con-nombre-required-y-valor-por-defecto), `true`;
  - `not(usaB: false)` lo cambia, con un argumento con nombre.
- **El `;` después de `xor`** separa la lista de puertas de lo que viene después.
- **`calcular` usa `switch (this)`**: `this` es la puerta con la que se llama. En `Puerta.xor.calcular(true, false)`, `this` es `xor`, y se ejecuta `a != b`.
- **El `switch` devuelve un valor** ([`?:` y `switch` como expresiones](logic_flutter_teoria.md#el-operador--y-switch-como-expresiones)), que es el que devuelve la función: por eso va después de `=>`, sin llaves ni `return`.
- **`&&`, `||`, `!` y `!=`** son los [operadores lógicos](logic_flutter_teoria.md#operadores-lógicos) de Dart. XOR no tiene operador propio, pero «distintas» es justo `a != b`.
- **El `switch` tiene que cubrir todas las puertas.** Si se añade una puerta a la lista y no al `switch`, la app no compila.

**Comprueba que…** `puerta.dart` no tiene nada subrayado en rojo.

## Paso 3 · El circuito

**Qué se quiere.** Un objeto con todo lo que hay que dibujar: cuánto valen A y B, qué puerta hay y cuál es la salida (R1, R2, R4).

**Dónde.** En un archivo nuevo, `lib/circuito.dart`.

**Cómo.**

```dart
// El circuito: dos entradas y una puerta. Es todo lo que hay que saber para dibujar la pantalla
class Circuito {
  const Circuito({this.a = false, this.b = false, this.puerta = Puerta.and});

  final bool a;
  final bool b;
  final Puerta puerta;

  // La salida no se guarda: se calcula cada vez, a partir de las entradas y la puerta
  bool get salida => puerta.calcular(a, b);

  // Una copia del circuito, cambiando solo lo que se indique
  Circuito copyWith({bool? a, bool? b, Puerta? puerta}) =>
      Circuito(a: a ?? this.a, b: b ?? this.b, puerta: puerta ?? this.puerta);
}

// Un bool escrito como 1 o 0
extension Bit on bool {
  String comoBit() => this ? '1' : '0';
}
```

**Lo importante.**

- **`Puerta` está en otro archivo**: sale en rojo hasta que **Ctrl + .** añade `import 'puerta.dart';` ([`import`](logic_flutter_teoria.md#librerías-e-import)).
- **El constructor tiene [parámetros con nombre](logic_flutter_teoria.md#parámetros-con-nombre-required-y-valor-por-defecto)**, entre llaves, y los tres tienen valor por defecto. Así, `Circuito()` es el circuito del inicio: 0, 0 y AND (R1), y `Circuito(a: true)` cambia solo A.
- **`this.a` en el constructor** guarda el argumento en la propiedad `a`, sin escribir nada más.
- **Las tres propiedades son [`final`](logic_flutter_teoria.md#var-final-y-const)**: un circuito no se puede cambiar. Para «cambiarlo», se hace una copia.
- **`const` delante del constructor** permite crear circuitos constantes, como `const Circuito()`, que Dart crea una sola vez.
- **`salida` es un [getter](logic_flutter_teoria.md#getters-propiedades-calculadas).** No guarda nada: su `get` se ejecuta cada vez que se lee. Si cambia A, la salida ya es otra.
- **`copyWith` hace la copia.** Recibe lo que cambia, todo opcional y [con `?`](logic_flutter_teoria.md#tipos-que-admiten-null): si no se da, es `null`, y `a ?? this.a` usa entonces el valor de ahora. `circuito.copyWith(a: true)` es otro circuito, igual salvo A.
- **`comoBit` es un [método de extensión](logic_flutter_teoria.md#métodos-de-extensión)**: se escribe fuera de la clase, en `extension Bit on bool`, pero se usa como si fuera de `bool`. Por eso se puede escribir `circuito.a.comoBit()`, y dentro `this` es ese `bool`.
- **`Circuito` no sabe nada de Flutter**: es la misma clase que se usaría en un programa de Dart por consola. Hace de **estado de la pantalla**: con él se sabe todo lo que se ve.

**Comprueba que…** `circuito.dart` no tiene nada subrayado en rojo.

## Paso 4 · El panel

**Qué se quiere.** Un rectángulo de color, con las esquinas redondeadas y un texto en el centro, que se pueda pulsar o no. Con él se hacen las entradas y la salida, y, de momento, las piezas provisionales del esqueleto (R2, R4).

**Dónde.** En un archivo nuevo, `lib/panel.dart`.

**Cómo.**

```dart
// Los colores de la app
const encendido = Color(0xFF00FF00); // 1: verde puro, como un LED encendido
const apagado = Color(0xFF1B3A1F); // 0: verde casi negro, como un LED apagado
const gris = Color(
  0xFFCFD8DC,
); // las piezas provisionales, mientras se construye la pantalla

// El color de un valor: encendido si es 1, apagado si es 0
Color colorDe(bool valor) => valor ? encendido : apagado;

// Un rectángulo de color con un texto en el centro.
// No guarda nada: recibe lo que tiene que mostrar y, si se puede pulsar, qué hacer al pulsarlo
class Panel extends StatelessWidget {
  const Panel({
    super.key,
    required this.texto,
    required this.color,
    this.onTap,
  });

  final String texto;
  final Color color;
  final VoidCallback? onTap;

  @override
  Widget build(BuildContext context) {
    return GestureDetector(
      onTap: onTap,
      child: Container(
        alignment: Alignment.center,
        decoration: BoxDecoration(
          color: color,
          borderRadius: BorderRadius.circular(16),
        ),
        // Sobre un fondo claro, el texto va oscuro para que se lea; sobre uno oscuro, blanco
        child: Text(
          texto,
          style: TextStyle(
            color: color.computeLuminance() > 0.5 ? Colors.black : Colors.white,
            fontSize: 36,
            fontWeight: FontWeight.bold,
          ),
        ),
      ),
    );
  }
}

// Vista previa: VS Code dibuja el panel sin ejecutar la app (Flutter Widget Preview)
@Preview(name: 'Panel', size: Size(160, 120))
Widget panelPreview() => const Panel(texto: '1', color: encendido);
```

**Lo importante.**

- **Los widgets vienen de `material_ui`**: el primero que se escribe sale en rojo, y **Ctrl + .** añade `import 'package:material_ui/material_ui.dart';`, que trae todos los de Flutter y Material. Lo llevan todos los archivos de la pantalla.
- **Los colores son constantes**, escritos en [hexadecimal](logic_flutter_teoria.md#los-colores): `0xFF00FF00` es opaco (`FF`) y luego rojo (`00`), verde (`FF`, el máximo) y azul (`00`): verde puro. `colorDe` decide el color de un valor en un solo sitio. `gris` es para las piezas provisionales del paso 5.
- **El color del texto depende del fondo.** `color.computeLuminance()` dice lo claro que es un color, de 0 (negro) a 1 (blanco). Sobre un fondo claro, como el verde encendido o el gris, el texto va negro; sobre uno oscuro, blanco. Por eso el `TextStyle` ya no es `const`: depende del color que se recibe.
- **`Panel` es un [`StatelessWidget`](logic_flutter_teoria.md#statelesswidget)**: un trozo de pantalla que no guarda nada que cambie. Su método `build` dice cómo se dibuja.
- **Las propiedades dicen todo lo que el panel necesita**:
  - `texto` y `color`, obligatorios: [`required`](logic_flutter_teoria.md#parámetros-con-nombre-required-y-valor-por-defecto);
  - `onTap`, qué hacer al pulsarlo. Es de tipo [`VoidCallback?`](logic_flutter_teoria.md#funciones-anónimas-y-tipos-función), una función sin parámetros que puede ser `null`, y `null` significa que no se puede pulsar.
- **[`GestureDetector`](logic_flutter_teoria.md#gesturedetector)** detecta el toque y llama a `onTap`. Si `onTap` es `null`, no hace nada.
- **[`Container`](logic_flutter_teoria.md#container-y-boxdecoration)** dibuja el rectángulo:
  - `decoration: BoxDecoration(…)` le da el color y las esquinas redondeadas, `BorderRadius.circular(16)`;
  - `alignment: Alignment.center` pone el texto en el centro y hace que el `Container` ocupe todo el sitio que se le da.
- **El tamaño lo decide quien usa el panel**: `Panel` ocupa todo el sitio que le dan.
- **El texto se mide en [píxeles lógicos](logic_flutter_teoria.md#los-tamaños-píxeles-lógicos)**: `fontSize: 36`.
- **`@Preview`** marca `panelPreview` como [vista previa](logic_flutter_teoria.md#la-vista-previa-de-widgets): VS Code la dibuja sin ejecutar la app. `Preview` sale en rojo hasta que **Ctrl + .** añade su `import`, `package:flutter/widget_previews.dart`.

**Comprueba que…** en el panel **Flutter Widget Preview** (su icono en la barra de la izquierda de VS Code, o **Ctrl + Mayús + P** › *Flutter: Show Widget Preview*) sale un rectángulo verde encendido con un 1, en negro. La primera vez tarda en arrancar.

## Paso 5 · El esqueleto de la pantalla

**Qué se quiere.** La pantalla entera, de arriba abajo, con sus cuatro piezas en su sitio: el título, las entradas, las puertas y el resultado (R1). De momento, cada pieza es un panel gris con su nombre, y la pantalla guarda ella misma el circuito, con `setState`.

**Dónde.** En dos archivos nuevos, `lib/pantalla_puertas.dart` y `lib/selector_puerta.dart`, y en `lib/main.dart`, que ya existe.

**Cómo.**

**5.1 · La pantalla y sus piezas, de momento vacías.** En `pantalla_puertas.dart`:

```dart
// La pantalla, de arriba abajo: el título, las entradas, las puertas y el resultado.
// De momento guarda ella misma el circuito
class PantallaPuertas extends StatefulWidget {
  const PantallaPuertas({super.key});

  @override
  State<PantallaPuertas> createState() => _PantallaPuertasState();
}

class _PantallaPuertasState extends State<PantallaPuertas> {
  Circuito circuito = const Circuito();

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: SafeArea(
        child: Padding(
          padding: const EdgeInsets.all(16),
          child: Column(
            spacing: 16,
            children: [
              const Expanded(flex: 1, child: Titulo()),
              Expanded(
                flex: 2,
                child: Entradas(
                  circuito: circuito,
                  onA: () => setState(
                    () => circuito = circuito.copyWith(a: !circuito.a),
                  ),
                  onB: () => setState(
                    () => circuito = circuito.copyWith(b: !circuito.b),
                  ),
                ),
              ),
              Expanded(
                flex: 2,
                child: SelectorPuerta(
                  puerta: circuito.puerta,
                  onPuerta: (puerta) => setState(
                    () => circuito = circuito.copyWith(puerta: puerta),
                  ),
                ),
              ),
              Expanded(flex: 2, child: Resultado(circuito: circuito)),
            ],
          ),
        ),
      ),
    );
  }
}

// El título de la app. De momento, un panel gris con su nombre
class Titulo extends StatelessWidget {
  const Titulo({super.key});

  @override
  Widget build(BuildContext context) {
    return const Panel(texto: 'Título', color: gris);
  }
}

// Las entradas A y B. De momento, un panel gris con su nombre
class Entradas extends StatelessWidget {
  const Entradas({
    super.key,
    required this.circuito,
    required this.onA,
    required this.onB,
  });

  final Circuito circuito;
  final VoidCallback onA;
  final VoidCallback onB;

  @override
  Widget build(BuildContext context) {
    return const Panel(texto: 'Entradas', color: gris);
  }
}

// La salida. De momento, un panel gris con su nombre
class Resultado extends StatelessWidget {
  const Resultado({super.key, required this.circuito});

  final Circuito circuito;

  @override
  Widget build(BuildContext context) {
    return const Panel(texto: 'Resultado', color: gris);
  }
}

// Vista previa: la pantalla entera. Se puede pulsar y deslizar
@Preview(name: 'Pantalla', size: Size(360, 640))
Widget pantallaPuertasPreview() => const PantallaPuertas();
```

**5.2 · El carrusel, de momento solo la puerta que recibe.** En `selector_puerta.dart`:

```dart
// La puerta, con su nombre. De momento, un panel gris con el nombre de la puerta que recibe
class SelectorPuerta extends StatelessWidget {
  const SelectorPuerta({
    super.key,
    required this.puerta,
    required this.onPuerta,
  });

  final Puerta puerta;
  final ValueChanged<Puerta> onPuerta;

  @override
  Widget build(BuildContext context) {
    return Panel(texto: puerta.nombre, color: gris);
  }
}
```

**5.3 · El arranque.** Sustituye todo el contenido de `main.dart` por:

```dart
void main() {
  runApp(
    MaterialApp(
      title: 'puertas-logicas-flutter',
      debugShowCheckedModeBanner: false,
      // En el ordenador, el carrusel también se arrastra con el ratón (por ejemplo, en Chrome)
      scrollBehavior: const MaterialScrollBehavior().copyWith(
        dragDevices: PointerDeviceKind.values.toSet(),
      ),
      home: const PantallaPuertas(),
    ),
  );
}
```

**Lo importante.**

- **`build` de `PantallaPuertas` se lee como el dibujo de la app**: un título, las entradas, las puertas y el resultado, uno debajo de otro. No dice cómo se dibuja cada uno: eso lo hace cada pieza ([la pantalla en piezas](logic_flutter_teoria.md#la-pantalla-en-piezas-de-arriba-abajo)).
- **Las piezas ya tienen su constructor completo**: qué reciben y a quién avisan. Su `build` es provisional, un panel gris con su nombre, y se cambia en los pasos 6 y 7 **sin tocar `PantallaPuertas`**.
- **La pantalla es un [`StatefulWidget`](logic_flutter_teoria.md#statefulwidget-y-setstate)**, y su estado, `_PantallaPuertasState`, guarda el circuito: `Circuito circuito = const Circuito();`.
- **Cada aviso cambia el circuito dentro de `setState`**: `onA: () => setState(() => circuito = circuito.copyWith(a: !circuito.a))`. `setState` avisa a Flutter de que el estado ha cambiado, y Flutter vuelve a ejecutar `build`. Sin `setState`, el circuito cambiaría pero la pantalla no se enteraría.
- **`(puerta) => setState(…)`** es una [función anónima](logic_flutter_teoria.md#funciones-anónimas-y-tipos-función) que recibe la puerta de la que avisa el carrusel.
- **El alto se reparte con [`Expanded`](logic_flutter_teoria.md#expanded).** Los `flex` son 1, 2, 2 y 2, que suman 7: el título ocupa 1/7 del alto y los demás, 2/7 cada uno.
- **El tamaño lo decide quien usa la pieza.** `PantallaPuertas` mete cada pieza en un `Expanded`, y la pieza ocupa todo el sitio que le dan. `Expanded` solo se puede poner ahí, en la `Column`: la pieza no sabe dónde está.
- **[`Column`](logic_flutter_teoria.md#column-row-y-center)** pone sus `children` en columna, y `spacing: 16` deja 16 píxeles lógicos entre ellos.
- **[`Scaffold`](logic_flutter_teoria.md#scaffold-y-safearea)** es el armazón de la pantalla, con el fondo del tema, y **[`SafeArea`](logic_flutter_teoria.md#scaffold-y-safearea)** aparta el contenido de la barra de estado y de la de navegación. **`Padding`** deja 16 de margen alrededor.
- **`pantallaPuertasPreview`** dibuja la pantalla entera, con `size: Size(360, 640)`: el tamaño de un móvil, en píxeles lógicos.
- **`main`** es lo primero que se ejecuta. `runApp` arranca la app con un [`MaterialApp`](logic_flutter_teoria.md#material-3-y-materialapp), que le da el tema de Material 3, y `home` es la pantalla que se ve. `debugShowCheckedModeBanner: false` quita la etiqueta «DEBUG» de la esquina.
- **`scrollBehavior`** dice con qué se puede arrastrar lo que se desliza, como el carrusel de las puertas. Flutter, de serie, deja arrastrar con el dedo y con el touchpad, pero **no con el ratón**. `PointerDeviceKind.values.toSet()` son todos los dispositivos, ratón incluido: así, en Chrome, el carrusel se arrastra con el ratón igual que con el dedo en el móvil ([arrastrar con el ratón](logic_flutter_teoria.md#scrollbehavior-arrastrar-con-el-ratón)).
- **El `const` va en `PantallaPuertas()` y no en `MaterialApp`**: `copyWith` crea el objeto al ejecutarse, así que `MaterialApp` ya no puede ser constante.

**Comprueba que…** con `pantalla_puertas.dart` abierto, el panel **Flutter Widget Preview** muestra cuatro paneles grises, uno debajo de otro: «Título», «Entradas», «AND» y «Resultado». El título ocupa la mitad que los demás.

![El esqueleto de la pantalla](img/esqueleto.png)

## Paso 6 · Las piezas

**Qué se quiere.** El título, las entradas A y B y la salida, de verdad: A y B cambian al pulsarlas, B desaparece con una puerta que no la usa, y abajo se ve la salida (R1, R2, R4).

**Dónde.** En `lib/pantalla_puertas.dart`.

**Cómo.** Sustituye las clases provisionales `Titulo`, `Entradas` y `Resultado` por estas. `Entrada` es nueva: una sola entrada, que `Entradas` usa dos veces. `PantallaPuertas` y la vista previa no cambian.

```dart
// El título de la app, centrado y sin panel
class Titulo extends StatelessWidget {
  const Titulo({super.key});

  @override
  Widget build(BuildContext context) {
    return const Center(
      child: Text(
        'Puertas lógicas',
        style: TextStyle(fontSize: 28, fontWeight: FontWeight.bold),
      ),
    );
  }
}

// Las entradas A y B, una al lado de otra. B solo se dibuja si la puerta la usa
class Entradas extends StatelessWidget {
  const Entradas({
    super.key,
    required this.circuito,
    required this.onA,
    required this.onB,
  });

  final Circuito circuito;
  final VoidCallback onA;
  final VoidCallback onB;

  @override
  Widget build(BuildContext context) {
    return Row(
      spacing: 16,
      children: [
        Expanded(child: Entrada(valor: circuito.a, onTap: onA)),
        if (circuito.puerta.usaB)
          Expanded(child: Entrada(valor: circuito.b, onTap: onB))
        else
          const Spacer(), // el hueco de B: A sigue a la mitad del ancho
      ],
    );
  }
}

// Una entrada: 0 o 1, encendida o apagada. Se pulsa para cambiarla
class Entrada extends StatelessWidget {
  const Entrada({
    super.key,
    required this.valor,
    required this.onTap,
  });

  final bool valor;
  final VoidCallback onTap;

  @override
  Widget build(BuildContext context) {
    return Panel(
      texto: valor.comoBit(),
      color: colorDe(valor),
      onTap: onTap,
    );
  }
}

// La salida: 1 o 0, encendida o apagada, en el centro y a la mitad del ancho, como una entrada
class Resultado extends StatelessWidget {
  const Resultado({super.key, required this.circuito});

  final Circuito circuito;

  @override
  Widget build(BuildContext context) {
    return Center(
      child: FractionallySizedBox(
        widthFactor: 0.5,
        child: Panel(
          texto: circuito.salida.comoBit(),
          color: colorDe(circuito.salida),
        ),
      ),
    );
  }
}
```

**Lo importante.**

- **Cada pieza se queda en su nivel.** `Entradas` dice que hay dos entradas, una al lado de otra; cómo es una entrada lo dice `Entrada`. `Entrada` y `Resultado` usan el `Panel` del paso 4.
- **`Entradas` recibe el circuito entero, y a cada `Entrada` le da solo lo que necesita**: su valor y qué hacer al pulsarla. `Entrada` no sabe qué es un circuito.
- **[`Row`](logic_flutter_teoria.md#column-row-y-center)** pone las entradas una al lado de otra. Cada una va en un `Expanded` sin `flex`, que vale 1: la mitad del ancho.
- **`if (circuito.puerta.usaB) … else …`, dentro de la lista `children`**, decide si B se dibuja ([`if` en una lista](logic_flutter_teoria.md#if-dentro-de-una-lista)). Si no, se pone un [`Spacer`](logic_flutter_teoria.md#spacer), un hueco vacío que ocupa lo mismo que un `Expanded`: así A sigue ocupando la mitad y no se estira. La A siempre se dibuja.
- **`Resultado`** pone el panel de la salida en el centro, con `Center`, y a la mitad del ancho, con [`FractionallySizedBox`](logic_flutter_teoria.md#fractionallysizedbox)`(widthFactor: 0.5)`: mide lo mismo que una entrada.
- **`onA` y `onB` son de tipo [`VoidCallback`](logic_flutter_teoria.md#funciones-anónimas-y-tipos-función)**: una función sin parámetros que no devuelve nada.
- **El título es un [`Text`](logic_flutter_teoria.md#text-y-textstyle) dentro de un `Center`**, sin fondo, y es `const`: nunca cambia.

**Comprueba que…** en la vista previa de la pantalla:

1. Se ven el título, A y B apagadas con un 0, el panel gris de AND y, abajo, la salida apagada con un 0 (R1).
2. Al pulsar A con el ratón, se enciende con un 1; la salida sigue en 0. Al pulsar B, se encienden B y la salida (R2, R4).

## Paso 7 · El carrusel de puertas

**Qué se quiere.** Un marco fijo en el centro y, encima, los nombres de las puertas en fila, que se deslizan con el dedo. El nombre de la puerta elegida se ve en negro y los vecinos en gris, y cuando otro pasa al centro se avisa de cuál es (R3).

**Dónde.** En `lib/selector_puerta.dart`.

**Cómo.** Sustituye todo el contenido de `selector_puerta.dart`, salvo los `import`, por:

```dart
// La puerta: un marco en el centro, con su nombre. Se deslizan los nombres, y cuenta el del marco
class SelectorPuerta extends StatefulWidget {
  const SelectorPuerta({
    super.key,
    required this.puerta,
    required this.onPuerta,
  });

  final Puerta puerta;
  final ValueChanged<Puerta> onPuerta;

  @override
  State<SelectorPuerta> createState() => _SelectorPuertaState();
}

class _SelectorPuertaState extends State<SelectorPuerta> {
  // Dónde está el carrusel. Empieza en la puerta que se recibe,
  // y cada nombre ocupa el 30 % del ancho, como el marco: a los lados se ven los vecinos, muy cerca
  late final PageController carrusel = PageController(
    initialPage: widget.puerta.index,
    viewportFraction: 0.3,
  );

  // Un marco fijo en el centro y, por encima, los nombres de las puertas en fila, que se deslizan
  @override
  Widget build(BuildContext context) {
    return Stack(
      fit: StackFit.expand,
      children: [
        const FractionallySizedBox(widthFactor: 0.3, child: Marco()),
        PageView.builder(
          controller: carrusel,
          itemCount: Puerta.values.length,
          onPageChanged: _avisar,
          itemBuilder: (context, pagina) => PaginaPuerta(
            puerta: Puerta.values[pagina],
            elegida: Puerta.values[pagina] == widget.puerta,
          ),
        ),
      ],
    );
  }

  // Cada vez que otra puerta pasa a estar en el centro, avisa de cuál es
  void _avisar(int pagina) => widget.onPuerta(Puerta.values[pagina]);

  // El carrusel es del estado: al quitar el widget, se libera
  @override
  void dispose() {
    carrusel.dispose();
    super.dispose();
  }
}

// El marco de la puerta: un borde negro grueso, que no se mueve
class Marco extends StatelessWidget {
  const Marco({super.key});

  @override
  Widget build(BuildContext context) {
    return Container(
      decoration: BoxDecoration(
        border: Border.all(width: 6),
        borderRadius: BorderRadius.circular(16),
      ),
    );
  }
}

// Una página del carrusel: el nombre de una puerta, en negro si es la elegida y en gris si no
class PaginaPuerta extends StatelessWidget {
  const PaginaPuerta({super.key, required this.puerta, required this.elegida});

  final Puerta puerta;
  final bool elegida;

  @override
  Widget build(BuildContext context) {
    return Center(
      child: Text(
        puerta.nombre,
        style: TextStyle(
          color: elegida ? Colors.black : Colors.grey,
          fontSize: 36,
          fontWeight: FontWeight.bold,
        ),
      ),
    );
  }
}

// Vista previa: la puerta sola, empezando en AND. Se puede deslizar
@Preview(name: 'Selector de puerta', size: Size(360, 160))
Widget selectorPuertaPreview() =>
    SelectorPuerta(puerta: Puerta.and, onPuerta: (_) {});
```

**Lo importante.**

- **`SelectorPuerta` mantiene su constructor**: recibe la puerta y avisa con `onPuerta`. Por eso `PantallaPuertas` no cambia.
- **Pasa de `StatelessWidget` a [`StatefulWidget`](logic_flutter_teoria.md#statefulwidget-y-setstate)**, porque ahora guarda algo que tiene que durar entre una reconstrucción y la siguiente: el `PageController`, que sabe en qué página está el carrusel. Son dos clases:
  - `SelectorPuerta`, con lo que recibe: `puerta` y `onPuerta`;
  - `_SelectorPuertaState`, con lo que guarda, el carrusel, y el `build`. Dentro, `widget.puerta` es la puerta que recibe `SelectorPuerta`.
- **Se lee igual que la pantalla, de arriba abajo.** El `build` dice que hay un `Marco` y, encima, un carrusel de puertas; cada nombre es una `PaginaPuerta`, y lo que pasa al cambiar de página lo dice `_avisar`.
- **[`Stack`](logic_flutter_teoria.md#stack)** pone sus `children` uno encima de otro: primero el marco y, encima, el carrusel. Con `fit: StackFit.expand`, todos ocupan el sitio entero. Si el marco fuera encima, taparía el carrusel y no se podría deslizar.
- **`Marco`** es un `Container` sin fondo, con un borde negro de 6 y las esquinas redondeadas: `Border.all(width: 6)` en su [`BoxDecoration`](logic_flutter_teoria.md#container-y-boxdecoration). No se mueve, porque no está dentro del carrusel. `FractionallySizedBox(widthFactor: 0.3)` lo deja en el 30 % del ancho, en el centro.
- **`Puerta.values`** es la lista de las cuatro puertas, en el orden en que se escribieron, y **`puerta.index`** es la posición de una puerta en esa lista: `and` es 0 y `xor` es 3 ([`enum`](logic_flutter_teoria.md#enum)). Así se pasa de una puerta a una página del carrusel y al revés.
- **[`PageView.builder`](logic_flutter_teoria.md#pageview-y-pagecontroller)** pone las páginas en fila y las desliza.
  - `itemCount` dice cuántas hay, e `itemBuilder` dibuja cada una: recibe su número (`pagina`) y devuelve la `PaginaPuerta` de su puerta.
  - `onPageChanged` se ejecuta cuando otra página pasa a estar en el centro. Es `_avisar`, un método con nombre: así se lee qué hace.
- **`_avisar` empieza por `_`**: es [privado](logic_flutter_teoria.md#privado-el-guion-bajo), solo lo usa este archivo. Recibe el número de la página y avisa con la puerta de esa página.
- **El `PageController`** dice en qué página empieza (`initialPage`) y cuánto ocupa cada una: con `viewportFraction: 0.3`, el 30 % del ancho, como el marco. A los lados se ven los nombres vecinos, muy cerca, y se nota que hay que deslizar.
- **`late final`** crea el `PageController` la primera vez que se usa, cuando ya existe `widget` ([`late`](logic_flutter_teoria.md#late)).
- **`dispose`** se ejecuta cuando el widget desaparece: libera el `PageController`.
- **El negro sale de `widget.puerta`**, la puerta del circuito, y no de la página del carrusel: `PaginaPuerta` recibe `elegida`, y solo la elegida se escribe en negro. Así, lo que se ve en negro es siempre la puerta que se usa.
- **`selectorPuertaPreview`** dibuja el carrusel solo, sin pantalla ni circuito. `onPuerta: (_) {}` es una función que no hace nada: en la vista previa no hay nadie a quien avisar. El `_` es el nombre de un parámetro que no se usa.

**Comprueba que…**

1. En la vista previa del selector, AND sale en negro, dentro del marco, y OR en gris a la derecha. Se puede deslizar con el ratón, pero AND sigue en negro: en esa vista previa nadie cambia la puerta.
2. En la vista previa de la pantalla, al pulsar A y deslizar hasta OR, OR pasa a negro y la salida se enciende con un 1. Al deslizar hasta NOT, B desaparece y A no cambia de tamaño (R3, R4).
3. **El giro, en el emulador**, porque la vista previa no gira. Ejecuta la app con **F5**, pulsa A, desliza hasta OR y gira el emulador: **todo sigue igual, A en 1 y la puerta OR** (R5).

¿Por qué no se pierde nada al girar, si el circuito está en la pantalla?

- En Android, una app de Compose destruye la pantalla al girar, y lo que guardaba con `remember` se pierde.
- **Una app de Flutter no**: su manifiesto le dice a Android que no destruya la ventana al girar, y Flutter solo reconstruye los widgets con el nuevo tamaño. El objeto de estado, `_PantallaPuertasState`, es el mismo, y con él el circuito ([el giro en Flutter](logic_flutter_teoria.md#el-giro-de-pantalla-en-flutter)).

Entonces, ¿para qué el paso 8? Porque ahora **la pantalla hace dos trabajos**: dibuja y, además, guarda y cambia el circuito. El paso 8 los separa.

**Un truco: la recarga en caliente.** Con la app en marcha, cambia en `panel.dart` el `fontSize` de 36 a 20 y guarda. En un segundo se ve el cambio en el emulador y en las vistas previas, y en el emulador **sin perder el estado**: A sigue en 1. Es la [recarga en caliente](logic_flutter_teoria.md#la-recarga-en-caliente). Vuelve a dejarlo en 36.

## Paso 8 · El ViewModel

**Qué se quiere.** Sacar el circuito de la pantalla a **su propia capa**: una pieza que lo guarda, lo cambia y avisa. La pantalla se queda solo con dibujar.

**Dónde.** En un archivo nuevo, `lib/circuito_view_model.dart`, y en `lib/pantalla_puertas.dart` y `lib/main.dart`.

**Cómo.**

**8.1 · El ViewModel.**

```dart
// Guarda el circuito fuera de la pantalla, y avisa a quien escuche cada vez que cambia
class CircuitoViewModel extends ChangeNotifier {
  // Solo el ViewModel lo cambia; la pantalla lo lee con el getter circuito
  Circuito _circuito = const Circuito();

  Circuito get circuito => _circuito;

  // Lo que puede pedir la pantalla. Cada cambio pone una copia nueva del circuito y avisa
  void cambiarA() {
    _circuito = _circuito.copyWith(a: !_circuito.a);
    notifyListeners();
  }

  void cambiarB() {
    _circuito = _circuito.copyWith(b: !_circuito.b);
    notifyListeners();
  }

  void elegirPuerta(Puerta puerta) {
    _circuito = _circuito.copyWith(puerta: puerta);
    notifyListeners();
  }
}
```

**8.2 · La pantalla, con el ViewModel.** En `pantalla_puertas.dart` solo cambian `PantallaPuertas` y su vista previa. `PantallaPuertas` ya no tiene clase de estado: `_PantallaPuertasState` se borra.

```dart
// La pantalla, de arriba abajo: el título, las entradas, las puertas y el resultado.
// Dibuja el circuito del ViewModel y le avisa de lo que se pulsa
class PantallaPuertas extends StatelessWidget {
  const PantallaPuertas({super.key, required this.viewModel});

  final CircuitoViewModel viewModel;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: SafeArea(
        child: Padding(
          padding: const EdgeInsets.all(16),
          // Cada vez que el ViewModel avisa, se vuelve a ejecutar builder
          child: ListenableBuilder(
            listenable: viewModel,
            builder: (context, child) {
              final circuito = viewModel.circuito;
              return Column(
                spacing: 16,
                children: [
                  const Expanded(flex: 1, child: Titulo()),
                  Expanded(
                    flex: 2,
                    child: Entradas(
                      circuito: circuito,
                      onA: viewModel.cambiarA,
                      onB: viewModel.cambiarB,
                    ),
                  ),
                  Expanded(
                    flex: 2,
                    child: SelectorPuerta(
                      puerta: circuito.puerta,
                      onPuerta: viewModel.elegirPuerta,
                    ),
                  ),
                  Expanded(flex: 2, child: Resultado(circuito: circuito)),
                ],
              );
            },
          ),
        ),
      ),
    );
  }
}

// Vista previa: la pantalla entera, con un ViewModel creado solo para ella
@Preview(name: 'Pantalla', size: Size(360, 640))
Widget pantallaPuertasPreview() =>
    PantallaPuertas(viewModel: CircuitoViewModel());
```

**8.3 · El arranque.** `main.dart` queda así:

```dart
// El ViewModel se crea una sola vez, al arrancar, y se da a la pantalla
void main() {
  final viewModel = CircuitoViewModel();
  runApp(
    MaterialApp(
      title: 'puertas-logicas-flutter',
      debugShowCheckedModeBanner: false,
      // En el ordenador, el carrusel también se arrastra con el ratón (por ejemplo, en Chrome)
      scrollBehavior: const MaterialScrollBehavior().copyWith(
        dragDevices: PointerDeviceKind.values.toSet(),
      ),
      home: PantallaPuertas(viewModel: viewModel),
    ),
  );
}
```

Los cambios en la pantalla y en `main` son solo estos:

| Con `setState` (pasos 5 a 7) | Con el ViewModel (paso 8) |
|---|---|
| `class PantallaPuertas extends StatefulWidget`, con su clase de estado | `class PantallaPuertas extends StatelessWidget` |
| `Circuito circuito = const Circuito();` en el estado | `final CircuitoViewModel viewModel;`, que se recibe en el constructor |
| `Column(…)` directamente | `ListenableBuilder(listenable: viewModel, builder: …)`, que devuelve la `Column` |
| `onA: () => setState(() => circuito = circuito.copyWith(a: !circuito.a))` | `onA: viewModel.cambiarA` |
| `onB: () => setState(() => circuito = circuito.copyWith(b: !circuito.b))` | `onB: viewModel.cambiarB` |
| `onPuerta: (puerta) => setState(…)` | `onPuerta: viewModel.elegirPuerta` |
| `home: PantallaPuertas()` | `final viewModel = CircuitoViewModel();` y `home: PantallaPuertas(viewModel: viewModel)` |
| Vista previa: `const PantallaPuertas()` | Vista previa: `PantallaPuertas(viewModel: CircuitoViewModel())` |

Las piezas, el marco, el carrusel y los `Expanded` no cambian. **Cambia quién guarda el circuito**, no cómo se dibuja.

**Lo importante.**

- **`class CircuitoViewModel extends ChangeNotifier`** [hereda](logic_flutter_teoria.md#herencia) de [`ChangeNotifier`](logic_flutter_teoria.md#changenotifier-y-notifylisteners): una clase que sabe **avisar** a quien la escuche. Viene con Flutter, sin paquetes extra.
- **Dos nombres para el mismo circuito**:
  - `_circuito` es la propiedad que se cambia. Empieza por `_`, así que es [privada](logic_flutter_teoria.md#privado-el-guion-bajo): solo se ve dentro de `circuito_view_model.dart`.
  - `circuito` es un [getter](logic_flutter_teoria.md#getters-propiedades-calculadas) que la devuelve. Es lo que ve la pantalla, y no tiene forma de cambiarla.
- **Cada función cambia y avisa**: pone una copia nueva con `copyWith` y llama a **`notifyListeners()`**. Si se olvida `notifyListeners()`, el circuito cambia pero la pantalla no se entera.
- **Las funciones públicas son lo que la pantalla puede pedir**: `cambiarA()`, `cambiarB()` y `elegirPuerta(puerta)`. Fuera del ViewModel no hay otra forma de cambiar el circuito.
- **[`ListenableBuilder`](logic_flutter_teoria.md#listenablebuilder)** escucha al ViewModel: cada vez que avisa, vuelve a ejecutar su `builder`, que lee `viewModel.circuito` y construye la `Column`. Hace el trabajo que antes hacía `setState`.
- **La pantalla ahora es un `StatelessWidget`**: ya no guarda nada. Recibe el ViewModel por su constructor, con `required`.
- **El ViewModel se crea en `main`**, una sola vez, y se da a la pantalla. Si se creara dentro de `build`, cada reconstrucción crearía un circuito nuevo.
- **La vista previa crea su propio ViewModel**: `PantallaPuertas(viewModel: CircuitoViewModel())`. En la vista previa no se ejecuta `main`, así que se le da uno nuevo.
- **`viewModel.cambiarA`, sin paréntesis**, es una [referencia a la función](logic_flutter_teoria.md#referencias-a-funciones): se pasa la función sin llamarla, y `Panel` la llamará al pulsarse. Es lo mismo que `() => viewModel.cambiarA()`.

**Comprueba que…** la vista previa se ve y funciona igual que en el paso 7, y que en el emulador, al pulsar A, deslizar hasta una puerta y girar, **todo sigue igual** (R5):

![La app girada, con A = 1 y XOR](img/girado.png)

## Paso 9 · Probar la app

**Qué se quiere.** Comprobar cada requisito, uno por uno.

**Dónde.** En el [emulador](logic_flutter_teoria.md#el-emulador).

**Cómo.** Para la app (*Run > Stop Debugging*), vuelve a ejecutarla con **F5** y sigue este orden:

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

**Qué se quiere.** Un archivo que instale la app en cualquier móvil Android, sin el entorno de desarrollo (R6).

**Dónde.** En la terminal de VS Code (*Terminal > New Terminal*), en la carpeta del proyecto.

**Cómo.**

1. Genera el [APK](logic_flutter_teoria.md#el-apk):

   ```
   flutter build apk --debug
   ```

2. Al terminar, la terminal dice dónde está: `build\app\outputs\flutter-apk\app-debug.apk`.
3. Desinstala la app del emulador.
4. Arrastra `app-debug.apk` a la ventana del emulador. Sale un aviso de que se está instalando.
5. Abre la app desde la lista de apps del emulador.

**Comprueba que…** la app instalada desde el APK hace todo lo del paso 9.

## Paso 11 · Publicar la app en la web

**Qué se quiere.** Que cualquiera pueda abrir la app desde el navegador, con una dirección y sin instalar nada.

**Dónde.** En la terminal de VS Code, en la carpeta del proyecto, y en la página de [GitHub](https://github.com), con la sesión iniciada.

**Cómo.**

1. Genera la [versión web](logic_flutter_teoria.md#la-versión-web) de la app:

   ```
   flutter build web --base-href /puertas-logicas/
   ```

   `/puertas-logicas/` es el nombre que va a tener el repositorio, entre dos barras: con él, la página sabe en qué dirección están sus archivos.

2. Al terminar, la terminal dice dónde está: `build\web`. Dentro tiene que haber un `index.html`.
3. En GitHub, crea el repositorio: **+** › **New repository**. El nombre es `puertas-logicas`, se elige **Public**, se activa **Add README** y se pulsa **Create repository**.
4. En el repositorio, **Add file** › **Upload files**. Abre `build\web` en el Explorador de archivos, selecciona todo lo que hay dentro con **Ctrl + A** y arrástralo a la página. Se sube **lo de dentro** de `web`, no la carpeta: `index.html` tiene que quedar suelto en el repositorio.
5. Espera a que se carguen todos los archivos y pulsa **Commit changes**.
6. Activa la web en **Settings** › **Pages**: en **Source**, **Deploy from a branch**; en **Branch**, `main` y `/ (root)`; y **Save**.
7. La publicación se ve en la pestaña **Actions** del repositorio. Cuando sale con la marca verde, abre `https://<tu-usuario>.github.io/puertas-logicas/`. `<tu-usuario>` es tu nombre de usuario de GitHub, sin `<` ni `>`.

- **El repositorio es público:** cualquiera puede ver lo que se sube. Nunca se suben contraseñas, claves ni datos personales.
- **Lo que se sube es la app compilada**, no el código de `lib`. Si el código cambia, se repiten los puntos 1, 4 y 5.

**Comprueba que…** en esa dirección, la app hace lo de los puntos 1 a 5 y 7 de la tabla del paso 9. En el ordenador, las puertas se arrastran con el ratón. Después, abre la misma dirección en el móvil.

---

## Si algo falla

| Lo que pasa | Lo que suele faltar |
|---|---|
| `flutter create` dice que el nombre no es válido | `--project-name puertas_logicas`, con `_`: el nombre de un paquete de Dart no admite `-` |
| `Undefined class 'Puerta'` o `Undefined name 'Puerta'`, u otra clase en rojo | Su `import`: **Ctrl + .** › **Import library…** |
| `The type 'Puerta' is not exhaustively matched by the switch cases` | Una puerta de la lista sin su línea en el `switch` (paso 2) |
| `'a' can't be used as a setter because it's final` | Asignar una propiedad `final`: hay que hacer una copia con `copyWith` |
| `The name 'Titulo' is already defined` | Una pieza escrita dos veces: la provisional del paso 5 sigue en el archivo (pasos 6 y 7) |
| El proyecto no compila por `test/widget_test.dart` | Borrar la carpeta `test` (paso 1.2) |
| Al pulsar no cambia nada | Con `setState`, que el cambio esté dentro de `setState(…)`; con el ViewModel, `notifyListeners()` al final de la función, o el `ListenableBuilder` |
| Al pulsar, el circuito vuelve siempre al inicio | El ViewModel se crea dentro de un `build`, y no en `main` (paso 8.3) |
| El panel **Flutter Widget Preview** sale vacío | Abrir el archivo que tiene la vista previa, y que no haya errores en **Problems** |
| Un cambio en el código no se ve | Guardar el archivo. Si es un cambio en `main`, en lo que se crea al arrancar o de `StatelessWidget` a `StatefulWidget`, hace falta reiniciar la app: **Ctrl + Mayús + F5** |
| La dirección de la web da un error 404 | La publicación no ha terminado (pestaña **Actions**), Pages no está activado, o `index.html` está dentro de una carpeta `web` y no suelto en el repositorio (paso 11) |
| La dirección de la web sale en blanco | El nombre de `--base-href` no es el del repositorio, letra por letra, o le falta una barra: se compila otra vez y se vuelve a subir (paso 11) |

## Los archivos del proyecto

El proyecto terminado está en [`puertas-logicas-flutter-final.zip`](puertas-logicas-flutter-final.zip). Para abrirlo, descomprímelo, abre la carpeta `puertas-logicas-flutter-final` en VS Code y ejecuta `flutter pub get` en la terminal, o abre `pubspec.yaml` y guárdalo.

| Archivo | Capa | Paso | Qué contiene |
|---|---|---|---|
| `pubspec.yaml` y `AndroidManifest.xml` | — | 1 | Los paquetes y el nombre de la app |
| `lib/puerta.dart` | Modelo | 2 | Las puertas y cómo calcula cada una |
| `lib/circuito.dart` | Modelo | 3 | El circuito, su salida y `copyWith`, y `comoBit` |
| `lib/panel.dart` | Pantalla | 4 | Los colores y el panel |
| `lib/pantalla_puertas.dart` | Pantalla | 5, 6 y 8 | La pantalla y sus piezas: el título, las entradas y la salida |
| `lib/selector_puerta.dart` | Pantalla | 5 y 7 | El marco, el carrusel de puertas y cada una de sus páginas |
| `lib/main.dart` | Pantalla | 5 y 8 | El arranque de la app |
| `lib/circuito_view_model.dart` | ViewModel | 8 | El ViewModel |
