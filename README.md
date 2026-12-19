# La casa del misterio

Dario Sierra Asenjo
1 DAW
Segunda evaluación

Videojuego de aventura de texto para consola, programado en Java.

---

## 1. Descripción y objetivo

*La casa del misterio* es una aventura de texto en la que el jugador despierta en una mansión oscura sin recordar quién es ni cómo ha llegado hasta allí. Para salir tendrá que explorar la casa, enfrentarse a decisiones y descubrir qué hacen en ese lugar los extraños seres que la habitan.

**Objetivo:** sobrevivir al combate, recuperar la memoria y encontrar a tu familia para escapar de la mansión.

La historia avanza mediante decisiones. Según el arma elegida y la decisión final, el jugador llega a un desenlace distinto.

---

## 2. Reglas básicas y funcionamiento

- El juego se maneja **escribiendo el número de la opción** elegida y pulsando Enter. En las escenas narrativas se pulsa Enter para avanzar.
- Al elegir una opción, la consecuencia de ella (siguiente texto) aparece sin necesidad de pulsar Enter para que aparezca.
- Al empezar una partida se introduce el nombre del personaje. Se parte con **100 puntos de vida** y el inventario vacío.
- Al acabar la partida se pueden consultar las estadísticas de la anterior en la opción 2.
- Las primeras opciones del juego no tienen mucha importancia sobre la historia.
- Al llegar al salón hay que elegir un arma, que se guarda en el inventario:
  - **Libro:** ataque más débil y constante (15-20 de daño).
  - **Espada:** ataque más fuerte, pero más arriesgada de conseguir (20-35 de daño).
- **Combate por turnos** contra un esqueleto con 50 puntos de vida:
  - *Atacar:* se causa daño al esqueleto y, si sigue vivo, este contraataca (5-9 puntos de daño).
  - *Defenderse:* se reduce el daño recibido (2-4 puntos), pero no se ataca.
- Si la vida llega a **0**, la partida termina con un *GAME OVER* y se vuelve al menú principal.
- Tras vencer al esqueleto, el jugador baja a la mazmorra y toma la **decisión final**: atacar al grupo de esqueletos o dejar que se acerquen. Cada elección conduce a un final diferente.
- Si se introduce una opción no válida o texto en lugar de un número, el juego muestra un aviso en rojo y vuelve a pedir el dato sin cerrarse.

### Menú principal

| Opción | Acción |
|---|---|
| 1 | Inicio de partida |
| 2 | Partida anterior (muestra el nombre, la vida y el inventario) |
| 3 | Inspeccionar pistas |
| 4 | Salir del juego |

### Finales

| Decisión final | Resultado |
|---|---|
| Atacar (con espada o libro) | El jugador consigue la llave, recuerda todo y escapa (final abierto: *¿HAS GANADO?*) |
| Dejar que se acerquen (con espada o libro) | Los esqueletos le enseñan una foto, reconoce a su familia y salen juntos de la mansión (*¡HAS GANADO!*) |

El texto de la escena previa y la frase de ataque cambian según el arma, pero la estructura del final es común.

---

## 3. Funcionalidades implementadas (primera evaluación)

- Menú principal con 4 opciones, repetido hasta elegir la opción de salir.
- Validación segura de entradas por teclado centralizada en `util.LectorConsola`.
- Salida por consola con formato y colores ANSI centralizados en `util.Colores`.
- Código modularizado en métodos `private static` dentro de `JuegoProgramacion` (con `main` como único método `public`).
- Narración interactiva con decisiones que se repiten si la respuesta no es válida.
- Elección de arma (espada o libro) que condiciona el combate y la escena final.
- Sistema de combate por turnos con daño aleatorio (`Math.random()`) y defensa.
- Sistema de vida del jugador y del enemigo, con pantalla de *Game Over*.
- Inventario mediante un **array unidimensional** de posiciones fijas:
  - `inventario[0]` → arma (`"Espada"` o `"Libro"`)
  - `inventario[1]` → llave (`"Llave"`)
  - Un hueco en `null` significa que ese objeto no se tiene.
- Visualización de la partida anterior (nombre, vida e inventario), recorriendo el array con un bucle y avisando si aún no hay partida previa.
- Un único bloque de combate y una única estructura para los finales, sin código duplicado entre espada y libro.
- Reinicio del estado (vida e inventario) al empezar una partida nueva.

**Contenidos de programación utilizados:** variables y constantes (`final`), `Scanner`, paquetes y clases de utilidad, condicionales (`if/else`, `switch`), bucles (`while`, `do/while`, `for`), arrays y operaciones con números aleatorios.

---

## 4. Estructura de archivos

```text
La-casa-del-misterio/
├── src/
│   ├── JuegoProgramacion.java  # Clase principal modularizada en métodos private static
│   └── util/
│       ├── Colores.java        # Constantes de colores ANSI para la consola
│       └── LectorConsola.java  # Lectura y validación segura por teclado
└── README.md                   # Este documento