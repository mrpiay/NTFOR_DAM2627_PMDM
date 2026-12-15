# PMDM · Repaso · Puertas lógicas · teoría de Flutter

Este documento explica lo que aparece en la [práctica](logic_flutter_practica.md).

**Se lee en orden, de arriba abajo.** Cada apartado solo usa lo que se ha explicado antes:

1. primero, las herramientas;
2. después, Dart, desde lo más básico de su sintaxis;
3. con eso, Flutter, que dibuja la pantalla con widgets;
4. luego, el estado: cómo cambia lo que se ve;
5. cómo funciona Flutter dentro de Android;
6. y al final, cómo se organiza todo.

También se puede consultar suelto: la práctica enlaza aquí cada palabra la primera vez que la usa.

**Índice**

1. [Las herramientas](#1-las-herramientas)
2. [Dart](#2-dart)
3. [Flutter](#3-flutter)
4. [El estado](#4-el-estado)
5. [Flutter en Android](#5-flutter-en-android)
6. [La arquitectura](#6-la-arquitectura)

---

## 1. Las herramientas

### Visual Studio Code

Un editor de código, **VS Code**, que con sus extensiones sirve para muchos lenguajes.

- **Explorer**, a la izquierda: los archivos de la carpeta abierta, con *File > Open Folder*.
- **El editor**, en el centro.
- **Problems**, abajo (*View > Problems*): los errores y avisos del código. Un error se ve también subrayado en rojo en el editor; al poner el ratón encima, se ve cuál.
- **Terminal**, abajo (*Terminal > New Terminal*): una [terminal](#la-terminal-y-la-orden-flutter) abierta en la carpeta del proyecto.
- **La barra de estado**, la franja de abajo del todo. A la derecha dice en qué dispositivo se ejecuta la app; al pulsarlo, se elige otro.

### La extensión Flutter

Lo que hace que VS Code entienda Dart y Flutter. Se instala desde *View > Extensions*, buscando **Flutter**, y trae también la extensión **Dart**. Con ella:

- el editor marca los errores y propone cómo completar lo que se escribe;
- **F5** (*Run > Start Debugging*) compila la app, la instala en el dispositivo elegido y la abre;
- **Ctrl + Mayús + F5** la reinicia, y *Run > Stop Debugging* la para;
- al guardar un archivo, la app en marcha se actualiza sola: es la [recarga en caliente](#la-recarga-en-caliente).

### La terminal y la orden flutter

Una **terminal** es una ventana donde se escriben órdenes. **`flutter`** es la orden que hace todo lo de Flutter:

| Orden | Qué hace |
|---|---|
| `flutter create …` | Crea un proyecto nuevo a partir de la plantilla |
| `flutter pub get` | Descarga los [paquetes](#pubspecyaml-y-los-paquetes) que usa el proyecto |
| `flutter analyze` | Busca errores en el código, como la pestaña *Problems* |
| `flutter run` | Ejecuta la app, como **F5** |
| `flutter build apk --debug` | Genera el [APK](#el-apk) |
| `flutter build web --base-href /<repositorio>/` | Genera la [versión web](#la-versión-web) |

Al crear un proyecto se le dan opciones, que empiezan por `--`:

- **`--project-name puertas_logicas`**: el nombre del paquete de Dart que es el proyecto ([el proyecto también es un paquete](#el-proyecto-también-es-un-paquete)). Queda en `pubspec.yaml`, en los `import` y en el identificador de la app. Solo admite minúsculas, cifras y `_`.
- **`--org com.example`**: la organización, el principio del identificador de la app en Android. Con el nombre del paquete detrás, queda `com.example.puertas_logicas`.
- **`--platforms android,web`**: para qué sistemas se crea: Android y la web. Flutter también sirve para iOS o el escritorio.
- Al final va el nombre de la **carpeta**, que puede llevar `-`: `puertas-logicas-flutter`.

### El proyecto y sus carpetas

| Carpeta o archivo | Qué hay |
|---|---|
| `lib/` | El código de la app, en archivos `.dart`. La app empieza en `lib/main.dart` |
| `pubspec.yaml` | La configuración del proyecto: su nombre y sus paquetes |
| `android/` | Un proyecto de Android que hace de envoltorio: arranca Flutter y le deja toda la pantalla ([Flutter en Android](#5-flutter-en-android)). Casi nunca se toca |
| `web/` | La parte de la web: la página `index.html` en la que se carga la app en el navegador. No se toca |
| `android/app/src/main/AndroidManifest.xml` | El manifiesto: describe la app ante Android. Su `android:label` es el nombre que se ve debajo del icono |
| `test/` | Pruebas automáticas. La plantilla trae una del contador de ejemplo |
| `build/` | Lo que genera la compilación, como el APK o la versión web. Se crea solo |

La plantilla trae una app de ejemplo, un contador con un botón **+**, toda en `main.dart`.

### Las extensiones de archivo

| Extensión | Qué es |
|---|---|
| `.dart` | Un archivo de código en [Dart](#2-dart) |
| `.yaml` | Un archivo de configuración con líneas `nombre: valor` y sangrías, como `pubspec.yaml` |
| `.lock` | `pubspec.lock`: las versiones exactas de los paquetes descargados. Se genera solo |
| `.xml` | Un archivo de etiquetas entre `< >`, como `AndroidManifest.xml` |
| `.apk` | El instalable de una app Android: el [APK](#el-apk) |
| `.zip` | Un archivo comprimido con una carpeta dentro |

### pubspec.yaml y los paquetes

Un **paquete** es código hecho por otros que se añade al proyecto para no programarlo desde cero. Se publican en pub.dev. Los que usa el proyecto se apuntan en `pubspec.yaml`, en `dependencies`:

```yaml
dependencies:
  flutter:
    sdk: flutter
  material_ui: ^1.1.0
```

- **`flutter`** es Flutter mismo.
- **`material_ui`** trae los componentes de [Material 3](#material-3-y-materialapp). La plantilla lo pone ya.
- **`^1.1.0`** quiere decir «la 1.1.0 o una posterior compatible».

Al cambiar `pubspec.yaml`, se ejecuta `flutter pub get`; VS Code lo hace solo al guardarlo.

#### El proyecto también es un paquete

Cada proyecto de Flutter es, a su vez, un paquete, y su nombre es la primera línea de `pubspec.yaml`:

```yaml
name: puertas_logicas
```

- **Se elige al crearlo**, con `--project-name`, y no se cambia después: está escrito en varios archivos.
- **Solo admite minúsculas, cifras y `_`**: `puertas_logicas` sí; `puertas-logicas` o `PuertasLogicas`, no. Por eso puede no coincidir con el nombre de la carpeta.
- **Con él se importa cualquier archivo de `lib/`**: `import 'package:puertas_logicas/puerta.dart';` es lo mismo que `import 'puerta.dart';` desde otro archivo de `lib/`. VS Code a veces escribe la primera forma.
- **Forma el identificador de la app en Android**, detrás de la organización (`--org`): `com.example.puertas_logicas`. Ese identificador distingue la app de cualquier otra en el móvil.

### El emulador

Un **AVD** (*Android Virtual Device*) es un móvil Android simulado en el ordenador. Se crea con el *Device Manager* de Android Studio y se arranca desde la barra de estado de VS Code.

El emulador se maneja como un móvil, con el ratón:

- **Pulsar** es hacer clic.
- **Deslizar** es arrastrar con el botón pulsado.
- **Para girarlo**, se usan los botones de girar de su barra.
- **Para desinstalar una app**, se mantiene pulsado su icono y se elige *App info* y luego **Uninstall**.

### Flutter en Chrome

Si el proyecto tiene la parte de la web (la carpeta `web/`), en la lista de dispositivos de la barra de estado sale **Chrome**. Al elegirlo y ejecutar con **F5**, la app se abre en una ventana de Chrome, sin emulador: es la forma más rápida de probarla en el ordenador.

- Es la misma app, con el mismo código: lo que cambia es dónde se dibuja.
- En el ordenador no hay dedo: se pulsa con el ratón. Para que lo que se desliza se arrastre también con el ratón hace falta `scrollBehavior` ([arrastrar con el ratón](#scrollbehavior-arrastrar-con-el-ratón)).
- El giro de pantalla, el APK y todo lo de [Flutter en Android](#5-flutter-en-android) se prueban en el emulador o en el móvil.

### La recarga en caliente

Con la app en marcha desde VS Code, **al guardar un archivo** Flutter mete el código nuevo en la app sin pararla, en un segundo. Es la **recarga en caliente** (*hot reload*).

- **Conserva el estado**: si A valía 1, sigue valiendo 1, y se ve enseguida cómo queda un cambio de color o de tamaño.
- Lo que solo se ejecuta al arrancar, como `main`, no se vuelve a ejecutar. Para eso está el **reinicio en caliente** (*hot restart*), **Ctrl + Mayús + F5**: vuelve a arrancar la app, y el estado se pierde.

### El APK

El **APK** (*Android Package*) es el archivo que instala una app en cualquier móvil Android. Se genera con `flutter build apk --debug`, y queda en `build\app\outputs\flutter-apk\app-debug.apk`.

Se instala de dos formas:

- **En el emulador**, arrastrando el archivo a su ventana.
- **En un móvil**, copiándolo y abriéndolo con la app de archivos.

El APK *debug* sirve para probar. Para publicar una app en una tienda se genera una versión firmada, *release*.

### La versión web

`flutter build web` genera la app como una página web, en la carpeta `build\web`. Es el equivalente al APK, pero para el navegador:

| Archivo o carpeta | Qué es |
|---|---|
| `index.html` | La página que abre el navegador. Su línea `<base href="…">` dice en qué dirección está la app: es lo que se escribe en `--base-href` |
| `flutter_bootstrap.js` y `flutter.js` | Arrancan Flutter en la página |
| `main.dart.js` | El código Dart de la app y el de Flutter, convertido a JavaScript, que es lo que entiende el navegador |
| `canvaskit/` | El motor que dibuja los widgets en la página |
| `assets/` | Las fuentes, los iconos y los demás recursos de la app |
| `icons/`, `favicon.png` y `manifest.json` | Los iconos y el nombre de la app en el navegador y al instalarla |

No hace falta un servidor que ejecute nada: **la app funciona dentro del navegador**. Basta con un sitio que entregue esos archivos, como **GitHub Pages**, que publica los de un repositorio en `https://<usuario>.github.io/<repositorio>/`. Con doble clic en `index.html` sale en blanco: el navegador no deja que una página abierta desde el disco cargue el motor ni las fuentes.

---

## 2. Dart

El lenguaje en el que se escriben las apps de Flutter. El código se guarda en archivos `.dart`. Este apartado va de lo más sencillo a lo más elaborado: cada punto usa solo lo de los anteriores.

### Librerías e import

En Dart, **cada archivo es una librería**. Para usar lo que hay en otro archivo, se importa al principio:

```dart
import 'package:material_ui/material_ui.dart';  // de un paquete
import 'puerta.dart';                           // de otro archivo de lib/
```

- **`package:…`** trae algo de un [paquete](#pubspecyaml-y-los-paquetes). `material_ui.dart` trae todos los widgets de Flutter y de Material.
- **Un nombre de archivo solo**, sin `package:`, trae otro archivo de la misma carpeta.

**No hace falta saberse los `import`: los escribe VS Code.** Si una palabra sale en rojo porque falta el suyo, se pulsa **Ctrl + .** › **Import library…** con el cursor encima. Para los widgets, la buena es `package:material_ui/material_ui.dart`. Los que sobran salen subrayados y **Mayús + Alt + O** los quita. Por eso el código de la práctica no los muestra.

### Comentarios y punto y coma

- Lo que va detrás de **`//`**, hasta el final de la línea, es un **comentario**: una nota que no se ejecuta.
- En Dart, **cada instrucción termina en `;`**. Si falta, el editor lo marca en rojo.

```dart
// La salida no se guarda: se calcula cada vez
var a = false;
```

### var, final y const

```dart
var a = false;                   // puede cambiar
a = true;                        // ahora vale true
final titulo = 'Puertas lógicas'; // se asigna una vez y no cambia
const encendido = Color(0xFF00FF00); // no cambia, y se conoce al compilar
```

- **`var`** declara una variable que **puede cambiar**.
- **`final`** declara un valor que **no cambia** una vez asignado. Si se intenta asignar otra vez, la app no compila.
- **`const`** es como `final`, pero su valor se conoce **al compilar**: un número, un texto o un objeto hecho solo de constantes. Dart crea cada constante una sola vez.
- Dart deduce el tipo de lo que se asigna. También se puede escribir delante, en lugar de `var`: `bool a = false;`.
- Algo declarado fuera de todo, al nivel del archivo, se puede usar desde cualquier archivo que lo importe.

### Tipos básicos

| Tipo | Qué guarda | Ejemplo |
|---|---|---|
| `bool` | `true` o `false`. En la app, 1 es `true` y 0 es `false` | `bool a = false;` |
| `String` | Un texto, entre comillas; en Dart se suelen usar las simples | `'Puertas lógicas'` |
| `int` | Un número entero | `3` |
| `double` | Un número con decimales | `0.4` |

Un número que empieza por **`0x`** está en **hexadecimal**, con cifras del 0 al 9 y letras de la A a la F: `0xFF` es 255.

### Operadores lógicos

Trabajan con `bool`:

| Operador | Se lee | Da `true` si… | Puerta |
|---|---|---|---|
| `a && b` | «a y b» | las dos son `true` | AND |
| `a \|\| b` | «a o b» | alguna es `true` | OR |
| `!a` | «no a» | `a` es `false` | NOT |
| `a != b` | «a distinto de b» | son distintas | XOR |
| `a == b` | «a igual a b» | son iguales | |

Una **puerta lógica** hace lo mismo con 0 y 1: recibe una o dos entradas y da una salida. Si 1 es `true` y 0 es `false`, cada puerta es un operador.

### El operador ?: y switch como expresiones

**`condición ? si : no`** da un valor u otro según una condición:

```dart
final bit = a ? '1' : '0';     // '1' si a es true; '0' si no
```

**`switch`** elige entre varios casos y da el valor del primero que corresponde. Cada caso es `caso => valor`, separados por comas:

```dart
final nombre = switch (numero) {
  0 => 'cero',
  1 => 'uno',
  _ => 'otro',
};
```

`_` recoge todo lo demás. Cuando `switch` mira algo que tiene una lista cerrada de valores, no hace falta `_` si se ponen todos: se ve más abajo, en [`enum`](#enum).

### if dentro de una lista

Una lista, entre corchetes, puede llevar un **`if`** delante de un elemento: el elemento solo se pone si se cumple la condición. Con **`else`**, se pone otro en su lugar:

```dart
final cosas = [
  'A',
  if (usaB) 'B' else 'hueco',
];
// con usaB = true:  ['A', 'B']
// con usaB = false: ['A', 'hueco']
```

Sirve para los `children` de un widget: lo que no hace falta, no se dibuja.

### Funciones

Una función se declara con el **tipo de lo que devuelve delante del nombre**, y sus parámetros con su tipo entre paréntesis:

```dart
bool negar(bool valor) {
  return !valor;
}
```

- Si la función es **una sola expresión**, se escribe con **`=>`**, sin llaves ni `return`: `bool negar(bool valor) => !valor;`.
- Se llama con su nombre y los argumentos: `negar(true)` da `false`.
- Una función que **no devuelve nada** lleva **`void`** delante: `void cambiarA() { … }`.

### Tipos que admiten null

**`null`** significa «ningún valor». En Dart, un tipo **no admite `null`** salvo que lleve interrogación: `String` siempre tiene un texto, y `String?` puede ser `null`.

```dart
String? detalle;            // vale null
```

| Escritura | Qué hace |
|---|---|
| `detalle != null` | `true` si tiene valor |
| `detalle?.length` | Usa el valor **solo si no es `null`**; si lo es, da `null` |
| `detalle ?? 'nada'` | El valor de `detalle` o, si es `null`, `'nada'` |

### Funciones anónimas y tipos función

Una **función anónima** es una función sin nombre, que se guarda o se pasa como un dato más:

```dart
bool Function(bool) negar = (valor) => !valor;
negar(true);    // false
```

- Se escribe con los parámetros entre paréntesis y, detrás, `=> valor` o un bloque `{ … }`: `() { … }` no recibe nada.
- **El tipo de una función** se escribe con `Function`: lo que devuelve delante y los tipos de los parámetros detrás, entre paréntesis.
  - `bool Function(bool)` recibe un `bool` y devuelve otro.
  - `void Function()` no recibe nada ni devuelve nada: es «algo que hacer», como lo que pasa al pulsar.
- Flutter da nombre a los tipos función más usados:

| Nombre | Es lo mismo que | Para qué |
|---|---|---|
| `VoidCallback` | `void Function()` | Algo que hacer, como al pulsar |
| `ValueChanged<Puerta>` | `void Function(Puerta)` | Avisar de un valor nuevo, aquí una `Puerta` |

- **`VoidCallback?`** es una función que puede ser `null`.

Lo que va entre `< >`, como en `ValueChanged<Puerta>`, es un **parámetro de tipo**: dice de qué tipo son los valores, igual que `List<String>` es una lista de textos.

### Clases y constructores

Una **clase** es el molde de unos objetos: dice qué datos tienen, sus **propiedades**, y qué saben hacer, sus **métodos**. Un **objeto** es cada cosa hecha con ese molde.

El **constructor** se escribe dentro de la clase, con el mismo nombre que ella: dice qué datos hay que dar para crear un objeto.

```dart
class Entradas {
  Entradas(this.a, this.b);

  final bool a;
  final bool b;
}

final entradas = Entradas(true, false);   // un objeto
entradas.a;                               // true
```

- **`this.a` en el constructor** guarda el argumento en la propiedad `a`, sin escribir nada más.
- Un objeto se crea llamando a la clase como si fuera una función. En Dart no hace falta `new`.
- Las propiedades y los métodos se usan con punto: `entradas.a`.
- Dentro de los métodos de una clase, **`this`** es el objeto con el que se ha llamado.
- **`const` delante del constructor** permite crear objetos constantes, si todas sus propiedades son `final`: `const Entradas(true, false)`.
- Dos objetos de una clase **son `==` solo si son el mismo objeto**, aunque tengan los mismos datos. Para compararlos por contenido, la clase tendría que decirlo.

### Parámetros con nombre, required y valor por defecto

Los parámetros escritos **entre llaves** son **con nombre**: al llamar, se dan con su nombre, en cualquier orden, y se pueden omitir.

```dart
class Entradas {
  const Entradas({this.a = false, this.b = false});

  final bool a;
  final bool b;
}

const Entradas();              // a = false, b = false
const Entradas(b: true);       // a = false, b = true
```

- **`= false`** es el **valor por defecto**: el que se usa si no se da.
- Un parámetro con nombre sin valor por defecto tiene que admitir `null`, o llevar **`required`** delante, que lo hace obligatorio: `required this.texto`.
- Con nombre, se entiende qué es cada valor: `Entradas(a: true, b: false)` se lee mejor que `Entradas(true, false)`.

### Getters: propiedades calculadas

Un **getter**, con **`get`**, parece una propiedad pero no guarda nada: calcula su valor cada vez que se lee.

```dart
class Entradas {
  const Entradas({this.a = false, this.b = false});

  final bool a;
  final bool b;

  bool get iguales => a == b;
}
```

Se lee como una propiedad, sin paréntesis: `entradas.iguales`. Siempre corresponde a A y B, y no puede quedarse desfasado.

### Copias: copyWith

Si las propiedades son `final`, un objeto no se puede cambiar. Para «cambiarlo», se hace una **copia** con lo que cambia. La costumbre es un método **`copyWith`**, que se escribe a mano:

```dart
Entradas copyWith({bool? a, bool? b}) =>
    Entradas(a: a ?? this.a, b: b ?? this.b);
```

- Recibe lo que cambia, todo opcional y con `?`. Lo que no se da es `null`.
- **`a ?? this.a`** usa el valor nuevo si se ha dado y, si no, el de ahora.

```dart
final antes = Entradas();                    // a = false
final despues = antes.copyWith(a: !antes.a); // a = true; antes sigue con a = false
```

### enum

Un **`enum`** es una lista cerrada de valores. Cada valor es un objeto que ya existe y se usa con su nombre: `Puerta.and`. Sus nombres van en minúscula.

```dart
enum Puerta {
  and,
  or,
  not(usaB: false),
  xor;

  const Puerta({this.usaB = true});

  final bool usaB;

  bool calcular(bool a, bool b) => switch (this) {
    Puerta.and => a && b,
    Puerta.or => a || b,
    Puerta.not => !a,
    Puerta.xor => a != b,
  };
}
```

- **Puede tener un constructor `const` y propiedades `final`**, y cada valor se crea con sus datos. `and` no da nada y usa el valor por defecto; `not(usaB: false)` da el suyo.
- **El `;`** separa la lista de valores de lo que viene después.
- **Puede tener métodos y getters.** Dentro, `this` es el valor con el que se llama: en `Puerta.not.calcular(true, false)`, `this` es `not`, y da `false`.
- **`switch (this)`** no necesita `_` si tiene todos los valores. Si falta uno, la app no compila: el `switch` no es **exhaustivo**. Así no se puede olvidar ninguno.

Lo que traen todos los enum:

| Escritura | Qué da | Ejemplo |
|---|---|---|
| `Puerta.values` | La lista de todos los valores, en el orden en que se escribieron | `[and, or, not, xor]` |
| `lista[i]` | El elemento de la posición `i` de una lista, empezando en 0 | `Puerta.values[3]` es `xor` |
| `lista.length` | Cuántos elementos tiene la lista | `Puerta.values.length` es 4 |
| `puerta.index` | La posición del valor en esa lista | `Puerta.not.index` es 2 |
| `puerta.name` | Su nombre, como texto | `Puerta.xor.name` es `'xor'` |
| `texto.toUpperCase()` | El texto en mayúsculas | `'xor'.toUpperCase()` es `'XOR'` |

### Métodos de extensión

Una **extensión** añade métodos a un tipo que ya existe, sin tocarlo. Se escribe con **`extension`**, un nombre y **`on`** el tipo:

```dart
extension Bit on bool {
  String comoBit() => this ? '1' : '0';
}
```

Después se usa como si fuera del tipo: `true.comoBit()` da `'1'`. Dentro, **`this`** es el valor con el que se llama.

### Herencia

Una clase puede **heredar** de otra con **`extends`**: tiene todo lo de la clase madre y añade lo suyo.

```dart
class CircuitoViewModel extends ChangeNotifier { … }
```

- **`@override`** marca un método que ya tiene la clase madre y que la hija sustituye por el suyo.
- **`super`** es la clase madre: `super.dispose()` ejecuta la versión de la madre. En un constructor, **`super.key`** pasa el parámetro `key` al constructor de la madre.

### Privado: el guion bajo

En Dart, un nombre que **empieza por `_`** es **privado**: solo se puede usar dentro de su archivo. Lo que no empieza por `_` es **público**.

```dart
Circuito _circuito = const Circuito();   // solo dentro de este archivo
Circuito get circuito => _circuito;      // todos, solo para leer
```

Así, una propiedad privada que se puede cambiar y un getter público con el mismo nombre sin `_` dejan leerla desde fuera, pero no cambiarla.

### late

**`late`** delante de una propiedad hace que su valor se calcule **la primera vez que se usa**, y no al crear el objeto. Sirve cuando el valor necesita algo que todavía no existe al crear el objeto:

```dart
class Saludo {
  Saludo(this.nombre);

  final String nombre;
  late final String texto = 'Hola, $nombre';   // se calcula al leer texto por primera vez
}
```

Se usa, por ejemplo, para crear algo a partir de lo que recibe un widget, como se ve en [`PageView`](#pageview-y-pagecontroller).

### Referencias a funciones

Un método escrito **sin paréntesis** es la función **sin ejecutarla**, para pasarla a quien la llamará después:

```dart
onTap: viewModel.cambiarA,           // lo mismo que () => viewModel.cambiarA()
onPuerta: viewModel.elegirPuerta,    // lo mismo que (puerta) => viewModel.elegirPuerta(puerta)
```

### Anotaciones

Una **anotación** empieza por `@` y da información sobre lo que va debajo, como `@override` o `@Preview`. La leen el analizador y el compilador.

### Palabras y símbolos de Dart

Resumen de todo lo que aparece en el código de la práctica:

| Palabra o símbolo | Qué hace | Ejemplo |
|---|---|---|
| `import` | Trae otro archivo o un paquete ([`import`](#librerías-e-import)) | `import 'puerta.dart';` |
| `//` y `;` | Un comentario y el fin de una instrucción ([comentarios](#comentarios-y-punto-y-coma)) | |
| `var`, `final`, `const` | Una variable, un valor fijo y una constante ([`var`, `final` y `const`](#var-final-y-const)) | `final circuito = …` |
| `bool`, `String`, `int`, `double` | Los [tipos básicos](#tipos-básicos) | `final bool a;` |
| `true` y `false` | Los dos valores de un `bool` | |
| `&&`, `\|\|`, `!`, `==`, `!=` | Los [operadores lógicos](#operadores-lógicos) | `a != b` |
| `? :` | Un valor u otro según una condición ([`?:`](#el-operador--y-switch-como-expresiones)) | `valor ? encendido : apagado` |
| `switch` y `=>` | Elige entre varios casos | `Puerta.and => a && b,` |
| `void` y `return` | Una [función](#funciones) que no devuelve nada, y devolver un valor | `void cambiarA() { … }` |
| `=>` | El resultado de una función de una sola expresión | `bool get salida => …;` |
| `null`, `?`, `??` | Ningún valor, tipo que [admite `null`](#tipos-que-admiten-null), y valor si es `null` | `a ?? this.a` |
| `(…) => …` | Una [función anónima](#funciones-anónimas-y-tipos-función) | `(pagina) => …` |
| `< >` | Un parámetro de tipo | `ValueChanged<Puerta>` |
| `class` y `this` | Una [clase](#clases-y-constructores), y el objeto con el que se llama | `this.a` |
| `{ … }` en los parámetros | Parámetros [con nombre](#parámetros-con-nombre-required-y-valor-por-defecto) | `{this.a = false}` |
| `required` | Un parámetro con nombre obligatorio | `required this.texto` |
| `get` | Un [getter](#getters-propiedades-calculadas) | `bool get salida => …;` |
| `enum` | Una [lista cerrada de valores](#enum) | `enum Puerta` |
| `extension … on` | Un [método de extensión](#métodos-de-extensión) | `extension Bit on bool` |
| `extends`, `@override`, `super` | [Herencia](#herencia) | `extends StatelessWidget` |
| `_` al principio de un nombre | [Privado](#privado-el-guion-bajo) | `_circuito` |
| `late` | Se calcula al usarlo por primera vez ([`late`](#late)) | `late final PageController …` |
| `[ … ]` | Una lista | `children: [ … ]` |
| `0xFF00FF00` | Un número en [hexadecimal](#tipos-básicos) | `Color(0xFF00FF00)` |

---

## 3. Flutter

La forma de hacer pantallas escribiendo código de Dart. En Flutter, **todo lo que se ve es un widget**.

### Los widgets

Un **widget** es la descripción de un trozo de pantalla: un texto, un rectángulo, una columna… La pantalla se construye metiendo unos widgets dentro de otros, en un **árbol de widgets**:

```dart
Center(
  child: Text('Puertas lógicas'),
)
```

- Un widget se crea como cualquier objeto, con sus parámetros con nombre.
- **`child`** es el widget de dentro, cuando hay uno solo; **`children`**, una lista de widgets, cuando hay varios.
- Si un widget no cambia nunca, se puede crear con **`const`** delante, y Flutter no lo vuelve a crear.

### StatelessWidget

Para hacer un widget propio, se escribe una clase que hereda de **`StatelessWidget`**: un widget **sin estado**, que dibuja lo que recibe y no guarda nada que cambie.

```dart
class Titulo extends StatelessWidget {
  const Titulo({super.key, required this.texto});

  final String texto;

  @override
  Widget build(BuildContext context) {
    return Center(child: Text(texto));
  }
}
```

- **Lo que recibe** va en propiedades `final`, que se dan en el constructor.
- **`build`** dice cómo se dibuja: devuelve otro widget. Lleva `@override` porque sustituye el de `StatelessWidget`.
- **`BuildContext context`** dice dónde está el widget en el árbol. Flutter lo pasa a `build`.
- **`super.key`** es un parámetro que llevan todos los widgets, por costumbre. Sirve para que Flutter distinga widgets iguales.

### Los tamaños: píxeles lógicos

Los tamaños de Flutter, como `16` o `fontSize: 36`, son **píxeles lógicos**: miden lo mismo a la vista en cualquier pantalla, aunque tenga más o menos píxeles. Se escriben como números, sin unidad. Los tamaños de letra crecen además si en los ajustes del móvil se elige una letra más grande.

### Los colores

**`Color(0xFF00FF00)`** es un color escrito en hexadecimal. Detrás de `0x` van cuatro parejas de cifras, de `00` (nada) a `FF` (el máximo):

- la opacidad: `FF` es opaco;
- y luego el rojo, el verde y el azul: `00`, `FF` y `00` dan un verde puro, el más intenso.

Con poca luz de cada uno sale un color oscuro: `Color(0xFF1B3A1F)` es un verde casi negro.

**`Colors.white`**, **`Colors.black`**, **`Colors.grey`** y los demás colores de **`Colors`** ya vienen hechos.

**Lo claro que es un color.** `color.computeLuminance()` da un número de 0 (negro) a 1 (blanco). Sirve para elegir el color de un texto que se lea sobre ese fondo:

```dart
color: fondo.computeLuminance() > 0.5 ? Colors.black : Colors.white,
```

### Text y TextStyle

**`Text(texto)`** escribe un texto. Su aspecto se da con **`style: TextStyle(…)`**:

- `color`, como `Colors.white`;
- `fontSize`, el tamaño de la letra;
- `fontWeight`, el grosor: `FontWeight.bold` es negrita.

```dart
Text(
  'Puertas lógicas',
  style: TextStyle(fontSize: 28, fontWeight: FontWeight.bold),
)
```

### Column, Row y Center

| Widget | Coloca… |
|---|---|
| **`Column`** | sus `children`, uno debajo de otro |
| **`Row`** | sus `children`, uno al lado de otro |
| **`Center`** | su `child`, en el centro |

```dart
Column(
  spacing: 16,
  children: [
    Text('Arriba'),
    Text('Abajo'),
  ],
)
```

**`spacing: 16`** deja 16 píxeles lógicos entre un elemento y el siguiente.

### Padding

**`Padding`** deja un margen alrededor de su `child`:

```dart
Padding(
  padding: const EdgeInsets.all(16),
  child: Text('Puertas lógicas'),
)
```

El margen va en su parámetro **`padding`**, y se da con **`EdgeInsets`**:

- `EdgeInsets.all(16)`: 16 por los cuatro lados;
- `EdgeInsets.symmetric(horizontal: 6)`: 6 solo a izquierda y derecha.

### Container y BoxDecoration

**`Container`** es una caja que puede tener color, forma, tamaño y un `child`.

```dart
Container(
  alignment: Alignment.center,
  decoration: BoxDecoration(
    color: Colors.white,
    borderRadius: BorderRadius.circular(16),
  ),
  child: Text('1'),
)
```

- **`decoration: BoxDecoration(…)`** dibuja el fondo: su `color` y, con `borderRadius: BorderRadius.circular(16)`, las esquinas redondeadas, de 16 de radio.
- **`border: Border.all(width: 6)`**, también en el `BoxDecoration`, dibuja un borde de 6 alrededor, negro si no se dice otro color. Sin `color`, la caja no tiene fondo: queda solo el borde, como un marco.
- **`alignment: Alignment.center`** pone el `child` en el centro. Además, con `alignment`, el `Container` **ocupa todo el sitio que se le da**.

### GestureDetector

**`GestureDetector`** detecta gestos sobre su `child`. Con **`onTap`**, al pulsar se ejecuta esa función:

```dart
GestureDetector(
  onTap: () { … },
  child: Container(…),
)
```

Si `onTap` es `null`, el toque no hace nada. Así, un mismo widget sirve para algo que se pulsa y para algo que no.

### Expanded

Dentro de una `Column` o una `Row`, **`Expanded`** hace que su `child` ocupe una parte del sitio **en proporción** a su **`flex`**. Cada uno recibe su `flex` dividido entre la suma de todos:

```dart
Column(
  children: [
    Expanded(flex: 1, child: …),   // 1/3 del alto
    Expanded(flex: 2, child: …),   // 2/3 del alto
  ],
)
```

- En una `Column` reparte el **alto**; en una `Row`, el **ancho**. Sin `flex`, vale 1: dos `Expanded` en una `Row` ocupan la mitad cada uno.
- Es la forma de dar tamaños en **porcentaje**: el reparto es el mismo en cualquier pantalla, también al girarla.
- Solo se puede usar directamente dentro de una `Column` o una `Row`.

### Spacer

**`Spacer`** es un hueco: no dibuja nada, solo ocupa sitio. En una `Row` o una `Column` ocupa lo mismo que un `Expanded`:

```dart
Row(
  children: [
    Expanded(child: …),   // la mitad del ancho
    const Spacer(),       // la otra mitad, vacía
  ],
)
```

Sin el `Spacer`, el `Expanded` sería el único y ocuparía todo el ancho.

### FractionallySizedBox

**`FractionallySizedBox`** da a su `child` una parte del sitio que tiene. Con **`widthFactor: 0.5`**, la mitad del ancho; con `0.3`, el 30 %:

```dart
Center(
  child: FractionallySizedBox(widthFactor: 0.5, child: …),
)
```

Dentro de un `Center`, esa parte queda en el centro.

### Stack

**`Stack`** pone sus `children` **uno encima de otro**: el primero, abajo, y cada uno de los siguientes, encima del anterior.

```dart
Stack(
  fit: StackFit.expand,
  children: [
    const Marco(),          // abajo
    PageView.builder(…),    // encima
  ],
)
```

- **`fit: StackFit.expand`** hace que todos ocupen el sitio entero del `Stack`.
- Lo de encima recibe los toques primero. Si una caja con borde fuera encima de un carrusel, se los quedaría y el carrusel no se podría deslizar.

### Scaffold y SafeArea

- **`Scaffold`** es el armazón de una pantalla de Material: le da el fondo y el estilo del tema. Su contenido va en **`body`**.
- **`SafeArea`** aparta su `child` de las zonas que tapa el sistema: la barra de estado, arriba, y la de navegación, abajo. Al girar el móvil, esas zonas cambian, y el margen con ellas.

### Material 3 y MaterialApp

**Material 3** es el sistema de diseño de Google: los componentes, como `Scaffold`, y su aspecto. En Flutter vienen en el paquete `material_ui`.

**`MaterialApp`** es el widget de fuera de una app de Material: le da el tema y dice qué pantalla se ve.

- **`home`**: la pantalla que se ve al abrir.
- **`title`**: el nombre de la app para el sistema.
- **`debugShowCheckedModeBanner: false`**: quita la etiqueta «DEBUG» que Flutter pone en la esquina mientras se prueba.

### main y runApp

Una app de Dart empieza en la función **`main`**. En Flutter, `main` llama a **`runApp`** con el widget de fuera de la app:

```dart
void main() {
  runApp(const MaterialApp(home: Titulo(texto: 'Puertas lógicas')));
}
```

### La vista previa de widgets

Una función marcada con **`@Preview`** que devuelve un widget se dibuja en el panel **Flutter Widget Preview** de VS Code, sin ejecutar la app en el emulador. Sirve para ver cómo queda una parte de la pantalla mientras se escribe.

```dart
@Preview(name: 'Título', size: Size(360, 80))
Widget tituloPreview() => const Titulo(texto: 'Puertas lógicas');
```

- La función **no tiene parámetros** y está fuera de cualquier clase: dentro se crea lo que se quiere ver, con datos de ejemplo.
- `name` es el nombre que sale encima de la vista previa, y `size` su tamaño, un **`Size`** con el ancho y el alto en píxeles lógicos.
- El panel se abre con su icono en la barra de la izquierda, o con **Ctrl + Mayús + P** › *Flutter: Show Widget Preview*. Muestra las vistas previas del archivo abierto.
- La vista previa es la app de verdad, en pequeño: se pulsa y se desliza con el ratón. Lo que no puede es girar el móvil: eso se prueba en el emulador.
- Al guardar un archivo, se actualiza sola.
- `Preview` viene de `package:flutter/widget_previews.dart`, que **Ctrl + .** añade.

### La pantalla en piezas, de arriba abajo

Una pantalla se escribe **como se describe**: primero sus partes grandes, con nombre, y después cada parte por dentro. Es el diseño **descendente**, o de arriba abajo.

```dart
Column(
  children: [
    Titulo(),
    Entradas(),
    Resultado(),
  ],
)
```

Leído así, el `build` dice **qué hay** en la pantalla, no cómo se dibuja cada cosa. Cada pieza es otro widget, que a su vez se divide en otros más pequeños hasta llegar a los que ya existen, como `Text` o `Container`.

**Se construye por niveles:**

1. **El esqueleto.** La pantalla, con todas sus piezas. Cada pieza ya tiene su **constructor** completo, lo que recibe y a quién avisa, pero su `build` es **provisional**: un rectángulo con su nombre. Ya se puede ver en la [vista previa](#la-vista-previa-de-widgets) cómo se reparte la pantalla.
2. **Las piezas.** Se cambia el `build` de cada una, de una en una. La pantalla no se toca, porque los constructores no cambian.
3. **Los detalles.** Lo más complicado va en su propia pieza, también dividida en otras más pequeñas.

**Una clase, un nivel.** Cada widget se queda en su nivel: la pantalla coloca las piezas, una pieza coloca sus paneles, y el panel se dibuja. Si un `build` mezcla niveles, por ejemplo la pantalla con el detalle de cada panel, se saca una pieza con nombre.

**El tamaño lo decide quien usa la pieza.** La pantalla mete cada pieza en un [`Expanded`](#expanded), y la pieza ocupa todo el sitio que le dan:

```dart
// En la pantalla: cuánto alto ocupa
Expanded(flex: 2, child: Resultado(circuito: circuito)),
```

`Expanded` solo lo puede poner la pantalla, que es la que tiene la `Column`. La pieza no sabe dónde está: solo usa el sitio que le dan.

---

## 4. El estado

### El estado y la reconstrucción

El **estado** son los datos que necesita una pantalla para dibujarse en un momento dado. En la práctica, el circuito: A, B y la puerta.

La pantalla **no se cambia a mano**: dibuja el estado. Cuando el estado cambia, se avisa a Flutter, que vuelve a ejecutar el `build` de los widgets afectados y redibuja la pantalla con los valores nuevos. Eso es la **reconstrucción** (*rebuild*). Flutter compara lo nuevo con lo que había y solo cambia en la pantalla lo que es distinto.

Si el estado cambia **sin avisar**, Flutter no se entera, y la pantalla sigue igual.

### StatefulWidget y setState

Un widget que **guarda algo que cambia** se escribe con **dos clases**: el widget, que hereda de **`StatefulWidget`**, y su **estado**, que hereda de **`State`**:

```dart
class Interruptor extends StatefulWidget {
  const Interruptor({super.key});

  @override
  State<Interruptor> createState() => _InterruptorState();
}

class _InterruptorState extends State<Interruptor> {
  bool a = false;

  @override
  Widget build(BuildContext context) {
    return GestureDetector(
      onTap: () => setState(() => a = !a),
      child: Text(a ? '1' : '0'),
    );
  }
}
```

- **El widget** tiene lo que recibe, en propiedades `final`, y **`createState`**, que crea su estado.
- **El estado**, normalmente privado (`_InterruptorState`), tiene lo que cambia y el `build`. Dentro, **`widget`** es el widget: `widget.puerta` es la propiedad `puerta` que recibió.
- **`setState(() => …)`** cambia el estado **y avisa** a Flutter, que vuelve a ejecutar `build`.
- **El objeto de estado dura** mientras el widget siga en el mismo sitio del árbol: en cada reconstrucción, el widget se crea de nuevo, pero el estado es el mismo.
- **`dispose`** se ejecuta cuando el widget desaparece del árbol, para liberar lo que el estado haya creado.

Un `StatelessWidget` que pasa a guardar algo se convierte en `StatefulWidget` sin cambiar su constructor, así que quien lo usa no cambia. VS Code lo hace solo: con el cursor en el nombre de la clase, **Ctrl + .** › *Convert to StatefulWidget*.

### Elevar el estado

Un widget puede guardar su estado él mismo o recibirlo de fuera. **Elevar el estado** es sacarlo a quien lo usa:

- el widget **recibe** el valor que muestra, en su constructor;
- y **avisa** con una función cuando algo debería cambiar, sin cambiarlo él.

```dart
class SelectorPuerta extends StatefulWidget {
  const SelectorPuerta({super.key, required this.puerta, required this.onPuerta});

  final Puerta puerta;
  final ValueChanged<Puerta> onPuerta;
```

`SelectorPuerta` no decide qué puerta hay: recibe `puerta` y avisa con `onPuerta`. Así:

- el estado está **en un solo sitio**, y nadie tiene una copia distinta;
- el widget sirve **en cualquier pantalla**, porque no sabe de dónde viene el valor.

Los nombres de las funciones que avisan suelen empezar por **`on`**: `onTap`, `onPuerta`.

### PageView y PageController

Un **`PageView`** es un **carrusel**: pone las páginas una al lado de otra, y se pasa de una a otra deslizando con el dedo.

```dart
PageView.builder(
  controller: carrusel,
  itemCount: 4,
  onPageChanged: (pagina) { … },
  itemBuilder: (context, pagina) => Text(Puerta.values[pagina].nombre),
)
```

- **`itemCount`**: cuántas páginas hay.
- **`itemBuilder`**: una función que dibuja cada página. Recibe su número, empezando en 0.
- **`onPageChanged`**: se ejecuta cuando otra página pasa a estar en el centro, al pasar de la mitad del deslizamiento, con el número de esa página.

Su estado, en qué página está, lo guarda un **`PageController`**:

```dart
late final PageController carrusel = PageController(
  initialPage: 0,
  viewportFraction: 0.4,
);
```

- **`initialPage`**: la página en la que empieza.
- **`viewportFraction`**: cuánto del ancho ocupa cada página. Con `0.4`, el 40 %, y se ven trozos de las vecinas.
- Tiene que durar entre una reconstrucción y la siguiente, así que se guarda en el estado de un `StatefulWidget`, y se libera en su `dispose`: `carrusel.dispose()`.

### ScrollBehavior: arrastrar con el ratón

Flutter, de serie, deja arrastrar lo que se desliza (un `PageView`, una lista) con el dedo, el lápiz y el touchpad, pero **no con el ratón**: en el ordenador, la rueda o la barra de desplazamiento hacen ese trabajo. En un carrusel sin barra, como el de las puertas, en Chrome no habría forma cómoda de cambiar de página.

Se cambia para toda la app en el `MaterialApp`, con `scrollBehavior`:

```dart
MaterialApp(
  scrollBehavior: const MaterialScrollBehavior().copyWith(
    dragDevices: PointerDeviceKind.values.toSet(),
  ),
  home: const PantallaPuertas(),
)
```

- **`MaterialScrollBehavior`** es el comportamiento de serie, y **`copyWith`** lo copia con un cambio, como el [`copyWith`](#copias-copywith) de `Circuito`.
- **`dragDevices`** es el conjunto de dispositivos con los que se puede arrastrar. `PointerDeviceKind.values` es la lista de todos (dedo, ratón, lápiz, touchpad…), y **`toSet()`** la convierte en conjunto.
- **El `const` pasa de `MaterialApp` a la pantalla**: `copyWith` crea el objeto al ejecutarse, así que `MaterialApp` ya no puede ser `const`.
- En el móvil no cambia nada: con el dedo ya se arrastraba.

---

## 5. Flutter en Android

### La ventana de Flutter

Una app de Flutter para Android es una app Android con **una sola ventana**, una Activity llamada `MainActivity`, que está en la carpeta `android/`. Esa ventana arranca Flutter y le deja **toda la pantalla**: desde ahí, todo lo que se ve lo dibuja Flutter con sus widgets.

Por eso el código de la app no toca nada de Android: está todo en `lib/`, en Dart.

### El giro de pantalla en Flutter

En una app Android normal, **al girar el móvil, Android destruye la ventana y la vuelve a crear**, y lo que guardaba se pierde si no está fuera de ella.

Una app de Flutter **no**. Su manifiesto, `AndroidManifest.xml`, le dice a Android que la ventana se encarga ella misma de los cambios de orientación y de tamaño:

```xml
android:configChanges="orientation|keyboardHidden|keyboard|screenSize|…"
```

Así, al girar:

- **la ventana no se destruye**, y Flutter sigue en marcha;
- Flutter recibe el ancho y el alto nuevos, y **reconstruye** los widgets para ellos;
- **los objetos de estado siguen siendo los mismos**: los `State` de los `StatefulWidget` y lo que se haya creado en `main`. No se pierde nada.

---

## 6. La arquitectura

### Requisitos y decisiones de diseño

Un **requisito** es algo que la app tiene que hacer, dicho desde fuera, como lo diría quien la usa: «al girar el móvil no se pierde nada». Se numeran (R1, R2…) para poder decir qué parte del código cumple cada uno y cómo se comprueba.

Una **decisión de diseño** es cómo se cumple un requisito cuando hay varias formas, con su porqué. Por ejemplo, calcular la salida cada vez en lugar de guardarla.

### Las capas

El código se reparte en **capas**, cada una con un solo trabajo. Cada capa **solo conoce la de debajo**:

| Capa | Qué hace | No hace |
|---|---|---|
| **Pantalla** | Dibuja el estado y avisa de lo que se pulsa | Calcular ni guardar el estado |
| **ViewModel** | Guarda el estado, lo cambia cuando la pantalla avisa y avisa de cada cambio | Dibujar |
| **Modelo** | Dice qué forma tienen los datos y hace los cálculos que solo dependen de ellos | Depender de Flutter ni de las demás capas |

- **El modelo** es Dart puro: no importa nada de Flutter. Se podría usar igual en un programa de consola.
- La clase del modelo con **todo lo que necesita la pantalla** para dibujarse se llama el **estado de la pantalla**.
- Se construyen **de abajo arriba**: el modelo, que no depende de nada; la pantalla; y el ViewModel, que une las dos.

Si cambia una capa, las demás no se tocan: si se añade un valor a un `enum` del modelo, la pantalla lo muestra sin cambiar nada.

### El ViewModel

Un **ViewModel** es una clase que guarda el estado de una pantalla **fuera de ella**:

- recibe los avisos de la pantalla, con sus métodos públicos, como `cambiarA()`;
- cambia el estado;
- y **avisa** de cada cambio, para que la pantalla se reconstruya.

Con el estado en un ViewModel, la pantalla **solo dibuja**: puede ser un `StatelessWidget`. Y el estado se puede leer desde cualquier widget que tenga el ViewModel.

El ViewModel se crea **una sola vez**, por ejemplo en `main`, y se da a la pantalla en su constructor. Si se creara dentro de un `build`, cada reconstrucción crearía uno nuevo, con el estado del inicio.

### ChangeNotifier y notifyListeners

Un ViewModel de Flutter se escribe [heredando](#herencia) de **`ChangeNotifier`**: una clase que sabe **avisar a quien la escuche**. Viene con Flutter, sin paquetes extra.

```dart
class CircuitoViewModel extends ChangeNotifier {
  Circuito _circuito = const Circuito();

  Circuito get circuito => _circuito;

  void cambiarA() {
    _circuito = _circuito.copyWith(a: !_circuito.a);
    notifyListeners();
  }
}
```

- El estado va en una propiedad [privada](#privado-el-guion-bajo), y hacia fuera se ofrece un getter, que solo deja leerlo. Así, solo el ViewModel cambia el estado.
- **`notifyListeners()`** avisa a todos los que escuchan. Se llama **después de cada cambio**; si se olvida, nadie se entera.
- `notifyListeners()` **siempre avisa**, aunque el valor nuevo sea igual al anterior.

### ListenableBuilder

**`ListenableBuilder`** escucha a un `ChangeNotifier` y, **cada vez que avisa**, vuelve a ejecutar su `builder`:

```dart
ListenableBuilder(
  listenable: viewModel,
  builder: (context, child) {
    final circuito = viewModel.circuito;
    return Text(circuito.salida.comoBit());
  },
)
```

- **`listenable`**: a quién escucha.
- **`builder`**: una función que devuelve el widget, leyendo el estado del ViewModel. Su parámetro `child` sirve para una parte que no cambia; aquí no se usa.
- Hace el trabajo de `setState`, pero el aviso viene del ViewModel.

### El flujo unidireccional de datos

El estado **baja** del ViewModel a la pantalla, y los eventos **suben** de la pantalla al ViewModel:

```
   ViewModel  ──── el estado baja ────▶  Pantalla
   ViewModel  ◀─── los eventos suben ──  Pantalla
```

1. La pantalla dibuja el estado que recibe.
2. La pantalla, al pulsar algo, avisa al ViewModel. No cambia nada ella.
3. El ViewModel cambia el estado y llama a `notifyListeners()`.
4. El `ListenableBuilder` reconstruye la pantalla con el estado nuevo.

Como los datos solo van en un sentido, siempre se sabe **quién cambia el estado**, el ViewModel, y **qué se ve**, lo que dice el estado.
