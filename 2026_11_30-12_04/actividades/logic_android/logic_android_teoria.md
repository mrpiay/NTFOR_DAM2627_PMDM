# PMDM · Repaso · Puertas lógicas · teoría de Android

Este documento explica lo que aparece en la [práctica](logic_android_practica.md).

**Se lee en orden, de arriba abajo.** Cada apartado solo usa lo que se ha explicado antes:

1. primero, las herramientas;
2. después, Kotlin, desde lo más básico de su sintaxis;
3. con eso, Jetpack Compose, que dibuja la pantalla;
4. luego, el estado: cómo cambia lo que se ve;
5. Android, que pone la pantalla en marcha;
6. y al final, cómo se organiza todo.

También se puede consultar suelto: la práctica enlaza aquí cada palabra la primera vez que la usa.

**Índice**

1. [Las herramientas](#1-las-herramientas)
2. [Kotlin](#2-kotlin)
3. [Jetpack Compose](#3-jetpack-compose)
4. [El estado](#4-el-estado)
5. [Android](#5-android)
6. [La arquitectura](#6-la-arquitectura)

---

## 1. Las herramientas

### Android Studio

El entorno de desarrollo oficial de Android: un editor de código con todo lo necesario para crear, compilar y ejecutar apps.

- **Project**, a la izquierda: los archivos del proyecto. Con la vista **Android**, arriba del panel, se ven agrupados por tipo.
- **El editor**, en el centro. Arriba a la derecha tiene tres modos:
  - **Code**: solo el código;
  - **Split**: el código y, al lado, la vista previa de la pantalla;
  - **Design**: solo la vista previa.
- **Run**, el triángulo verde de arriba: compila la app, la instala en el emulador y la abre.
- **La ventana *Build***, abajo: el progreso de la compilación y sus errores.

Si una palabra sale en **rojo** en el editor, el código tiene un error ahí. Al poner el ratón encima, se ve cuál. *Build > Make Project* compila el proyecto sin ejecutarlo: sirve para ver si hay errores.

### El proyecto y sus carpetas

Un proyecto nuevo se crea con *File > New > New Project* a partir de una **plantilla**. **Empty Activity** crea la app más sencilla con Kotlin y Jetpack Compose: una pantalla que dice «Hello Android!».

Al crear el proyecto se eligen:

- **El nombre** (*Name*).
- **El paquete** (*Package name*), que identifica la app en el móvil y es también el paquete del código: `com.example.puertaslogicas`.
- **El SDK mínimo** (*Minimum SDK*): la versión de Android más antigua en la que funciona la app. Cada versión de Android tiene un número de **API**; con API 24, la app funciona en Android 7.0 y posteriores.

Con la vista *Android* del panel *Project*:

| Carpeta | Qué hay |
|---|---|
| `app/manifests` | `AndroidManifest.xml`: describe la app ante Android, su nombre, su icono y qué ventana se abre al pulsarlo |
| `app/kotlin+java` | El código, dentro de su paquete. En el disco está en `app/src/main/java/com/example/puertaslogicas/` |
| `app/res` | Los recursos: el icono, el nombre de la app… |
| `Gradle Scripts` | Los archivos de [Gradle](#gradle) |

La plantilla crea además, dentro del paquete, la carpeta `ui/theme`, con los colores y las letras de un tema propio, y una `MainActivity.kt` que lo usa. Si la app usa sus propios colores, esa carpeta sobra y se puede borrar: clic derecho > *Delete*.

Un archivo de código nuevo se crea con clic derecho en el paquete y *New > Kotlin Class/File*. Se escribe el nombre y se elige qué es: **Class**, **Data class**, **Enum class** o **File**, un archivo sin nada. Solo cambia lo que Android Studio escribe al principio: después se puede sustituir por cualquier código.

### Las extensiones de archivo

| Extensión | Qué es |
|---|---|
| `.kt` | Un archivo de código en [Kotlin](#2-kotlin) |
| `.kts` | Un *script* de Gradle escrito en Kotlin: `build.gradle.kts` y `settings.gradle.kts` |
| `.toml` | Un archivo de configuración con secciones entre corchetes, como `[versions]`, y líneas `nombre = valor`. Es el formato del catálogo `libs.versions.toml` |
| `.xml` | Un archivo de etiquetas entre `< >`, como `AndroidManifest.xml` |
| `.apk` | El instalable de una app: el [APK](#el-apk) |
| `.zip` | Un archivo comprimido con una carpeta dentro. Para abrir un proyecto comprimido, se descomprime y, en Android Studio, se elige *File > Open* y su carpeta |

### Gradle

La herramienta que **compila** el proyecto y **descarga las librerías** que necesita. Se configura con archivos que están en *Gradle Scripts*:

| Archivo | Qué contiene |
|---|---|
| `libs.versions.toml` | El **catálogo**: el nombre y la versión de cada librería, apuntados una sola vez |
| `build.gradle.kts (Project: …)` | La configuración común a todo el proyecto |
| `build.gradle.kts (Module :app)` | Los datos de la app (paquete, SDK mínimo…) y sus dependencias |

### Librerías y dependencias

Una **librería** es código hecho por otros que se añade al proyecto para no programarlo desde cero. La plantilla *Empty Activity* ya trae Kotlin, Compose y Material 3.

**Lo que no trae no se escribe a mano.** Cuando se usa algo de una librería que falta, sale en rojo, y **Alt + Intro** propone *Add dependency on…*. Android Studio escribe entonces dos líneas, que se explican abajo para entenderlas, no para memorizarlas. Nadie se las sabe: se las deja escribir al editor o se copian de la documentación de la librería.

Las dos líneas van en dos sitios.

**1 · En el catálogo**, `libs.versions.toml`, que tiene dos secciones que importan aquí:

```toml
[versions]
lifecycleRuntimeKtx = "2.11.0"

[libraries]
androidx-lifecycle-viewmodel-compose = { group = "androidx.lifecycle", name = "lifecycle-viewmodel-compose", version.ref = "lifecycleRuntimeKtx" }
```

- **`[versions]`** da nombre a cada versión.
- **`[libraries]`** da un alias a cada librería. `group` y `name` la identifican, y `version.ref` dice qué versión de `[versions]` usa. Varias librerías de la misma familia pueden compartir una versión.

**2 · Como dependencia**, en `build.gradle.kts (Module :app)`, dentro de `dependencies { … }`:

```kotlin
implementation(libs.androidx.lifecycle.viewmodel.compose)
```

Una **dependencia** es una librería que usa la app. `implementation` la incluye en la app, y `libs.…` es su alias del catálogo, con los guiones cambiados por puntos.

**Sync Now.** Al cambiar un archivo de Gradle, arriba sale una barra con **Sync Now**. Al pulsarla, Gradle lee la configuración nueva y descarga lo que falte. Hasta entonces, el editor no reconoce las clases de la librería nueva y las marca con `Unresolved reference`.

### El emulador

Un **AVD** (*Android Virtual Device*) es un móvil simulado en el ordenador. Se crea en *View > Tool Windows > Device Manager* y, al ejecutar la app, se ve en la ventana *Running Devices*.

El emulador se maneja como un móvil, con el ratón:

- **Pulsar** es hacer clic.
- **Deslizar** es arrastrar con el botón pulsado.
- **Para girarlo**, se usan los botones de girar de su barra.
- **Para desinstalar una app**, se mantiene pulsado su icono y se elige *App info* y luego **Uninstall**.

### El APK

El **APK** (*Android Package*) es el archivo que instala una app en cualquier móvil, sin Android Studio. Se genera con *Build > Generate App Bundles or APKs > Generate APKs*, y queda en `app\build\outputs\apk\debug\app-debug.apk`. Al terminar, abajo a la derecha sale un aviso cuyo enlace **locate** abre esa carpeta.

Se instala de dos formas:

- **En el emulador**, arrastrando el archivo a su ventana.
- **En un móvil**, copiándolo y abriéndolo con la app de archivos.

El APK *debug* sirve para probar. Para publicar una app en una tienda se genera una versión firmada, *release*.

---

## 2. Kotlin

El lenguaje en el que se escriben las apps Android. El código se guarda en archivos `.kt`. Este apartado va de lo más sencillo a lo más elaborado: cada punto usa solo lo de los anteriores.

### Paquetes e imports

La primera línea de cada archivo es su **paquete**:

```kotlin
package com.example.puertaslogicas
```

Los archivos del mismo paquete se usan entre sí sin más. Para usar algo de otro paquete, se **importa**, debajo del `package`:

```kotlin
import androidx.compose.material3.Text
```

**No hace falta saberse los `import`: los escribe Android Studio.** Si una palabra sale en rojo porque falta el suyo, se pulsa **Alt + Intro** › **Import** con el cursor encima. Si propone varias con el mismo nombre, la buena es la que empieza por `androidx`. Los que sobran salen en gris y **Ctrl + Alt + O** los quita. Por eso el código de la práctica no los muestra.

El principio del paquete dice de dónde viene cada cosa:

| Paquete | De dónde viene |
|---|---|
| `android.…` | Android; por ejemplo, `os`, lo básico del sistema, como `Bundle` |
| `androidx.activity…` | La ventana de la app preparada para Compose |
| `androidx.compose.foundation…` | Lo básico de Compose para dibujar y colocar: `layout` (colocar), `pager` (el carrusel) y `shape` (las formas) |
| `androidx.compose.material3…` | Los componentes de Material 3, como el texto |
| `androidx.compose.runtime…` | El estado y lo que hace funcionar Compose |
| `androidx.compose.ui…` | Lo común de la pantalla: `graphics` (los colores), `text.font` (la letra), `unit` (las medidas) y `tooling.preview` (la vista previa) |
| `androidx.lifecycle…` | El ViewModel |
| `kotlinx.coroutines.flow…` | `StateFlow` |

Cada una de estas piezas se explica más abajo, en su apartado.

### Comentarios

Lo que va detrás de **`//`**, hasta el final de la línea, es un **comentario**: una nota para quien lee el código, que no se ejecuta.

```kotlin
// La salida no se guarda: se calcula cada vez
```

### val y var

`val` declara un valor que **no cambia** una vez asignado, y `var`, una variable que **sí** puede cambiar:

```kotlin
val titulo = "Puertas lógicas"   // no cambia
var a = false                    // puede cambiar
a = true                         // ahora vale true
```

- Si se intenta asignar otra vez un `val`, el proyecto no compila: `Val cannot be reassigned`.
- Se prefiere `val` siempre que se puede: el código es más fácil de seguir si los valores no cambian por sorpresa.
- Kotlin deduce el tipo de lo que se asigna. También se puede escribir detrás de `:`: `val a: Boolean = false`.
- Un `val` escrito fuera de todo, al nivel del archivo, es una **constante**: se puede usar desde cualquier archivo del paquete. Su nombre suele ir en mayúsculas, como `ENCENDIDO`.

### Tipos básicos

| Tipo | Qué guarda | Ejemplo |
|---|---|---|
| `Boolean` | `true` o `false`. En la app, 1 es `true` y 0 es `false` | `val a: Boolean = false` |
| `String` | Un texto, entre comillas | `"Puertas lógicas"` |
| `Int` | Un número entero | `3` |
| `Float` | Un número con decimales; se escribe con `f` | `0.3f`, `2f` |

Un número que empieza por **`0x`** está en **hexadecimal**, con cifras del 0 al 9 y letras de la A a la F: `0xFF` es 255.

### Operadores lógicos

Trabajan con `Boolean`:

| Operador | Se lee | Da `true` si… | Puerta |
|---|---|---|---|
| `a && b` | «a y b» | las dos son `true` | AND |
| `a \|\| b` | «a o b» | alguna es `true` | OR |
| `!a` | «no a» | `a` es `false` | NOT |
| `a != b` | «a distinto de b» | son distintas | XOR |
| `a == b` | «a igual a b» | son iguales | |

Una **puerta lógica** hace lo mismo con 0 y 1: recibe una o dos entradas y da una salida. Si 1 es `true` y 0 es `false`, cada puerta es un operador.

### if y when como expresiones

En Kotlin, `if` y `when` no solo ejecutan una cosa u otra: **dan un valor**, que se puede guardar o devolver.

```kotlin
val bit = if (a) "1" else "0"     // "1" si a es true; "0" si no
```

`when` elige entre varios casos. Cada línea es `caso -> valor`, y se usa la del primer caso que corresponde:

```kotlin
val nombre = when (numero) {
    0 -> "cero"
    1 -> "uno"
    else -> "otro"
}
```

`else` recoge todo lo demás. Cuando `when` mira algo que tiene una lista cerrada de valores, no hace falta `else` si se ponen todos: se ve más abajo, en [`enum class`](#enum-class).

### Funciones

Una función se declara con **`fun`**, sus parámetros con su tipo entre paréntesis y, detrás de `:`, el tipo de lo que devuelve:

```kotlin
fun negar(valor: Boolean): Boolean {
    return !valor
}
```

- Si la función es **una sola expresión**, se escribe con `=`, sin llaves ni `return`: `fun negar(valor: Boolean): Boolean = !valor`.
- Se llama con su nombre y los argumentos: `negar(true)` da `false`.
- Una función que **no devuelve nada** no pone tipo, o pone **`Unit`**, que significa «nada»: `fun cambiarA() { … }`.

### Tipos que admiten null

**`null`** significa «ningún valor». En Kotlin, un tipo **no admite `null`** salvo que lleve interrogación: `String` siempre tiene un texto, y `String?` puede ser `null`.

```kotlin
val detalle: String? = null
```

El compilador no deja usar un valor que puede ser `null` sin tenerlo en cuenta:

| Escritura | Qué hace |
|---|---|
| `detalle != null` | `true` si tiene valor |
| `detalle?.length` | Usa el valor **solo si no es `null`**; si lo es, no hace nada y da `null` |

### Lambdas y tipos función

Una **lambda** es una función sin nombre, escrita entre llaves, que se guarda o se pasa como un dato más:

```kotlin
val negar: (Boolean) -> Boolean = { valor -> !valor }
negar(true)    // false
```

- **El tipo de una función** se escribe con flecha: los tipos de los parámetros entre paréntesis y, detrás, el de lo que devuelve.
  - `(Boolean) -> Boolean` recibe un `Boolean` y devuelve otro.
  - `() -> Unit` no recibe nada ni devuelve nada: es «algo que hacer», como lo que pasa al pulsar.
- **`it`** es el parámetro de una lambda que tiene **uno solo**, sin necesidad de nombrarlo: `{ !it }` es lo mismo que `{ valor -> !valor }`.
- **Si el último parámetro de una función es otra función**, la lambda se puede escribir **fuera de los paréntesis**. Si es el único, los paréntesis se quitan: `repetir(3) { … }`, `remember { … }`.
- **Una lambda que puede ser `null`** lleva su tipo entre paréntesis y la interrogación detrás: `(() -> Unit)?`. Se ejecuta con **`invoke()`**, y con `?.` solo si no es `null`: `onClick?.invoke()`.

### Clases y constructores

Una **clase** es el molde de unos objetos: dice qué datos tienen, sus **propiedades**, y qué saben hacer, sus **funciones**. Un **objeto** es cada cosa hecha con ese molde.

El **constructor** es lo que se escribe entre paréntesis después del nombre de la clase: los datos que hay que dar para crear un objeto.

```kotlin
class Entradas(val a: Boolean, val b: Boolean)

val entradas = Entradas(true, false)   // un objeto
entradas.a                             // true
```

- Con `val` delante, cada parámetro del constructor es además una **propiedad**.
- Un objeto se crea llamando a la clase como si fuera una función. En Kotlin no se escribe `new`.
- Las propiedades y las funciones se usan con punto: `entradas.a`.
- Dentro de las funciones de una clase, **`this`** es el objeto con el que se ha llamado.

### Parámetros con valor por defecto y con nombre

Un parámetro, de una función o de un constructor, puede tener un **valor por defecto**, con `=`. Si al llamar no se da, se usa ese:

```kotlin
class Entradas(val a: Boolean = false, val b: Boolean = false)

Entradas()             // a = false, b = false
```

Al llamar, un argumento se puede dar **con su nombre**: `Entradas(b = true)` da solo B, y A toma su valor por defecto. Con nombre, además, se entiende qué es cada valor: `Entradas(a = true, b = false)` se lee mejor que `Entradas(true, false)`.

### Propiedades calculadas

Una propiedad con **`get()`** no guarda nada: calcula su valor cada vez que se lee.

```kotlin
class Entradas(val a: Boolean = false, val b: Boolean = false) {
    val iguales: Boolean
        get() = a == b
}
```

Lo que va entre las llaves de la clase es su **cuerpo**: sus propiedades y funciones. `iguales` siempre corresponde a A y B, y no puede quedarse desfasada.

### data class y copy

Una **`data class`** es una clase pensada para guardar datos. Kotlin le añade solo:

| Lo que añade | Qué hace | Ejemplo |
|---|---|---|
| `copy` | Crea **otro** objeto igual, salvo lo que se indique con nombre | `entradas.copy(a = true)` |
| `equals` (`==`) | Compara dos objetos **por su contenido**: son iguales si todas sus propiedades lo son | `Entradas() == Entradas()` es `true` |
| `toString` | El texto con que se escribe | `Entradas(a=true, b=false)` |

Si las propiedades son `val`, un objeto no se puede cambiar. Para «cambiarlo», se hace una copia, y el original queda como estaba:

```kotlin
data class Entradas(val a: Boolean = false, val b: Boolean = false)

val antes = Entradas()                  // a = false
val despues = antes.copy(a = !antes.a)  // a = true; antes sigue con a = false
```

### enum class

Una **`enum class`** es una lista cerrada de valores. Cada valor es un objeto que ya existe y se usa con su nombre: `Puerta.AND`.

```kotlin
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

- **Puede tener un constructor**, y cada valor se crea con sus datos. `AND` no da nada y usa el valor por defecto; `NOT(usaB = false)` da el suyo.
- **El `;`** separa la lista de valores de lo que viene después, las funciones.
- **Puede tener funciones.** Dentro, `this` es el valor con el que se llama: en `Puerta.NOT.calcular(true, false)`, `this` es `NOT`, y da `false`.
- **`when (this)`** no necesita `else` si tiene todos los valores. Si falta uno, el proyecto no compila: `'when' expression must be exhaustive`. Así no se puede olvidar ninguno.

Lo que traen todas las enum:

| Escritura | Qué da | Ejemplo |
|---|---|---|
| `Puerta.entries` | La lista de todos los valores, en el orden en que se escribieron | `[AND, OR, NOT, XOR]` |
| `lista[i]` | El elemento de la posición `i` de una lista, empezando en 0 | `Puerta.entries[3]` es `XOR` |
| `lista.size` | Cuántos elementos tiene la lista | `Puerta.entries.size` es 4 |
| `puerta.ordinal` | La posición del valor en esa lista | `Puerta.NOT.ordinal` es 2 |
| `puerta.name` | Su nombre, como texto | `Puerta.XOR.name` es `"XOR"` |

### Funciones de extensión

Una **función de extensión** añade una función a un tipo que ya existe, sin tocarlo. Se escribe con el tipo y un punto delante del nombre:

```kotlin
fun Boolean.comoBit(): String = if (this) "1" else "0"
```

Después se usa como si fuera del tipo: `true.comoBit()` da `"1"`. Dentro, **`this`** es el valor con el que se llama.

### Herencia

Una clase puede **heredar** de otra: tiene todo lo de la clase madre y añade lo suyo. Se escribe con `:` y la clase madre con paréntesis, porque se llama a su constructor:

```kotlin
class CircuitoViewModel : ViewModel() { … }
```

- **`override`** marca una función que ya tiene la clase madre y que la hija sustituye por la suya.
- **`super`** es la clase madre: `super.onCreate(…)` ejecuta la versión de la madre.

### private

**`private`** hace que algo solo se pueda usar dentro de su clase o su archivo. Sirve para que nadie de fuera lo cambie. Lo que no lleva `private` es **público**: se puede usar desde cualquier sitio.

Es costumbre que una propiedad `private` que se puede cambiar empiece por **`_`**, y que la versión pública, que solo se puede leer, tenga el mismo nombre sin `_`: `_circuito` y `circuito`. El `_` no hace nada especial: solo ayuda a leer.

### Referencias a funciones

Una **referencia a una función** se escribe con `::` y es la función **sin ejecutarla**, para pasarla a quien la llamará después:

```kotlin
onClick = viewModel::cambiarA         // lo mismo que { viewModel.cambiarA() }
onPuerta = viewModel::elegirPuerta    // lo mismo que { viewModel.elegirPuerta(it) }
```

### Anotaciones

Una **anotación** empieza por `@` y da información sobre lo que va debajo, como `@Composable`. Las leen el compilador o Android Studio, que actúan según ellas.

### Palabras y símbolos de Kotlin

Resumen de todo lo que aparece en el código de la práctica:

| Palabra o símbolo | Qué hace | Ejemplo |
|---|---|---|
| `package` e `import` | El [paquete](#paquetes-e-imports) del archivo, y lo que se trae de otros | `import androidx.lifecycle.ViewModel` |
| `//` | Un [comentario](#comentarios) | |
| `val` y `var` | Un valor fijo o una variable ([`val` y `var`](#val-y-var)) | `val circuito = …` |
| `true` y `false` | Los dos valores de un `Boolean` | |
| `&&`, `\|\|`, `!`, `==`, `!=` | Los [operadores lógicos](#operadores-lógicos) | `a != b` |
| `if` y `else` | Una cosa u otra según una condición; dan un valor ([`if` y `when`](#if-y-when-como-expresiones)) | `if (valor) ENCENDIDO else APAGADO` |
| `when` y `->` | Elige entre varios casos | `AND -> a && b` |
| `fun` | Declara una [función](#funciones) | `fun cambiarA() { … }` |
| `:` | Detrás de una variable, un parámetro o una función, su tipo; detrás de una clase, de quién [hereda](#herencia) | `val a: Boolean`, `: ViewModel()` |
| `=` | Asigna un valor, o da el resultado de una función de una sola expresión | `fun … = if (…) …` |
| `null`, `?`, `?.` | Ningún valor, tipo que [admite `null`](#tipos-que-admiten-null) y uso solo si no es `null` | `onClick?.invoke()` |
| `{ … }`, `->` e `it` | Una [lambda](#lambdas-y-tipos-función), su flecha y su parámetro cuando es uno solo | `{ it.copy(a = !it.a) }` |
| `class` | Declara una [clase](#clases-y-constructores) | `class CircuitoViewModel` |
| `this` | El objeto o el valor con el que se llama | `when (this)` |
| `get()` | El cálculo de una [propiedad calculada](#propiedades-calculadas) | `get() = puerta.calcular(a, b)` |
| `data class` | Una [clase de datos](#data-class-y-copy) | `data class Circuito(…)` |
| `enum class` y `;` | Una [lista cerrada de valores](#enum-class), y el fin de la lista | `XOR;` |
| `override` y `super` | Sustituyen una función de la clase madre y usan la de la madre ([herencia](#herencia)) | `override fun onCreate(…)` |
| `private` y `_` | Solo se puede usar dentro ([`private`](#private)) | `private val _circuito` |
| `::` | Una [referencia a una función](#referencias-a-funciones) | `viewModel::cambiarA` |
| `@…` | Una [anotación](#anotaciones) | `@Composable` |
| `by` | Delega la lectura y la escritura en otro objeto; se explica con el estado ([`by`](#by-getvalue-y-setvalue)) | `val circuito by …` |
| `0xFF00FF00` | Un número en [hexadecimal](#tipos-básicos) | `Color(0xFF00FF00)` |
| `2f`, `0.3f` | Números `Float` | `weight(2f)` |

---

## 3. Jetpack Compose

La forma de hacer pantallas en Android escribiendo funciones de Kotlin, sin archivos de diseño aparte.

### Funciones composables

Una función marcada con la anotación **`@Composable`** dibuja un trozo de pantalla. La pantalla se construye metiendo unas dentro de otras.

```kotlin
@Composable
fun Titulo() {
    Text("Puertas lógicas")
}
```

- Sus nombres empiezan con mayúscula: `Titulo`, `Text`.
- No devuelven nada: describen lo que se ve.
- Lo que va **dentro de las llaves** es su contenido.
- Reciben por parámetros todo lo que necesitan: qué mostrar y qué hacer cuando pasa algo. Así, la misma composable sirve en varios sitios.

### Tamaños: dp y sp

- **`dp`** (píxeles independientes de la densidad) es la unidad de los tamaños y los márgenes. Algo de `16.dp` mide lo mismo a la vista en cualquier pantalla, aunque tenga más o menos píxeles.
- **`sp`** es la unidad de los textos. Es como `dp`, pero además crece si en los ajustes del móvil se elige una letra más grande.

### Los colores

**`Color(0xFF00FF00)`** es un color escrito en hexadecimal. Detrás de `0x` van cuatro parejas de cifras, de `00` (nada) a `FF` (el máximo):

- la opacidad: `FF` es opaco;
- y luego el rojo, el verde y el azul: `00`, `FF` y `00` dan un verde puro, el más intenso.

Con poca luz de cada uno sale un color oscuro: `Color(0xFF1B3A1F)` es un verde casi negro.

**`Color.White`**, **`Color.Black`**, **`Color.Gray`** y los demás colores con nombre ya vienen hechos.

### Text

**`Text(texto)`** escribe un texto. Además del texto, puede recibir:

- `color`, como `Color.White`;
- `fontSize`, el tamaño de la letra, en `sp`;
- `fontWeight`, el grosor: `FontWeight.Bold` es negrita.

```kotlin
Text("Puertas lógicas", fontSize = 28.sp, fontWeight = FontWeight.Bold)
```

### Column, Row y Box

Los tres colocan lo que tienen dentro, entre sus llaves:

| Composable | Coloca su contenido… | Para ajustar |
|---|---|---|
| **`Column`** | uno debajo de otro | `verticalArrangement`, el espacio entre ellos |
| **`Row`** | uno al lado de otro | `horizontalArrangement`, el espacio entre ellos |
| **`Box`** | uno encima de otro | `contentAlignment`, dónde va el contenido |

```kotlin
Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
    Text("Arriba")
    Text("Abajo")
}
```

- **`Arrangement.spacedBy(16.dp)`** deja 16 dp entre un elemento y el siguiente.
- **`Alignment.Center`** pone el contenido en el centro de la `Box`.

### Modifier

**`Modifier`** ajusta el tamaño, el aspecto y el comportamiento de un elemento. Casi todas las composables lo reciben en su parámetro `modifier`. Los modificadores se encadenan con punto y **se aplican en orden**, de izquierda a derecha:

```kotlin
Box(
    modifier = Modifier
        .fillMaxSize()                                      // ocupa todo el sitio
        .background(Color.White, RoundedCornerShape(16.dp)) // pinta el fondo
        .padding(16.dp)                                     // deja 16 dp por dentro
)
```

| Modificador | Qué hace |
|---|---|
| `fillMaxSize()` | Ocupa todo el ancho y todo el alto disponibles |
| `fillMaxWidth()` | Ocupa todo el ancho |
| `fillMaxHeight()` | Ocupa todo el alto |
| `fillMaxWidth(0.5f)` | Ocupa una parte del ancho: `0.5f` es la mitad, `0.3f` el 30 % |
| `padding(16.dp)` | Deja un margen por dentro, por los cuatro lados |
| `background(color, forma)` | Pinta el fondo con ese color y esa forma ([color y formas](#color-y-formas)) |
| `border(6.dp, color, forma)` | Dibuja un borde de ese grosor, color y forma ([color y formas](#color-y-formas)) |
| `clickable { … }` | Hace que se pueda pulsar; se explica [más abajo](#clickable) |
| `weight(2f)` | Ocupa una parte del sitio, en proporción a los demás; se explica [más abajo](#weight) |

**`Modifier`** solo, sin nada detrás, es el modificador vacío: no cambia nada.

Por costumbre, una composable propia recibe **`modifier: Modifier = Modifier`** como primer parámetro con valor por defecto, y lo aplica a su elemento de fuera. Así, quien la usa decide su tamaño.

### Color y formas

Cómo se da color a un elemento:

- el color de un texto, con el parámetro `color` de [`Text`](#text);
- el fondo de cualquier elemento, con `Modifier.background(color, forma)`;
- un borde, con `Modifier.border(grosor, color, forma)`: solo la línea de alrededor, sin fondo.

El color se escribe en [hexadecimal](#los-colores) o con su nombre.

La **forma** del fondo o del borde se da con **`RoundedCornerShape(16.dp)`**: un rectángulo con las esquinas redondeadas, de 16 dp de radio. Sin forma, es un rectángulo con las esquinas en ángulo recto.

```kotlin
Box(Modifier.border(6.dp, Color.Black, RoundedCornerShape(16.dp)))   // un marco negro
```

**Lo claro que es un color.** `color.luminance()` da un número de 0 (negro) a 1 (blanco). Sirve para elegir el color de un texto que se lea sobre ese fondo:

```kotlin
color = if (fondo.luminance() > 0.5f) Color.Black else Color.White
```

### clickable

**`Modifier.clickable { … }`** hace que un elemento se pueda pulsar: al pulsarlo, se ejecuta la lambda.

```kotlin
.clickable(enabled = onClick != null) { onClick?.invoke() }
```

Con **`enabled = false`** no responde al toque. Así, una misma composable sirve para algo que se pulsa y para algo que no: si su lambda `onClick` es `null`, no se puede pulsar.

### weight

Dentro de una `Column` o una `Row`, **`Modifier.weight(…)`** reparte el sitio **en proporción**. Cada elemento recibe su peso dividido entre la suma de todos:

```kotlin
Column(Modifier.fillMaxSize()) {
    Box(Modifier.weight(1f)) { … }   // 1/3 del alto
    Box(Modifier.weight(2f)) { … }   // 2/3 del alto
}
```

- En una `Column` reparte el **alto**; en una `Row`, el **ancho**. Dos elementos con `weight(1f)` en una `Row` ocupan la mitad cada uno.
- Es la forma de dar tamaños en **porcentaje**: el reparto es el mismo en cualquier pantalla, también al girarla.
- Solo se puede usar en algo que está directamente dentro de una `Column` o una `Row`.

### Spacer

**`Spacer`** es un hueco: no dibuja nada, solo ocupa sitio. Con `weight` ocupa la misma parte que ocuparía otro elemento:

```kotlin
Row {
    Box(Modifier.weight(1f)) { … }   // la mitad del ancho
    Spacer(Modifier.weight(1f))      // la otra mitad, vacía
}
```

Sin el `Spacer`, el `Box` sería el único con peso y ocuparía todo el ancho.

### BoxWithConstraints

Una `Box` que dice **cuánto sitio tiene**. Dentro, `maxWidth` y `maxHeight` son el ancho y el alto disponibles, en `dp`. Sirve cuando un tamaño depende del sitio que hay:

```kotlin
BoxWithConstraints(modifier) {
    val margen = maxWidth * 0.3f   // el 30 % del ancho
}
```

Como en una `Box`, lo de dentro va uno encima de otro: lo que se escribe después queda encima.

### Material 3 y el tema

**Material 3** es el sistema de diseño de Google: los componentes, como `Text`, y su aspecto. **`MaterialTheme { … }`** da a todo lo que contiene los colores y los tipos de letra del tema; por ejemplo, el color del texto que no indica el suyo.

### La vista previa

Una composable marcada además con **`@Preview`** se dibuja en el editor, en los modos **Split** o **Design**, sin ejecutar la app en el emulador. Sirve para ver cómo queda una parte de la pantalla mientras se escribe.

```kotlin
@Preview(widthDp = 160, heightDp = 120)
@Composable
fun TituloPreview() {
    Titulo()
}
```

- La función **no tiene parámetros**: dentro se llama a lo que se quiere ver, con datos de ejemplo.
- `widthDp` y `heightDp` dicen el tamaño de la vista previa, en `dp`.
- `showSystemUi = true`, en lugar del tamaño, dibuja la pantalla entera dentro de un móvil.
- La vista previa es una imagen. Con **Start Interactive Mode**, el botón encima de ella, funciona como la app: se pulsa y se desliza con el ratón. Lo que no puede es girar el móvil: eso se prueba en el emulador.
- Si no se actualiza, se pulsa **Build & Refresh**, encima de la vista previa. Solo se dibuja si el proyecto compila.

### La pantalla en piezas, de arriba abajo

Una pantalla se escribe **como se describe**: primero sus partes grandes, con nombre, y después cada parte por dentro. Es el diseño **descendente**, o de arriba abajo.

```kotlin
@Composable
fun PantallaPuertas() {
    Column {
        Titulo()
        Entradas()
        Resultado()
    }
}
```

Leída así, la función dice **qué hay** en la pantalla, no cómo se dibuja cada cosa. Cada pieza es otra composable, que a su vez se divide en otras más pequeñas hasta llegar a lo que ya existe, como `Text` o `Box`.

**Se construye por niveles:**

1. **El esqueleto.** La función de arriba, con todas sus piezas. Cada pieza ya tiene su **firma** completa, lo que recibe y a quién avisa, pero por dentro es **provisional**: un rectángulo con su nombre. Ya se puede ver en la [vista previa](#la-vista-previa) cómo se reparte la pantalla.
2. **Las piezas.** Se cambia lo de dentro de cada una, de una en una. La función de arriba no se toca, porque las firmas no cambian.
3. **Los detalles.** Lo más complicado va en su propia pieza, también dividida en otras más pequeñas.

**Una función, un nivel.** Cada composable se queda en su nivel: la pantalla coloca las piezas, una pieza coloca sus paneles, y el panel se dibuja. Si una función mezcla niveles, por ejemplo la pantalla con el detalle de cada panel, se saca una pieza con nombre.

**El tamaño lo decide quien usa la pieza.** La pieza recibe `modifier` y lo completa por dentro:

```kotlin
// En la pantalla: cuánto alto ocupa
Resultado(circuito, Modifier.weight(2f))

// En la pieza: además, todo el ancho
@Composable
fun Resultado(circuito: Circuito, modifier: Modifier = Modifier) {
    Panel(circuito.salida.comoBit(), colorDe(circuito.salida), modifier.fillMaxWidth())
}
```

`weight` solo lo puede poner la pantalla, que es la que tiene la `Column`. La pieza no sabe dónde está: solo usa el sitio que le dan.

---

## 4. El estado

### El estado y la recomposición

El **estado** son los datos que necesita una pantalla para dibujarse en un momento dado. En la práctica, el circuito: A, B y la puerta.

La pantalla **no se cambia a mano**: dibuja el estado. Cuando el estado cambia, Compose vuelve a ejecutar las composables que lo usan, y la pantalla se redibuja sola con los valores nuevos. Eso es la **recomposición**. Compose solo redibuja lo que ha cambiado.

Para que Compose sepa que algo ha cambiado, ese algo tiene que ser un estado que Compose **vigila**. Una variable normal puede cambiar sin que la pantalla se entere.

### remember y mutableStateOf

```kotlin
var a by remember { mutableStateOf(false) }
```

- **`mutableStateOf(valor)`** crea un estado que Compose vigila: cuando se le asigna otro valor, la composable que lo lee se recompone.
- **`remember { … }`** guarda lo que crea su lambda **entre una recomposición y la siguiente**. Sin `remember`, cada recomposición volvería a crear el estado con su valor inicial, y cada cambio se perdería.
- El `by` de esta línea se explica en el apartado siguiente.

`remember` guarda las cosas **dentro de la composable**. Cuando la composable desaparece, se pierde lo que guardaba. Pasa, por ejemplo, al girar el móvil, como se ve en [el ciclo de vida](#el-ciclo-de-vida-y-el-giro-de-pantalla).

### by, getValue y setValue

Un estado es un objeto que **guarda** un valor: para leerlo o cambiarlo habría que escribir `.value`. Con **`by`**, la variable se usa directamente como si fuera el valor:

| Sin `by` | Con `by` |
|---|---|
| `val a = remember { mutableStateOf(false) }` | `var a by remember { mutableStateOf(false) }` |
| `a.value` | `a` |
| `a.value = true` | `a = true` |

`by` necesita dos `import`:

- **`getValue`**, para leer;
- **`setValue`**, para asignar, solo si la variable es `var`.

Si falta alguno, la línea del `by` sale en rojo con un error que nombra `getValue` o `setValue`. Con **Alt + Intro** se añade.

### Elevar el estado

Una composable puede guardar su estado ella misma o recibirlo de fuera. **Elevar el estado** es sacarlo a quien la usa:

- la composable **recibe** el valor que muestra, por parámetro;
- y **avisa** con una lambda cuando algo debería cambiar, sin cambiarlo ella.

```kotlin
@Composable
fun SelectorPuerta(puerta: Puerta, onPuerta: (Puerta) -> Unit, modifier: Modifier = Modifier)
```

`SelectorPuerta` no decide qué puerta hay: recibe `puerta` y avisa con `onPuerta`. Así:

- el estado está **en un solo sitio**, y nadie tiene una copia distinta;
- la composable sirve **en cualquier pantalla**, porque no sabe de dónde viene el valor;
- y se puede ver en una [vista previa](#la-vista-previa) con datos de ejemplo.

Los nombres de las lambdas que avisan suelen empezar por **`on`**: `onClick`, `onPuerta`.

### HorizontalPager

Un **carrusel**: pone las páginas una al lado de otra, y se pasa de una a otra deslizando con el dedo. Tiene **su propio estado**: en qué página está.

```kotlin
val carrusel = rememberPagerState(initialPage = 0) { 4 }

HorizontalPager(
    state = carrusel,
    contentPadding = PaddingValues(horizontal = 100.dp),
    pageSpacing = 12.dp
) { pagina ->
    Text(Puerta.entries[pagina].name)
}
```

- **`rememberPagerState`** crea el estado del carrusel y lo guarda, como `remember`: en qué página empieza (`initialPage`) y, en la lambda, cuántas páginas hay. Recuerda la página en la que está **también al girar el móvil**.
- **La última lambda** dibuja cada página. Recibe su número, empezando en 0.
- **`contentPadding`** deja un margen a los lados: la página del centro es más estrecha y se ven trozos de las vecinas. `PaddingValues(horizontal = …)` es un margen solo a izquierda y derecha.
- **`pageSpacing`** es el espacio entre páginas.
- **`PagerState`** es el tipo del estado del carrusel. Como cualquier objeto, se puede pasar a otra composable por parámetro: `fun CarruselDePuertas(carrusel: PagerState)`. Así, una pieza dibuja el carrusel y otra mira en qué página está, y las dos usan el mismo.

El estado dice en qué página está, de dos formas:

| Propiedad | Qué página es | Cuándo cambia |
|---|---|---|
| `currentPage` | La que está más cerca del centro | Mientras se desliza |
| `settledPage` | En la que se ha detenido | Solo cuando el carrusel se para |

### LaunchedEffect

Una composable se ejecuta muchas veces, una en cada recomposición. Lo que no debe repetirse cada vez, sino solo **cuando cambia un valor**, va en un **efecto**:

```kotlin
LaunchedEffect(carrusel.settledPage) {
    // se ejecuta al aparecer y cada vez que cambia settledPage
}
```

- El bloque se ejecuta **al aparecer** la composable y **cada vez que cambia** el valor entre paréntesis, la **clave**. Si se recompone y la clave es la misma, no se ejecuta.
- Con `settledPage` como clave, se ejecuta una vez por cada parada del carrusel, y no en cada recomposición.
- El bloque se ejecuta en una **corrutina**: un trabajo que va aparte, sin detener la pantalla.

---

## 5. Android

### La Activity

Una **Activity** es una ventana de la app: lo que Android abre al pulsar el icono. En una app con Compose suele haber una sola, `MainActivity`.

```kotlin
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

- **`ComponentActivity`** es la Activity preparada para mostrar pantallas de Compose. `MainActivity` [hereda](#herencia) de ella.
- **`onCreate`** es lo que Android ejecuta al crear la Activity. Lleva `override` porque sustituye la de la clase madre, y empieza llamando a `super.onCreate(…)`, la de la madre, para que se prepare lo suyo.
- **`savedInstanceState: Bundle?`** son datos que Android guarda de la vez anterior que existió la Activity. Es `null` la primera vez. Esta app no lo usa.
- **`enableEdgeToEdge()`** hace que la app ocupe toda la pantalla, también detrás de la barra de estado, arriba, y de la barra de navegación, abajo.
- **`setContent { … }`** dice qué composable se muestra, dentro de [`MaterialTheme`](#material-3-y-el-tema).

### safeDrawingPadding

Con `enableEdgeToEdge()`, la app se dibuja también detrás de las barras del sistema. **`Modifier.safeDrawingPadding()`** deja justo el margen que ocupan esas barras, para que nada quede tapado. Al girar el móvil las barras cambian de sitio, y el margen cambia con ellas.

### El ciclo de vida y el giro de pantalla

Una Activity pasa por varios estados: se crea (`onCreate`), se ve, pasa a segundo plano y se destruye. Es su **ciclo de vida**.

**Al girar el móvil, Android destruye la Activity y la vuelve a crear** con la nueva orientación. Se vuelve a ejecutar `onCreate` y, con él, `setContent`: la pantalla de Compose se crea de nuevo, desde cero.

- Lo que se guardaba con [`remember`](#remember-y-mutablestateof) dentro de la pantalla **se pierde**.
- Lo que hace falta conservar se guarda **fuera de la pantalla**, en un ViewModel, que se explica a continuación.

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
| **ViewModel** | Guarda el estado, lo cambia cuando la pantalla avisa y lo entrega | Dibujar |
| **Modelo** | Dice qué forma tienen los datos y hace los cálculos que solo dependen de ellos | Depender de Android ni de las demás capas |

- **El modelo** es Kotlin puro: no importa nada de Android ni de Compose. Se podría usar igual en un programa de consola.
- La clase del modelo con **todo lo que necesita la pantalla** para dibujarse se llama el **estado de la pantalla**, a menudo `…UiState`, de *User Interface*: interfaz de usuario.
- Se construyen **de abajo arriba**: el modelo, que no depende de nada; la pantalla; y el ViewModel, que une las dos.

Si cambia una capa, las demás no se tocan: si se añade un valor a una `enum` del modelo, la pantalla lo muestra sin cambiar nada.

### El ViewModel

Un **ViewModel** es una clase que guarda el estado de una pantalla **fuera de ella**:

- recibe los avisos de la pantalla, con sus funciones públicas, como `cambiarA()`;
- cambia el estado;
- y lo entrega a la pantalla, con un [`StateFlow`](#stateflow-y-mutablestateflow).

```kotlin
class CircuitoViewModel : ViewModel() { … }
```

Se escribe [heredando](#herencia) de **`ViewModel`**, de la librería `lifecycle-viewmodel-compose` ([librerías](#librerías-y-dependencias)).

**Sobrevive al giro.** Android guarda el ViewModel aparte: al girar, destruye la Activity y la pantalla, pero el ViewModel sigue, y con él el estado. Solo se destruye cuando se cierra la pantalla de verdad.

**`viewModel()`** da el ViewModel de una pantalla: la primera vez lo crea, y después, también tras el giro, devuelve el mismo. Se suele poner como valor por defecto del parámetro de la pantalla:

```kotlin
@Composable
fun PantallaPuertas(viewModel: CircuitoViewModel = viewModel()) { … }
```

### StateFlow y MutableStateFlow

Un **`StateFlow`** es un dato que **siempre tiene un valor actual** y que **avisa** cada vez que cambia. Es la forma en que el ViewModel entrega el estado.

```kotlin
private val _circuito = MutableStateFlow(Circuito())
val circuito: StateFlow<Circuito> = _circuito.asStateFlow()
```

- **`MutableStateFlow(inicial)`** es un `StateFlow` que **se puede cambiar**, con su valor inicial.
- Se guarda como [`private`](#private), y hacia fuera se ofrece la versión que solo se puede leer, con **`asStateFlow()`**. Así, solo el ViewModel cambia el estado.
- **`StateFlow<Circuito>`** es el tipo: un `StateFlow` cuyos valores son de tipo `Circuito`.
- **`.value`** es su valor actual.
- **`update { it.copy(…) }`** lo cambia: la lambda recibe el valor actual (`it`) y devuelve el nuevo, una [copia](#data-class-y-copy) con un cambio.

Un `StateFlow` **solo avisa si el valor nuevo es distinto** del anterior, comparando con `equals`. Si se pone un valor igual al que había, no pasa nada.

### collectAsState

**`collectAsState()`** convierte un `StateFlow` en estado de Compose: empieza con su valor actual, y cada valor nuevo provoca una [recomposición](#el-estado-y-la-recomposición).

```kotlin
val circuito by viewModel.circuito.collectAsState()
```

Es `val`: la pantalla lee el estado, pero no lo asigna. Para cambiarlo, avisa al ViewModel.

### El flujo unidireccional de datos

El estado **baja** del ViewModel a la pantalla, y los eventos **suben** de la pantalla al ViewModel:

```
   ViewModel  ──── el estado baja ────▶  Pantalla
   ViewModel  ◀─── los eventos suben ──  Pantalla
```

1. La pantalla dibuja el estado que recibe.
2. La pantalla, al pulsar algo, avisa al ViewModel. No cambia nada ella.
3. El ViewModel cambia el estado.
4. El estado nuevo baja a la pantalla, que se redibuja.

Como los datos solo van en un sentido, siempre se sabe **quién cambia el estado**, el ViewModel, y **qué se ve**, lo que dice el estado.
