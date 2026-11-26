package core;

public class Mesa {
    private int tamaño;
    private final int COLUMNAS = 10;
    private final int FILAS = 10;
    private char[][] casillas;

    public Mesa() {
        casillas = new char[FILAS][COLUMNAS];
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                casillas[i][j] = '.';
            }
        }
    }
}
