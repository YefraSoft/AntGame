# Ant

Aplicación JavaFX para simular el movimiento de un jugador en una matriz, con actualización de vecinos y estilos personalizados.

## Características

- Generación dinámica de matriz según filas y columnas.
- Movimiento del jugador con teclado (flechas).
- Actualización visual y lógica de vecinos.
- Interfaz gráfica con FXML y estilos CSS.
- Solo acepta valores numéricos en los campos de entrada.

## Estructura

- `src/main/java/graphics/ant/app.java`: Clase principal de la aplicación.
- `src/main/java/graphics/ant/controllers/MainView.java`: Controlador de la vista principal.
- `src/main/java/graphics/ant/utils/Position.java`: Clase para representar posiciones en la matriz.
- `src/main/java/graphics/ant/utils/Neighbor.java`: Enum para los vecinos de una celda.
- `src/main/resources/graphics/ant/main-view.fxml`: Vista principal en FXML.
- `src/main/resources/graphics/ant/style.css`: Estilos CSS para la interfaz.

## Requisitos

- Java 17+
- Maven 3.8+
- JavaFX 17 (se descarga automáticamente por Maven)

## Ejecución

```sh
mvn clean javafx:run
```

## Uso

1. Ingresa el número de filas y columnas.
2. Haz clic en "Generar" para crear la matriz.
3. Haz clic en "Start" para iniciar el juego.
4. Usa las flechas del teclado para mover al jugador por la matriz.

## Licencia

Licencia Apache 2.0

---

**Autor: YefraSoft**  
Proyecto de ejemplo para prácticas de JavaFX y Maven.