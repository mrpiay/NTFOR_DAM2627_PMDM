# La entrevista · La app misterio

Una empresa convoca a una entrevista y pide una demo: **una app en media hora**. Hay dos restricciones:

1. **No se puede usar un entorno de desarrollo local.** Ni Android Studio ni VS Code: solo un navegador.
2. **No se puede usar IA ni copiar y pegar una app ya hecha.** El código se escribe a mano.

La primera se resuelve con **[DartPad](https://dartpad.dev)**, que ejecuta Flutter en el navegador, sin instalar nada.

Para la segunda hay un **truco**: escribir a mano una app muy corta, la **app maestra**, que descarga y ejecuta otra app, ya compilada o escrita en un repositorio propio de GitHub.

Esa otra es la **app misterio**: nadie sabe qué es hasta que se pulsa **Run**.

## Una app que ejecuta una web app

La app maestra es como un navegador pequeño metido en una app: dentro tiene un **marco** (un `iframe`), y en el marco se ejecuta una **web app**.

En los móviles se hace a menudo y tiene nombre: **app híbrida**. Es una app nativa cuyo contenido es una web app, que se ve dentro de un **WebView**. Así se cambia la web sin publicar otra versión de la app.

Hay dos formas de darle la web app al marco, y cada una es una app maestra:

| App maestra | Qué recibe el marco | Qué trae de GitHub |
|---|---|---|
| `descarga` | `src`: **dónde está** la web app | Una app de Flutter ya compilada para web |
| `evalua` | `srcdoc`: **el código** de la web app, en un texto | Un archivo con HTML y JavaScript |

**El límite de `src`:** cada web decide si deja que la metan en un marco.

| Web | ¿Se puede meter en el marco? |
|---|---|
| Una app propia en GitHub Pages | Sí |
| Un vídeo de YouTube (`/embed/…`) o un mapa de OpenStreetMap | Sí: están pensados para eso |
| Google o GitHub | No: lo prohíben con la cabecera `X-Frame-Options`, para que nadie ponga su página dentro de otra y engañe al usuario |

Con `srcdoc` no hay ese límite, porque no se pide nada a ninguna web: la app maestra ya tiene el código.

## Paso 1 · `descarga`: ejecutar una app ya compilada

1. Abrir [dartpad.dev](https://dartpad.dev). Sale una app de ejemplo, en `main.dart`.
2. Pulsar dentro del código, **Ctrl + A**, y escribir esto encima. Los comentarios (`//`) explican cada parte y no hace falta escribirlos:

```dart
import 'dart:js_interop';
import 'dart:js_interop_unsafe';

import 'package:flutter/widgets.dart';

// Dónde está la app misterio, ya compilada
const direccion = 'https://mrpiay.github.io/NTFOR_DAM2627_PMDM/misterio/';

void main() {
  // La app entera es un solo widget: una pieza de HTML dentro de Flutter
  runApp(
    HtmlElementView.fromTagName(
      tagName: 'iframe', // la pieza es un marco
      // Flutter llama a esta función cuando ya ha creado el marco
      onElementCreated: (marco) {
        // Qué página abre el marco
        (marco as JSObject)['src'] = direccion.toJS;
      },
    ),
  );
}
```

3. Pulsar **Run** y descubrir el misterio.

| Import | Para qué |
|---|---|
| `package:flutter/widgets.dart` | Los widgets básicos de Flutter: `runApp` y `HtmlElementView`. No hace falta `material_ui`, porque no hay botones ni `Scaffold` |
| `dart:js_interop` | Para hablar con el navegador: `JSObject` y `.toJS` |
| `dart:js_interop_unsafe` | Para cambiar una propiedad de un objeto del navegador por su nombre, como en `marco['src']`. Se llama *unsafe* porque Dart no comprueba si ese nombre existe |

**Qué pasa al pulsar Run**

1. `runApp` muestra un único widget, que ocupa toda la pantalla: `HtmlElementView`.
2. Flutter crea en la página un `<iframe>` vacío.
3. Con el marco ya creado, Flutter llama a `onElementCreated` y se lo pasa como `marco`.
4. Para Dart, `marco` es un `Object` cualquiera. `as JSObject` le dice que es un objeto del navegador, y así se puede usar `['src']`.
5. `direccion.toJS` convierte el `String` de Dart en un texto de JavaScript, y se guarda en `src`.
6. El marco abre esa dirección: GitHub Pages le sirve la app misterio y el navegador la ejecuta.

### La web app, servida desde GitHub Pages

La app maestra muestra la web app que **GitHub Pages** sirve en `direccion`. Es la app misterio: hecha con Flutter, compilada con `flutter build web` y subida a la carpeta `misterio` del repositorio, como la de [puertas lógicas](https://mrpiay.github.io/NTFOR_DAM2627_PMDM/logic/).

GitHub puede dar el mismo archivo de dos formas, y solo una vale para el marco:

| Dirección | Cómo lo da GitHub | En el marco |
|---|---|---|
| `raw.githubusercontent.com/…` (el repositorio) | Como **texto**, y prohíbe ejecutar scripts | Se ve el código, pero no se ejecuta |
| `mrpiay.github.io/…` (GitHub Pages) | Como **página web** | Se ejecuta la app |

Además, una app de Flutter compilada no es un solo archivo, sino una carpeta: `index.html`, `main.dart.js`, `flutter_bootstrap.js`, `assets`… El marco abre `index.html`, y este va pidiendo los demás. Hace falta un **servidor web** que los entregue, y GitHub Pages es un servidor web gratuito, dentro del propio GitHub.

**¿Y si se lee `index.html` como texto y se le da al marco con `srcdoc`, como en el paso 2?** No funciona. Leer un archivo trae solo ese archivo. `index.html` dice «ahora carga `flutter_bootstrap.js`», el marco lo busca y no lo encuentra, porque nadie lo sirve. La pantalla se queda en blanco.

Con `misterio.html` del paso 2 sí funciona, porque todo el juego está dentro de ese único archivo: no pide nada más.

### Otra app con la misma maestra

1. En `direccion`, cambiar `misterio` por `logic`:

```dart
const direccion = 'https://mrpiay.github.io/NTFOR_DAM2627_PMDM/logic/';
```

2. Pulsar **Run**: sale la app de puertas lógicas.

La app maestra no sabe qué app muestra: solo tiene una dirección. Vale cualquier app de Flutter compilada para web y publicada en GitHub Pages, también la de un repositorio propio.

## Paso 2 · `evalua`: ejecutar un texto

### Añadir la biblioteca `http`

1. A la izquierda, abrir **`pubspec.yaml`**.
2. Debajo de `material_ui:`, añadir `http:` a la misma altura:

```yaml
  material_ui:
  http:
```

3. Pulsar **Pub get** y esperar a que la consola diga `Changed 3 dependencies!`.

`dart:` viene con Dart; `package:` es una biblioteca de fuera, que hay que añadir en `pubspec.yaml` y descargar con **Pub get**. Por eso `http` necesita este paso y `dart:js_interop` no. Si falta, sale el error `Target of URI doesn't exist: 'package:http/http.dart'`.

### El código

1. Volver a **`main.dart`** y dejarlo así. Los comentarios no hace falta escribirlos:

```dart
import 'dart:js_interop';
import 'dart:js_interop_unsafe';

import 'package:flutter/widgets.dart';
import 'package:http/http.dart' as http;

// Dónde está el texto con el código del juego
const direccion =
    'https://raw.githubusercontent.com/mrpiay/NTFOR_DAM2627_PMDM/main/2026_12_14-18/actividades/misterio.html';

void main() async {
  // Descarga el texto y espera a tenerlo antes de seguir
  final codigo = await http.read(Uri.parse(direccion));
  runApp(
    HtmlElementView.fromTagName(
      tagName: 'iframe', // la pieza es un marco
      // Flutter llama a esta función cuando ya ha creado el marco
      onElementCreated: (marco) {
        // El código de la página que muestra el marco
        (marco as JSObject)['srcdoc'] = codigo.toJS;
      },
    ),
  );
}
```

2. Pulsar **Run**: sale el mismo juego.

| Import | Para qué |
|---|---|
| `package:http/http.dart` as `http` | Descargar de Internet. `as http` hace que sus funciones se escriban `http.read` |

**Qué pasa al pulsar Run**

1. `http.read` descarga [`misterio.html`](misterio.html) del repositorio (`raw`). Aquí no hace falta GitHub Pages: el archivo se lee como texto.
2. `await` espera a que termine la descarga, y el texto queda en `codigo`, un `String`. Mientras tanto, la pantalla está vacía.
3. Con el texto ya en `codigo`, `runApp` muestra el `HtmlElementView` y Flutter crea el `<iframe>`, como en el paso 1.
4. En `onElementCreated`, el texto va a `srcdoc` en lugar de una dirección a `src`.
5. El navegador lee el texto como si fuera una página, y ejecuta su HTML y su JavaScript: el juego.

### Verlo con un texto propio

1. Cambiar la línea `final codigo = …` por esta:

```dart
  final codigo = '<h1>Hola</h1><script>document.write(2 + 3 * 4)</script>';
```

2. Pulsar **Run**: salen `Hola` y `14`. La cuenta estaba dentro de un texto y el navegador la ha hecho.

## Qué cambia de una a otra

| | `descarga` | `evalua` |
|---|---|---|
| Lo que hay en GitHub | Flutter compilado: una carpeta con muchos archivos | Un solo archivo de texto, con HTML y JavaScript |
| El lenguaje del juego | Dart | JavaScript |
| Para cambiar el juego | Se cambia el código, se vuelve a compilar y se sube | Se cambia el texto en GitHub |

**¿Por qué el texto no está en Dart?** Porque Dart se compila antes de ejecutarse y el navegador no lo entiende. JavaScript sí: es el lenguaje que el navegador lee y ejecuta directamente.

## Paso 3 · El código de la app misterio

Es la app de Flutter que ejecuta `descarga`: este código, compilado con `flutter build web` y publicado en GitHub Pages. También funciona pegado en el `main.dart` de DartPad:

```dart
import 'package:material_ui/material_ui.dart';

void main() => runApp(const Misterio());

class Misterio extends StatelessWidget {
  const Misterio({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      home: Scaffold(body: const Center(child: Parejas())),
    );
  }
}

// El juego: guarda las cartas y dibuja el tablero
class Parejas extends StatefulWidget {
  const Parejas({super.key});

  @override
  State<Parejas> createState() => _ParejasState();
}

class _ParejasState extends State<Parejas> {
  final cartas = ['🚀', '🚀', '🐧', '🐧', '🎮', '🎮', '🍕', '🍕'];
  final vistas = <int>[]; // las posiciones de las cartas destapadas
  int primera = -1; // la primera carta del intento, o -1 si no hay
  int intentos = 0;
  bool esperando = false;

  @override
  void initState() {
    super.initState();
    cartas.shuffle();
    cartas.insert(4, ''); // el centro no es una carta
  }

  Future<void> tocar(int i) async {
    if (esperando || i == 4 || vistas.contains(i)) return;
    setState(() => vistas.add(i));

    // Es la primera de las dos: se recuerda
    if (primera == -1) {
      primera = i;
      return;
    }
    // Es la segunda: un intento más
    final otra = primera;
    primera = -1;
    setState(() => intentos++);

    // No son iguales: se tapan al cabo de un segundo
    if (cartas[i] != cartas[otra]) {
      esperando = true;
      await Future.delayed(const Duration(seconds: 1));
      setState(() {
        vistas.remove(i);
        vistas.remove(otra);
      });
      esperando = false;
    }
  }

  // Una casilla: el contador, en el centro, o una carta
  Widget casilla(int i) {
    var texto = vistas.contains(i) ? cartas[i] : '';
    var color = vistas.contains(i) ? Colors.white : Colors.indigo;
    if (i == 4) {
      texto = '$intentos';
      color = vistas.length == 8 ? Colors.green : Colors.amber;
    }
    return GestureDetector(
      onTap: () => tocar(i),
      child: Container(
        width: 80,
        height: 80,
        margin: const EdgeInsets.all(4),
        alignment: Alignment.center,
        color: color,
        child: Text(texto, style: const TextStyle(fontSize: 40)),
      ),
    );
  }

  @override
  Widget build(BuildContext context) {
    return Column(
      mainAxisSize: MainAxisSize.min,
      children: [
        for (var fila = 0; fila < 3; fila++)
          Row(
            mainAxisSize: MainAxisSize.min,
            children: [
              for (var columna = 0; columna < 3; columna++)
                casilla(fila * 3 + columna),
            ],
          ),
      ],
    );
  }
}
```

| Código | Qué hace |
|---|---|
| `cartas` | Los 8 emojis, barajados. En la posición 4, la del centro, va el contador |
| `vistas` | Las posiciones destapadas. Con las 8, el centro se pone verde |
| `primera` | Recuerda la primera carta, para compararla con la segunda |
| `esperando` | Mientras se ven dos cartas distintas, no se puede tocar otra |
| `await Future.delayed(…)` | Espera un segundo sin congelar la app |
| `casilla(fila * 3 + columna)` | Pasa de fila y columna a una posición de 0 a 8 |

## Paso 4 · `interpreta`: el texto en Dart, en el emulador

`evalua` ejecuta un texto con HTML y JavaScript. Con la biblioteca **`flutter_eval`**, una app también puede ejecutar un texto con **código Flutter**: lo compila y lo interpreta mientras funciona. En DartPad no funciona, porque `flutter_eval` no funciona en el navegador. En Android sí.

El texto es [`misterio.dart`](misterio.dart), el mismo juego del paso 3. Solo cambia la primera línea: `import 'package:flutter/material.dart'` en lugar de `material_ui`. Es el nombre antiguo de la misma biblioteca de widgets, y es el único que conoce `flutter_eval`.

1. En una terminal, en la carpeta de los proyectos de Flutter:

```
flutter create interpreta
cd interpreta
flutter pub add http flutter_eval
```

2. Abrir la carpeta `interpreta` en Android Studio y sustituir todo `lib/main.dart` por esto. Los comentarios no hace falta escribirlos:

```dart
import 'package:flutter/widgets.dart';
import 'package:flutter_eval/flutter_eval.dart';
import 'package:http/http.dart' as http;

// Dónde está el texto con el código Flutter del juego
const direccion =
    'https://raw.githubusercontent.com/mrpiay/NTFOR_DAM2627_PMDM/main/2026_12_14-18/actividades/misterio.dart';

void main() async {
  // Descarga el texto y espera a tenerlo antes de seguir
  final codigo = await http.read(Uri.parse(direccion));
  // CompilerWidget compila el texto y dibuja lo que el texto dibuja
  runApp(
    CompilerWidget(
      // El texto, como el main.dart de un paquete llamado misterio
      packages: {
        'misterio': {'main.dart': codigo},
      },
      library: 'package:misterio/main.dart', // el archivo que se ejecuta
      function: 'Misterio.', // el constructor de la clase Misterio
    ),
  );
}
```

3. Borrar la carpeta `test`. Trae una prueba de ejemplo que busca la clase `MyApp`, que ya no existe, y Android Studio la marca en rojo.
4. Elegir el emulador y pulsar ▶. Tras el logo de Flutter, el juego tarda unos segundos en salir: es el tiempo de compilar el texto.

**Qué pasa al pulsar ▶**

1. `http.read` descarga [`misterio.dart`](misterio.dart) como texto, y `await` espera a tenerlo en `codigo`.
2. `runApp` muestra un único widget: `CompilerWidget`, de `flutter_eval`.
3. `CompilerWidget` toma el texto como si fuera el archivo `main.dart` de un paquete llamado `misterio` (`packages`) y lo compila. Es el tiempo de espera tras el logo de Flutter.
4. Busca en ese archivo (`library`) el constructor de la clase `Misterio` (`function: 'Misterio.'`, con el punto final) y lo ejecuta.
5. `Misterio` es una app de Flutter con su `MaterialApp`, y `CompilerWidget` dibuja lo que dibuja: el juego.

`flutter_eval` admite la mayoría de los widgets de uso común, pero no todos. Si el texto usa uno que no conoce, no compila.

## Paso 5 · Las APK, en un móvil real

El ▶ del emulador instala una versión de prueba. Para un móvil real se crea la **APK** final, el archivo que instala Android. Las APK de Flutter funcionan desde Android 7.

Son cuatro APK: el juego y las tres apps maestras.

| APK | Qué lleva dentro | Qué hace al abrirla | Internet |
|---|---|---|---|
| `misterio` | El juego, compilado | Muestra el juego, como cualquier app instalada | No |
| `descarga` | Un WebView | Abre la app misterio compilada para la web, servida desde GitHub Pages | Sí |
| `evalua` | Un WebView | Descarga `misterio.html` como texto y el WebView lo ejecuta | Sí |
| `interpreta` | `flutter_eval` | Descarga `misterio.dart` como texto, lo compila y lo dibuja | Sí |

Solo `misterio` lleva el juego dentro. Las apps maestras lo descargan cada vez que se abren: si cambia el juego en el repositorio, muestran el nuevo sin reinstalar nada.

### `misterio` para Android

1. En una terminal, en la carpeta de los proyectos de Flutter:

```
flutter create misterio
```

2. Abrir la carpeta `misterio` en Android Studio y sustituir todo `lib/main.dart` por el código del paso 3, el mismo de DartPad. El proyecto ya trae `material_ui`.
3. Borrar la carpeta `test`, como en el paso 4.

### DartPad y el móvil: la misma idea, piezas distintas

En DartPad, la app funciona **dentro del navegador** y usa sus piezas: el marco `<iframe>`. En el móvil no hay navegador alrededor: la app tiene que llevar uno dentro, el **WebView**, de la biblioteca `webview_flutter`. Por eso `descarga` y `evalua` no sirven tal cual en el móvil, aunque hagan lo mismo: mostrar una web.

| | DartPad (navegador) | Móvil (Android) |
|---|---|---|
| Lo que muestra la web | Un `<iframe>`, con `HtmlElementView` | Un WebView, con `WebViewWidget` |
| Biblioteca | `dart:js_interop`, que habla con el navegador | `webview_flutter` |
| `descarga`: abrir una dirección | `marco['src'] = direccion` | `loadRequest(Uri.parse(direccion))` |
| `evalua`: ejecutar un texto | `marco['srcdoc'] = codigo` | `loadHtmlString(codigo)` |
| `interpreta`: ejecutar código Flutter | No funciona: `flutter_eval` no funciona en el navegador | `CompilerWidget`, como en el paso 4 |

### `descarga` para Android

1. En una terminal, en la carpeta de los proyectos de Flutter:

```
flutter create descarga
cd descarga
flutter pub add webview_flutter
```

2. Abrir la carpeta `descarga` en Android Studio y sustituir todo `lib/main.dart` por esto. Los comentarios no hace falta escribirlos:

```dart
import 'package:flutter/widgets.dart';
import 'package:webview_flutter/webview_flutter.dart';

// Dónde está la app misterio, ya compilada
const direccion = 'https://mrpiay.github.io/NTFOR_DAM2627_PMDM/misterio/';

void main() {
  // Prepara Flutter para hablar con Android antes de runApp
  WidgetsFlutterBinding.ensureInitialized();
  // El controlador dice al WebView qué hacer
  final controlador = WebViewController()
    // Deja que la página ejecute su JavaScript
    ..setJavaScriptMode(JavaScriptMode.unrestricted)
    // Qué página abre: la dirección
    ..loadRequest(Uri.parse(direccion));
  // La app entera es un solo widget: el WebView, un navegador dentro de la app
  runApp(WebViewWidget(controller: controlador));
}
```

3. Borrar la carpeta `test`, como en el paso 4.

| Código | Qué hace |
|---|---|
| `WidgetsFlutterBinding.ensureInitialized()` | El WebView es una pieza de Android. Flutter tiene que estar listo para hablar con Android antes de crearlo, y antes de `runApp` aún no lo está |
| `WebViewController()` | El controlador: le dice al WebView qué hacer |
| `..` | Llama a varios métodos seguidos del mismo objeto, el controlador |
| `setJavaScriptMode(JavaScriptMode.unrestricted)` | Deja que la página ejecute su JavaScript. Sin esto, el WebView no lo ejecuta y el juego no funciona |
| `loadRequest(Uri.parse(direccion))` | Abre la dirección, como `src` |
| `WebViewWidget(controller: controlador)` | El widget que muestra en pantalla lo que carga el controlador |

### `evalua` para Android

1. En una terminal, en la carpeta de los proyectos de Flutter:

```
flutter create evalua
cd evalua
flutter pub add http webview_flutter
```

2. Abrir la carpeta `evalua` en Android Studio y sustituir todo `lib/main.dart` por esto. Los comentarios no hace falta escribirlos:

```dart
import 'package:flutter/widgets.dart';
import 'package:http/http.dart' as http;
import 'package:webview_flutter/webview_flutter.dart';

// Dónde está el texto con el código del juego
const direccion =
    'https://raw.githubusercontent.com/mrpiay/NTFOR_DAM2627_PMDM/main/2026_12_14-18/actividades/misterio.html';

void main() async {
  // Prepara Flutter para hablar con Android antes de runApp
  WidgetsFlutterBinding.ensureInitialized();
  // Descarga el texto y espera a tenerlo antes de seguir
  final codigo = await http.read(Uri.parse(direccion));
  // El controlador dice al WebView qué hacer
  final controlador = WebViewController()
    // Deja que la página ejecute su JavaScript
    ..setJavaScriptMode(JavaScriptMode.unrestricted)
    // El código de la página que muestra el WebView
    ..loadHtmlString(codigo);
  // La app entera es un solo widget: el WebView, un navegador dentro de la app
  runApp(WebViewWidget(controller: controlador));
}
```

3. Borrar la carpeta `test`, como en el paso 4.

Es `descarga` con dos cambios: primero `http.read` descarga el texto, como en el paso 2, y luego `loadHtmlString(codigo)` le da al WebView el texto, como `srcdoc`.

### El permiso de Internet

La versión de prueba tiene acceso a Internet sin pedirlo. La APK final, no: hay que pedirlo en `android/app/src/main/AndroidManifest.xml`. Sin él, la app no descarga nada y la pantalla queda vacía.

En `descarga`, `evalua` e `interpreta`, añadir esta línea justo debajo de la primera, `<manifest …>`:

```xml
    <uses-permission android:name="android.permission.INTERNET"/>
```

### Crear las APK

En la terminal, en las carpetas `misterio`, `descarga` y `evalua`:

```
flutter build apk --split-per-abi
```

En la carpeta `interpreta`:

```
flutter build apk --split-per-abi --no-tree-shake-icons
```

Cada proyecto tarda unos minutos y deja en `build/app/outputs/flutter-apk/` tres APK, una por tipo de procesador:

| APK | Procesador | Dónde se usa |
|---|---|---|
| `app-arm64-v8a-release.apk` | ARM de 64 bits | Casi todos los móviles actuales |
| `app-armeabi-v7a-release.apk` | ARM de 32 bits | Móviles antiguos |
| `app-x86_64-release.apk` | Intel o AMD | El emulador |

Para el móvil, la de **`arm64-v8a`**.

| Parte | Qué hace |
|---|---|
| `build apk` | Crea la APK final |
| `--split-per-abi` | Crea una APK por tipo de procesador. Sin esta opción, crea una sola APK con los tres dentro, y ocupa el triple: el móvil solo usa uno |
| `--no-tree-shake-icons` | Conserva todos los iconos de Flutter. Sin esta opción, Flutter quita los que el código no usa y da el error `Avoid non-constant invocations of IconData`: no puede saber qué iconos pedirá el texto que descarga `interpreta` |

### Instalarlas en el móvil

Hay dos formas.

**Con cable**

1. En el móvil, en **Ajustes → Información del teléfono**, pulsar 7 veces **Número de compilación**. Aparece **Opciones de desarrollador**.
2. En **Opciones de desarrollador**, activar **Depuración USB**.
3. Conectar el móvil al equipo con el cable y aceptar en el móvil el aviso de depuración.
4. En la terminal, en la carpeta de cada proyecto:

```
flutter install --use-application-binary=build/app/outputs/flutter-apk/app-arm64-v8a-release.apk
```

**Sin cable**

1. Pasar la `app-arm64-v8a-release.apk` de cada proyecto al móvil: por correo, en una nube o copiándola con el cable. Las cuatro se llaman igual: antes, renombrarlas a `misterio.apk`, `descarga.apk`, `evalua.apk` e `interpreta.apk`.
2. Abrirla en el móvil. Android pide permiso para instalar apps de ese origen, la aplicación desde la que se abre: permitirlo.
3. Pulsar **Instalar**. Si sale un aviso de Play Protect por ser una app desconocida, elegir instalar de todos modos.

En el móvil aparecen **misterio**, **descarga**, **evalua** e **interpreta**. Las cuatro muestran el juego de parejas.

## Quién usa Flutter

La web de Flutter enseña [apps de empresas reales](https://flutter.dev/showcase): Toyota, BMW, Google Pay o talabat, de pedidos a domicilio.
