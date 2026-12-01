# 🐾 Quiz Protectora

Juego de preguntas y respuestas por consola, hecho en Java, para aprender sobre el **cuidado diario de las mascotas** y la **adopción y tenencia responsable**. Está pensado como material de concienciación para una protectora de animales.

El jugador elige una categoría y cuántas preguntas quiere contestar. El juego le va planteando preguntas de tipo test, premia las rachas de aciertos con puntos extra y termina la partida si falla tres veces seguidas. Al final se muestra un resumen con su porcentaje de aciertos y un mensaje de ánimo.

## Características

- **Dos categorías** con 20 preguntas cada una (40 en total):
  1. Cuidados diarios de tu mascota
  2. Adopción y tenencia responsable
- **De 5 a 20 preguntas por partida**, elegidas al azar dentro de la categoría y sin repetirse.
- **Preguntas tipo test** con tres opciones (a, b o c). Se acepta la respuesta en mayúsculas o minúsculas.
- **Sistema de rachas y bonus:** a partir del tercer acierto consecutivo se suman 100 puntos por cada acierto.
- **Game over** si se cometen 3 errores seguidos.
- **Mensaje final según el porcentaje de aciertos.**
- **Historial de partidas** de la sesión: al salir se muestran el usuario, la fecha y hora, las respuestas correctas e incorrectas y el bonus de cada partida.
- **Validación de todas las entradas:** si el usuario escribe algo no válido, el programa lo avisa y vuelve a preguntar.

## Cómo se juega

1. Escribe tu **nombre de usuario** (no puede estar vacío).
2. Elige la **categoría**: `1` o `2`.
3. Indica **cuántas preguntas** quieres responder (entre 5 y 20).
4. Responde cada pregunta con `a`, `b` o `c`.
5. Al terminar verás tu resultado y podrás **jugar de nuevo** (`1`) o **salir** (`2`).
6. Al salir se muestra el historial de todas las partidas jugadas en esa sesión.

### Reglas de puntuación

| Regla | Detalle |
|---|---|
| Racha | 3 o más aciertos seguidos activan el bonus |
| Bonus | +100 puntos por cada acierto a partir del tercero consecutivo (3 seguidos = 100, 4 = 200, 5 = 300…) |
| Fallo | Rompe la racha, pero el bonus ya acumulado se conserva |
| Game over | 3 respuestas incorrectas seguidas terminan la partida |

### Mensajes finales

El porcentaje se calcula como aciertos entre el total de preguntas de la partida.

| Porcentaje de aciertos | Mensaje |
|---|---|
| Menos del 34 % | «Debes esforzarte un poco mas!!» |
| Del 34 % al 66,99 % | «Has respondido correctamente pocas preguntas, pero puedes mejorar!!» |
| Del 67 % al 99,99 % | «Has respondido gran parte de las preguntas correctamente, vas por buen camino!!» |
| 100 % | «Has respondido todas las preguntas correctamente, sigue asi!!» |

## Ejemplo de partida

```text
Introduzca su nombre de usuario
Ana
----------------------------------------------------------------------------------------
Seleccione una de las categorias
1) Cuidados diarios de tu mascota
2) Adopción y tenencia responsable
1
----------------------------------------------------------------------------------------
Introduzca la cantidad de preguntas que desea responder (minimo 5 preguntas, como maximo 20 preguntas)
5
----------------------------------------------------------------------------------------
Pregunta 1 de 5
¿Qué es la esterilización?
A) Una limpieza de dientes
B) Una operación que evita que tenga crías no deseadas
C) Un baño especial
Ingrese su respuesta
b
Respuesta correcta
----------------------------------------------------------------------------------------
...
JUEGO TERMINADO
Has respondido gran parte de las preguntas correctamente, vas por buen camino!!
Porcentaje de aciertos: 80,00%
Correctas: 4 | Incorrectas: 1 | Bonus: 200
1. Jugar de nuevo
2. Salir
2
----------------------------------------------------------------------------------------
Usuario: Ana | Fecha: 01/12/2026 08:24 | Correctas: 4 | Incorrectas: 1 | Bonus: 200
```

## Requisitos

- **Java 8 o superior** (se ha ejecutado con OpenJDK 21).
- No usa librerías externas.

## Cómo ejecutarlo

Clona el repositorio:

```bash
git clone https://github.com/<tu-usuario>/<tu-repositorio>.git
cd <tu-repositorio>
```

Compila y ejecuta desde la carpeta que contiene el paquete `quiz_protectora` (normalmente `src`):

```bash
cd src
javac -encoding UTF-8 -d ../out quiz_protectora/*.java
java -Dfile.encoding=UTF-8 -cp ../out quiz_protectora.Main
```

También puedes abrir el proyecto en un IDE (IntelliJ IDEA, Eclipse, NetBeans…) y ejecutar la clase `Main`.

> **Nota sobre los acentos:** si en Windows los acentos o la «ñ» salen mal en la consola, ejecuta antes `chcp 65001` o usa la opción `-Dfile.encoding=UTF-8` del comando anterior.
>
> **Nota sobre los decimales:** el porcentaje usa el formato de tu sistema, así que verás `80,00%` con configuración regional española y `80.00%` con la inglesa.

## Estructura del proyecto

```text
quiz_protectora/
├── Main.java          # Punto de entrada: bucle de partidas y estadísticas finales
├── QuizEngine.java    # Lógica del juego: entradas, rachas, bonus, mensajes e historial
├── QuestionBank.java  # Banco de 40 preguntas y selección aleatoria por categoría
├── Question.java      # Pregunta: texto, categoría y respuestas
├── Answer.java        # Opción de respuesta: letra, texto y si es la correcta
└── GameRecord.java    # Registro de una partida terminada
```

### Cómo encajan las clases

- **`Main`** crea un `QuizEngine`, lanza partidas mientras el jugador quiera repetir y, al salir, muestra el historial.
- **`QuizEngine`** controla todo el flujo de una partida: pide los datos al jugador, valida las entradas, corrige las respuestas, calcula la racha, el bonus y el porcentaje, y guarda un `GameRecord` al terminar cada partida.
- **`QuestionBank`** carga las 40 preguntas, filtra las de la categoría elegida y devuelve una selección aleatoria sin repeticiones.
- **`Question`** y **`Answer`** modelan una pregunta con sus tres opciones y saben comprobar si una letra es la correcta.
- **`GameRecord`** guarda los datos de una partida y los devuelve ya formateados para el historial.

## Cómo añadir preguntas

Las preguntas están en `QuestionBank.java`, dentro del método `loadQuestions()`. Cada una se define con:

```java
questions[0] = createQuestion("¿Texto de la pregunta?", NAME_CATEGORY_1,
        "Opción A", "Opción B", "Opción C", 'b');
```

El último parámetro es la letra de la opción correcta. Si añades preguntas, recuerda actualizar `TOTAL_QUESTIONS` y tener en cuenta que cada categoría debe tener al menos tantas preguntas como el máximo permitido por partida (20).

## Autor

[Tu nombre] · Proyecto realizado para [asignatura / centro]
