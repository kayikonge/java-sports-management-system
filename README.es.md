# Sistema de Gestión Deportiva

Aplicación de consola desarrollada en Java para gestionar jugadores, puntuaciones, clasificaciones y emparejamientos. El proyecto demuestra conceptos de programación orientada a objetos y la implementación de listas enlazadas simples e iteradores propios.

> **Contexto académico:** El proyecto parte de una práctica grupal de la asignatura de Programación Orientada a Objetos (POO) de la Universidad Politécnica de Madrid (UPM), ETSISI. Este repositorio es una versión reorganizada y refactorizada para portfolio. Mantén una descripción fiel de tu contribución, reconoce a los colaboradores originales cuando corresponda y confirma que tienes permiso para publicar la práctica antes de hacer público el repositorio.

## Funcionalidades

- Añadir, buscar, actualizar, listar y eliminar jugadores.
- Evitar nombres duplicados sin distinguir mayúsculas y minúsculas.
- Ordenar jugadores por puntuación descendente mediante bubble sort.
- Crear emparejamientos manuales.
- Generar emparejamientos aleatorios; si el número de jugadores es impar, uno queda exento (bye).
- Evitar que un jugador participe en más de un emparejamiento activo.
- Eliminar los emparejamientos relacionados cuando se elimina un jugador.
- Validar nombres vacíos, números no válidos, jugadores inexistentes e índices fuera de rango.

## Aspectos técnicos

| Área | Implementación |
|---|---|
| Lenguaje | Java 11 o superior |
| Arquitectura | Paquetes de modelo, colecciones e interfaz de consola |
| Estructuras de datos | Listas enlazadas simples propias para jugadores y emparejamientos |
| Iteración | Iteradores fail-fast que implementan `java.util.Iterator` |
| Algoritmo | Bubble sort estable por puntuación descendente |
| Aleatoriedad | `Collections.shuffle` con una instancia `Random` inyectable |
| Construcción | Maven |
| Pruebas | JUnit 5 |
| Integración continua | GitHub Actions (`mvn clean verify`) |

La lista de jugadores mantiene referencias al primer y último nodo, por lo que insertar al final cuesta **O(1)**. Buscar, eliminar y acceder por índice requieren **O(n)**. Bubble sort tiene un coste de **O(n²)** en el peor caso.

## Requisitos

- JDK 11 o posterior
- Maven 3.8 o posterior

## Compilar y ejecutar

```bash
git clone https://github.com/<tu-usuario>/java-sports-management-system.git
cd java-sports-management-system
mvn clean package
java -jar target/sports-management-system-1.0.0.jar
```

La aplicación comienza con cinco jugadores de demostración. Los datos se almacenan en memoria y se pierden al cerrar la aplicación.

## Comandos disponibles

| Comando | Descripción |
|---|---|
| `create` | Añadir un jugador (solicita nombre y puntuación) |
| `remove` | Eliminar un jugador y sus emparejamientos |
| `show` | Mostrar todos los jugadores |
| `rank` | Ordenar y mostrar jugadores por puntuación descendente |
| `score` | Actualizar la puntuación de un jugador |
| `matchmake` | Crear un emparejamiento manual |
| `random_matchmake` | Sustituir los emparejamientos por parejas aleatorias; si hay un número impar, queda un jugador exento |
| `show_matchmake` | Mostrar los emparejamientos actuales |
| `clear_matchmake` | Eliminar todos los emparejamientos |
| `menu` | Mostrar los comandos |
| `exit` | Salir de la aplicación |

## Ejecutar las pruebas

```bash
mvn test
```

Las pruebas cubren nombres duplicados, ordenación seguida de inserción, estabilidad del orden, eliminación de nodos iniciales/finales, índices no válidos, actualización de jugadores inexistentes, modificación concurrente durante la iteración, prevención de emparejamientos duplicados y emparejamientos aleatorios con cantidades pares e impares.

## Estructura del proyecto

```text
src/
├── main/java/com/upm/sportsmanagement/
│   ├── Main.java
│   ├── cli/ConsoleApplication.java
│   ├── collection/MatchLinkedList.java
│   ├── collection/PlayerLinkedList.java
│   └── model/
│       ├── Match.java
│       └── Player.java
└── test/java/com/upm/sportsmanagement/
    ├── MatchLinkedListTest.java
    └── PlayerLinkedListTest.java
```

## Alcance y limitaciones

Es un proyecto educativo de consola, no una plataforma de torneos de producción. No incluye base de datos, persistencia, autenticación, interfaz gráfica ni API de red.

No se incluye una licencia de código abierto porque no se ha confirmado la licencia de la práctica original ni los permisos del grupo. Confirma la autoría y los permisos antes de añadir una licencia o publicar el repositorio.

Documentación en inglés: [README.md](README.md).

Descripción para el CV (español e inglés): [docs/CV_DESCRIPTION.md](docs/CV_DESCRIPTION.md).
