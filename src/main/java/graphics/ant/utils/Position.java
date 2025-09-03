package graphics.ant.utils;

/**
 * Representa una posición en la matriz con fila y columna.
 */
public class Position {
    private int row;
    private int col;

    /**
     * Constructor de la posición.
     * @param row Fila.
     * @param column Columna.
     */
    public Position(int row, int column) {
        this.row = row;
        this.col = column;
    }

    /**
     * Obtiene la fila.
     * @return Fila.
     */
    public int getRow() {
        return row;
    }

    /**
     * Establece la fila.
     * @param row Nueva fila.
     */
    public void setRow(int row) {
        this.row = row;
    }

    /**
     * Obtiene la columna.
     * @return Columna.
     */
    public int getCol() {
        return col;
    }

    /**
     * Establece la columna.
     * @param col Nueva columna.
     */
    public void setCol(int col) {
        this.col = col;
    }
}
