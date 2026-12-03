# Actividades · semana del 30 de noviembre al 4 de diciembre

Semana de repaso, sin actividad guiada nueva. El viernes 4 es el examen parcial **P2**, en papel, con todo lo de la 1ª evaluación que no evaluó Julia.

| Cuándo | Qué se hace |
|---|---|
| Martes 1 | [1. Terminar las actividades guiadas](#1-terminar-las-actividades-guiadas) y [2. ValoraPMDM y Flutter](#2-valorapmdm-y-flutter) |
| Miércoles 2 | [3. El simulacro](#3-el-simulacro) y [4. El banco de preguntas](#4-el-banco-de-preguntas) |
| Jueves 3 | [5. Puertas lógicas](#5-puertas-lógicas) |
| Viernes 4 (13:00 y 13:50) | Examen parcial **P2** |

## 1. Terminar las actividades guiadas

Las actividades guiadas (A) se califican una vez terminadas, en el ordenador de cada estudiante: la mitad de la nota son las 12 comprobaciones de su rúbrica y la otra mitad, 4 preguntas sobre cómo está hecha ([rúbricas](../../programacion/1a-evaluacion.md#actividades-guiadas-a)). Con cada una, por orden:

1. Abrir su rúbrica y probar en el propio ordenador cada comprobación, del nivel 1 al 4.
2. Lo que no sale, completarlo siguiendo la guía desde ese paso. Cada parte empieza con la anterior terminada, en su `plantilla`, y el [proyecto terminado](../../2026_11_16-20/soluciones/CentroAcogida.zip) sirve para comparar con lo propio.
3. Leer de qué trata cada una de las 4 preguntas de comprensión de su rúbrica y preparar la respuesta con el propio proyecto delante.

| Actividad | Guía |
|---|---|
| A1–A3 · Proyecto «Centro de acogida 2.0» | [1.ª parte, pasos 0 a 7](../../2026_11_02-06/actividades/proyecto-PMDM.md), [2.ª parte, pasos 8 a 10](../../2026_11_09-13/actividades/proyecto-PMDM.md) y [3.ª parte, pasos 11 a 15](../../2026_11_16-20/actividades/proyecto-PMDM.md) |

## 2. ValoraPMDM y Flutter

Las apps de la [semana del 23 al 27](../../2026_11_23-27/actividades), que repasan y consolidan la evaluación. Por orden:

1. Terminar [ValoraPMDM](../../2026_11_23-27/actividades/guia-ValoraPMDM.md) siguiendo su guía y compararla con el [proyecto terminado](../../2026_11_23-27/actividades/ValoraPMDM.zip).
2. Terminar [Hola Flutter](../../2026_11_23-27/actividades/guia-HolaFlutter.md), [ValoraDart](../../2026_11_23-27/actividades/guia-ValoraDart.md) y [ValoraFlutter](../../2026_11_23-27/actividades/guia-ValoraFlutter.md), en este orden, siguiendo sus guías.
3. Repasar los tipos de datos de Kotlin, Dart y Java, lado a lado, en [kotlin-dart-java.md](../../2026_11_23-27/actividades/kotlin-dart-java.md).

## 3. El simulacro

El [simulacro](../../programacion/simulacro-P2-PMDM.md) tiene el tamaño y las reglas del examen: 25 preguntas, 1 hora y 30 minutos, y con 20 puntos se obtiene un 10.

1. Contestar las 25 preguntas en 1 hora y 30 minutos, en papel, antes de leer la respuesta que hay debajo de cada una.
2. Corregir con las respuestas y contar los puntos: cada acierto de verdadero o falso suma 1 y cada error resta 0,5; cada pareja bien unida, 0,25.
3. De cada fallo, leer su porqué y el apartado de los apuntes que cita.

## 4. El banco de preguntas

1. Contestar el [banco de preguntas sin las respuestas](../../programacion/banco-preguntas.md), unidad por unidad.
2. Corregirlo con las [respuestas y su explicación](../../programacion/banco-preguntas-solucion.md).
3. De cada fallo, leer el apartado de los apuntes que cita la explicación.

## 5. Puertas lógicas

**Puertas lógicas** es una calculadora de puertas lógicas. Tiene dos entradas, A y B, que valen 0 o 1, y una puerta que se elige deslizando: AND, OR, NOT o XOR. Abajo muestra la salida, 0 o 1, encendida o apagada, como un LED.

La misma app está hecha dos veces, con los mismos archivos y los mismos pasos: en **Android**, con Kotlin y Jetpack Compose, y en **Flutter**, con Dart. En siete archivos reúne lo esencial de una app bien organizada: clases y `enum`, objetos que no cambian y se copian con un valor distinto, el estado de la pantalla, el ViewModel y cómo se conectan las capas, desde que se pulsa un panel hasta que cambia lo que se ve.

| Versión | Práctica | Teoría | Proyecto inicial | Proyecto terminado |
|---|---|---|---|---|
| Android | [logic_android_practica.md](logic_android/logic_android_practica.md) | [logic_android_teoria.md](logic_android/logic_android_teoria.md) | [puertas-logicas-android-inicial.zip](logic_android/puertas-logicas-android-inicial.zip) | [puertas-logicas-android-final.zip](logic_android/puertas-logicas-android-final.zip) |
| Flutter | [logic_flutter_practica.md](logic_flutter/logic_flutter_practica.md) | [logic_flutter_teoria.md](logic_flutter/logic_flutter_teoria.md) | [puertas-logicas-flutter-inicial.zip](logic_flutter/puertas-logicas-flutter-inicial.zip) | [puertas-logicas-flutter-final.zip](logic_flutter/puertas-logicas-flutter-final.zip) |

La práctica explica qué hace la app, sus capas y cómo se conectan, y da los pasos para construirla desde cero. La teoría explica todo lo que aparece en la práctica, en orden. El proyecto inicial tiene todos los archivos y las firmas de cada pieza, sin el código de dentro: cada hueco lleva el paso de la práctica que lo rellena.

1. Descomprimir el [proyecto terminado de Flutter](logic_flutter/puertas-logicas-flutter-final.zip), abrir su carpeta en VS Code con *File > Open Folder*, elegir **Chrome** como dispositivo en la barra de estado, abajo a la derecha, y ejecutarlo con *Run > Start Debugging* (F5). Se prueba la app: se pulsa A o B para cambiar entre 0 y 1, y se deslizan los nombres de las puertas para elegir una.
2. Leer la primera parte de la práctica: qué hace la app, sus capas y cómo se conectan.
3. Construir la app desde el proyecto inicial, siguiendo los pasos de la práctica en orden, y consultar la teoría cuando la práctica enlaza a ella.
4. Comparar el resultado con el proyecto terminado.

Las dos versiones se pueden hacer por separado. Al hacer las dos, cada pieza de una tiene su equivalente en la otra: `enum class` y `enum`, `copy` y `copyWith`, `HorizontalPager` y `PageView`, y `StateFlow` y `ChangeNotifier`.
