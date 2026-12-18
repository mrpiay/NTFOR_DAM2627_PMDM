import 'package:flutter/material.dart';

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
