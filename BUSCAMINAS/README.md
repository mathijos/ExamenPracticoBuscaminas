# Buscaminas en consola

Proyecto Java con arquitectura MVC para jugar Buscaminas en una consola de 10 x 10 casillas.

## Requisitos

- JDK 8 o superior.

## Ejecutar

Desde la carpeta del proyecto:

```powershell
javac -encoding UTF-8 -d out src/buscaminas/Main.java src/buscaminas/controlador/JuegoControlador.java src/buscaminas/vista/ConsolaVista.java src/buscaminas/modelo/*.java src/buscaminas/excepciones/*.java src/buscaminas/persistencia/GestorPartida.java
java -cp out buscaminas.Main
```

## Comandos

- `D A5`: descubre la casilla A5.
- `M A5`: marca o desmarca la casilla A5.
- `G`: guarda la partida en `buscaminas_guardado.dat`.
- `C`: carga la partida guardada.
- `S`: sale del programa.

## Prueba basica

```powershell
javac -encoding UTF-8 -d out src/buscaminas/Main.java src/buscaminas/controlador/JuegoControlador.java src/buscaminas/vista/ConsolaVista.java src/buscaminas/modelo/*.java src/buscaminas/excepciones/*.java src/buscaminas/persistencia/GestorPartida.java test/TableroTest.java
java -cp out test.TableroTest
```
