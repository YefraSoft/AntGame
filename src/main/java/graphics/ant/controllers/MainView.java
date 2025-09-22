package graphics.ant.controllers;

import graphics.ant.utils.Neighbor;
import graphics.ant.utils.Position;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;

import java.util.EnumMap;
import java.util.Map;
import java.util.Random;
import java.util.function.UnaryOperator;

/**
 * Controlador principal para la vista de la matriz y el juego.
 * Gestiona la generación de la matriz, el movimiento del jugador y la lógica de
 * vecinos.
 */
public class MainView {

    private boolean isGameStart = false;
    private boolean isMatrixMaked = false;
    private final Position playerPosition = new Position(0, 0);
    private final Position previousPlayerPosition = new Position(0, 0);
    private EnumMap<Neighbor, Position> neighbords = new EnumMap<>(Neighbor.class);
    private int rowsBound = 0;
    private int colsBound = 0;

    @FXML
    public Button actionButton;
    public Button startButton;

    /**
     * Inicializa los campos de entrada para aceptar solo números.
     */
    @FXML
    public void initialize() {
        setNumericInput(fieldsInput);
        setNumericInput(columnsInput);
    }

    @FXML
    public TextField fieldsInput;
    @FXML
    public TextField columnsInput;
    @FXML
    public GridPane matrixGrid;

    /**
     * Genera la matriz de juego según las filas y columnas ingresadas.
     * 
     * @param actionEvent Evento de acción del botón.
     */
    @FXML
    public void GenerateMatrix(ActionEvent actionEvent) {
        if (!fieldsInput.getText().isEmpty() && !columnsInput.getText().isEmpty()) {
            actionButton.setText("Reload");
            matrixGrid.getChildren().clear();
            try {
                rowsBound = Integer.parseInt(fieldsInput.getText());
                colsBound = Integer.parseInt(columnsInput.getText());

                for (int r = 0; r < rowsBound; r++) {
                    for (int c = 0; c < colsBound; c++) {
                        Label value = new Label();
                        value.setId("pos-" + r + "-" + c);
                        value.setText("0");
                        value.setPrefWidth(10);
                        value.getStyleClass().add("num-0");
                        value.setPrefHeight(10);
                        matrixGrid.add(value, c, r);
                    }
                }
                rowsBound--;
                colsBound--;
                isMatrixMaked = true;
            } catch (Exception e) {
                throw new RuntimeException(e);

            }
        }
    }

    /**
     * Maneja el evento de teclado para mover al jugador si el juego está iniciado.
     * 
     * @param keyEvent Evento de teclado.
     */
    @FXML
    public void KeyPressed(KeyEvent keyEvent) {
        if (isGameStart) {
            KeyCode key = keyEvent.getCode();
            MovePlayer(key);
            RefreshMatrix();
            matrixGrid.requestFocus();
        }
    }

    /**
     * Configura el campo de texto para aceptar solo valores numéricos.
     * 
     * @param textField Campo de texto a configurar.
     */
    @FXML
    private void setNumericInput(TextField textField) {
        UnaryOperator<TextFormatter.Change> filter = change -> {
            String newText = change.getControlNewText();
            return newText.matches("\\d*") ? change : null;
        };
        textField.setTextFormatter(new TextFormatter<>(filter));
    }

    /**
     * Inicia el juego y coloca al jugador en una posición aleatoria.
     * 
     * @param actionEvent Evento de acción del botón.
     */
    @FXML
    public void gameStart(ActionEvent actionEvent) {
        if (isMatrixMaked) {
            isGameStart = true;
            Random rd = new Random();

            playerPosition.setRow(rd.nextInt(0, rowsBound));
            playerPosition.setCol(rd.nextInt(0, colsBound));

            // Actualizar la posición anterior
            previousPlayerPosition.setRow(playerPosition.getRow());
            previousPlayerPosition.setCol(playerPosition.getCol());

            Label target = (Label) matrixGrid.lookup("#pos-" + playerPosition.getRow() + "-" + playerPosition.getCol());
            if (target != null) {
                clearAllStyleClasses(target);
                target.getStyleClass().add("player");
            }
            matrixGrid.requestFocus();
        }
    }

    /**
     * Actualiza la matriz y los valores de los vecinos después de mover al jugador.
     */
    private void RefreshMatrix() {
        // Limpiar la posición anterior del jugador
        clearPreviousPlayerPosition();

        // Actualizar la nueva posición del jugador
        Label player = (Label) matrixGrid.lookup("#pos-" + playerPosition.getRow() + "-" + playerPosition.getCol());
        if (player != null) {
            int playerScore = Integer.parseInt(player.getText());

            // Remover todas las clases de estilo previas
            clearAllStyleClasses(player);

            if (playerScore < 9) {
                player.setText(String.valueOf(playerScore + 1));
            } else {
                player.setText("0");
            }
            player.getStyleClass().add("player");
        }

        // Actualizar los vecinos
        for (Map.Entry<Neighbor, Position> value : neighbords.entrySet()) {
            Position neighborPosition = value.getValue();
            Label neighbor = (Label) matrixGrid
                    .lookup("#pos-" + neighborPosition.getRow() + "-" + neighborPosition.getCol());

            if (neighbor != null) {
                int neighborScore = Integer.parseInt(neighbor.getText());

                // Remover todas las clases de estilo previas
                clearAllStyleClasses(neighbor);

                if (neighborScore < 9) {
                    int newScore = neighborScore + 1;
                    neighbor.setText(String.valueOf(newScore));
                    neighbor.getStyleClass().add("num-" + newScore);
                } else {
                    neighbor.setText("0");
                    neighbor.getStyleClass().add("num-0");
                }
            }
        }

        // Actualizar la posición anterior para la próxima vez
        previousPlayerPosition.setRow(playerPosition.getRow());
        previousPlayerPosition.setCol(playerPosition.getCol());
    }

    /**
     * Limpia todas las clases de estilo de un Label.
     * 
     * @param label El Label del cual limpiar los estilos.
     */
    private void clearAllStyleClasses(Label label) {
        label.getStyleClass().removeIf(styleClass -> styleClass.startsWith("num-") || styleClass.equals("player"));
    }

    /**
     * Limpia los estilos de la posición anterior del jugador.
     */
    private void clearPreviousPlayerPosition() {
        if (previousPlayerPosition.getRow() != playerPosition.getRow() ||
                previousPlayerPosition.getCol() != playerPosition.getCol()) {

            Label previousPlayer = (Label) matrixGrid.lookup(
                    "#pos-" + previousPlayerPosition.getRow() + "-" + previousPlayerPosition.getCol());

            if (previousPlayer != null) {
                int score = Integer.parseInt(previousPlayer.getText());
                clearAllStyleClasses(previousPlayer);
                previousPlayer.getStyleClass().add("num-" + score);
            }
        }
    }

    /**
     * Mueve al jugador según la tecla presionada y actualiza los vecinos.
     * 
     * @param key Código de la tecla presionada.
     */
    private void MovePlayer(KeyCode key) {
        switch (key) {
            case UP -> {
                if (playerPosition.getRow() > 0) {
                    playerPosition.setRow(playerPosition.getRow() - 1);
                    RefreshNeighbors();
                } else {
                    playerPosition.setRow(rowsBound);
                    RefreshNeighbors();
                }
            }
            case DOWN -> {
                if (playerPosition.getRow() < rowsBound) {
                    playerPosition.setRow(playerPosition.getRow() + 1);
                    RefreshNeighbors();
                } else {
                    playerPosition.setRow(0);
                    RefreshNeighbors();
                }
            }
            case LEFT -> {
                if (playerPosition.getCol() > 0) {
                    playerPosition.setCol(playerPosition.getCol() - 1);
                    RefreshNeighbors();
                } else {
                    playerPosition.setCol(colsBound);
                    RefreshNeighbors();
                }
            }
            case RIGHT -> {
                if (playerPosition.getCol() < colsBound) {
                    playerPosition.setCol(playerPosition.getCol() + 1);
                    RefreshNeighbors();
                } else {
                    playerPosition.setCol(0);
                    RefreshNeighbors();
                }
            }
            default -> {
                // Ignorar otras teclas
            }
        }
    }

    /**
     * Actualiza las posiciones de los vecinos según la posición actual del jugador.
     */
    private void RefreshNeighbors() {

        if (playerPosition.getRow() == 0 && playerPosition.getCol() == 0) {
            PlayerInUpLeftCorner();
        } else if (playerPosition.getRow() == 0 && playerPosition.getCol() == colsBound) {
            PlayerInUpRightCorner();
        } else if (playerPosition.getRow() == rowsBound && playerPosition.getCol() == 0) {
            PlayerInDownLeftCorner();
        } else if (playerPosition.getRow() == rowsBound && playerPosition.getCol() == colsBound) {
            PlayerInDownRightCorner();
        } else if (playerPosition.getCol() == 0) {
            PlayerInLeftBound();
        } else if (playerPosition.getCol() == colsBound) {
            PlayerInRightBound();
        } else if (playerPosition.getRow() == 0) {
            PlayerInUpBound();
        } else if (playerPosition.getRow() == rowsBound) {
            PlayerInDownBound();
        } else {
            PlayerInRange(); // Free movement
        }
    }

    private void PlayerInUpLeftCorner() {
        neighbords.put(Neighbor.LEFT, new Position(playerPosition.getRow(), colsBound));
        neighbords.put(Neighbor.LEFT_DOWN, new Position(playerPosition.getRow() + 1, colsBound));
        neighbords.put(Neighbor.UP, new Position(rowsBound, playerPosition.getCol()));
        neighbords.put(Neighbor.RIGHT_UP, new Position(rowsBound, playerPosition.getCol() + 1));
        neighbords.put(Neighbor.LEFT_UP, new Position(rowsBound, colsBound));

        neighbords.put(Neighbor.RIGHT, new Position(playerPosition.getRow(), playerPosition.getCol() + 1));
        neighbords.put(Neighbor.DOWN_RIGHT, new Position(playerPosition.getRow() + 1, playerPosition.getCol() + 1));
        neighbords.put(Neighbor.DOWN, new Position(playerPosition.getRow() + 1, playerPosition.getCol()));
    }

    private void PlayerInUpRightCorner() {
        neighbords.put(Neighbor.LEFT_UP, new Position(rowsBound, playerPosition.getCol() - 1));
        neighbords.put(Neighbor.UP, new Position(rowsBound, playerPosition.getCol()));
        neighbords.put(Neighbor.DOWN_RIGHT, new Position(playerPosition.getRow() + 1, 0));
        neighbords.put(Neighbor.RIGHT, new Position(playerPosition.getRow(), 0));
        neighbords.put(Neighbor.RIGHT_UP, new Position(rowsBound, 0));

        neighbords.put(Neighbor.DOWN, new Position(playerPosition.getRow() + 1, playerPosition.getCol()));
        neighbords.put(Neighbor.LEFT_DOWN, new Position(playerPosition.getRow() + 1, playerPosition.getCol() - 1));
        neighbords.put(Neighbor.LEFT, new Position(playerPosition.getRow(), playerPosition.getCol() - 1));
    }

    private void PlayerInDownLeftCorner() {
        neighbords.put(Neighbor.LEFT_UP, new Position(playerPosition.getRow() - 1, colsBound));
        neighbords.put(Neighbor.LEFT, new Position(playerPosition.getRow(), colsBound));
        neighbords.put(Neighbor.LEFT_DOWN, new Position(0, colsBound));
        neighbords.put(Neighbor.DOWN, new Position(0, playerPosition.getCol()));
        neighbords.put(Neighbor.DOWN_RIGHT, new Position(0, playerPosition.getCol() + 1));

        neighbords.put(Neighbor.RIGHT, new Position(playerPosition.getRow(), playerPosition.getCol() + 1));
        neighbords.put(Neighbor.RIGHT_UP, new Position(playerPosition.getRow() - 1, playerPosition.getCol() + 1));
        neighbords.put(Neighbor.UP, new Position(playerPosition.getRow() - 1, playerPosition.getCol()));
    }

    private void PlayerInDownRightCorner() {
        neighbords.put(Neighbor.LEFT_DOWN, new Position(0, playerPosition.getCol() - 1));
        neighbords.put(Neighbor.DOWN, new Position(0, playerPosition.getCol()));
        neighbords.put(Neighbor.DOWN_RIGHT, new Position(0, 0));
        neighbords.put(Neighbor.RIGHT, new Position(playerPosition.getRow(), 0));
        neighbords.put(Neighbor.RIGHT_UP, new Position(playerPosition.getRow() - 1, 0));

        neighbords.put(Neighbor.UP, new Position(playerPosition.getRow() - 1, playerPosition.getCol()));
        neighbords.put(Neighbor.LEFT_UP, new Position(playerPosition.getRow() - 1, playerPosition.getCol() - 1));
        neighbords.put(Neighbor.LEFT, new Position(playerPosition.getRow(), playerPosition.getCol() - 1));
    }

    private void PlayerInDownBound() {
        neighbords.put(Neighbor.DOWN, new Position(0, playerPosition.getCol()));
        neighbords.put(Neighbor.LEFT_DOWN, new Position(0, playerPosition.getCol() - 1));
        neighbords.put(Neighbor.DOWN_RIGHT, new Position(0, playerPosition.getCol() + 1));

        neighbords.put(Neighbor.LEFT_UP, new Position(playerPosition.getRow() - 1, playerPosition.getCol() - 1));
        neighbords.put(Neighbor.UP, new Position(playerPosition.getRow() - 1, playerPosition.getCol()));
        neighbords.put(Neighbor.LEFT, new Position(playerPosition.getRow(), playerPosition.getCol() - 1));
        neighbords.put(Neighbor.RIGHT, new Position(playerPosition.getRow(), playerPosition.getCol() + 1));
        neighbords.put(Neighbor.RIGHT_UP, new Position(playerPosition.getRow() - 1, playerPosition.getCol() + 1));
    }

    private void PlayerInUpBound() {
        neighbords.put(Neighbor.LEFT_UP, new Position(rowsBound, playerPosition.getCol() - 1));
        neighbords.put(Neighbor.RIGHT_UP, new Position(rowsBound, playerPosition.getCol() + 1));
        neighbords.put(Neighbor.UP, new Position(rowsBound, playerPosition.getCol()));

        neighbords.put(Neighbor.LEFT, new Position(playerPosition.getRow(), playerPosition.getCol() - 1));
        neighbords.put(Neighbor.LEFT_DOWN, new Position(playerPosition.getRow() + 1, playerPosition.getCol() - 1));
        neighbords.put(Neighbor.DOWN, new Position(playerPosition.getRow() + 1, playerPosition.getCol()));
        neighbords.put(Neighbor.DOWN_RIGHT, new Position(playerPosition.getRow() + 1, playerPosition.getCol() + 1));
        neighbords.put(Neighbor.RIGHT, new Position(playerPosition.getRow(), playerPosition.getCol() + 1));
    }

    private void PlayerInLeftBound() {
        neighbords.put(Neighbor.LEFT_UP, new Position(playerPosition.getRow() - 1, colsBound));
        neighbords.put(Neighbor.LEFT, new Position(playerPosition.getRow(), colsBound));
        neighbords.put(Neighbor.LEFT_DOWN, new Position(playerPosition.getRow() + 1, colsBound));

        neighbords.put(Neighbor.DOWN, new Position(playerPosition.getRow() + 1, playerPosition.getCol()));
        neighbords.put(Neighbor.DOWN_RIGHT, new Position(playerPosition.getRow() + 1, playerPosition.getCol() + 1));
        neighbords.put(Neighbor.RIGHT, new Position(playerPosition.getRow(), playerPosition.getCol() + 1));
        neighbords.put(Neighbor.RIGHT_UP, new Position(playerPosition.getRow() - 1, playerPosition.getCol() + 1));
    }

    private void PlayerInRightBound() {
        neighbords.put(Neighbor.DOWN_RIGHT, new Position(playerPosition.getRow() + 1, 0));
        neighbords.put(Neighbor.RIGHT, new Position(playerPosition.getRow(), 0));
        neighbords.put(Neighbor.RIGHT_UP, new Position(playerPosition.getRow() - 1, 0));

        neighbords.put(Neighbor.LEFT_UP, new Position(playerPosition.getRow() - 1, playerPosition.getCol() - 1));
        neighbords.put(Neighbor.LEFT, new Position(playerPosition.getRow(), playerPosition.getCol() - 1));
        neighbords.put(Neighbor.LEFT_DOWN, new Position(playerPosition.getRow() + 1, playerPosition.getCol() - 1));
        neighbords.put(Neighbor.DOWN, new Position(playerPosition.getRow() + 1, playerPosition.getCol()));
    }

    private void PlayerInRange() {
        neighbords.put(Neighbor.LEFT_UP, new Position(playerPosition.getRow() - 1, playerPosition.getCol() - 1));
        neighbords.put(Neighbor.UP, new Position(playerPosition.getRow() - 1, playerPosition.getCol()));
        neighbords.put(Neighbor.LEFT, new Position(playerPosition.getRow(), playerPosition.getCol() - 1));
        neighbords.put(Neighbor.LEFT_DOWN, new Position(playerPosition.getRow() + 1, playerPosition.getCol() - 1));
        neighbords.put(Neighbor.DOWN, new Position(playerPosition.getRow() + 1, playerPosition.getCol()));
        neighbords.put(Neighbor.DOWN_RIGHT, new Position(playerPosition.getRow() + 1, playerPosition.getCol() + 1));
        neighbords.put(Neighbor.RIGHT, new Position(playerPosition.getRow(), playerPosition.getCol() + 1));
        neighbords.put(Neighbor.RIGHT_UP, new Position(playerPosition.getRow() - 1, playerPosition.getCol() + 1));
    }
}
