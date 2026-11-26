package core;


public class Barco {
    private final String nombre;
    private final int tamaño;
    private final int[] filas;
    private final int[] columnas;
    private final boolean[] tocadas;

    public Barco(String nombre, int tamaño, int fila, int columna, boolean horizontal) {
        this.nombre = nombre;
        this.tamaño = tamaño;
        this.filas = new int[tamaño];
        this.columnas = new int[tamaño];
        this.tocadas = new boolean[tamaño];
        for (int i = 0; i < tamaño; i++) {
            if (horizontal) {
                filas[i] = fila;
                columnas[i] = columna + i;
            } else {
                filas[i] = fila + i;
                columnas[i] = columna;
                filas[i] = fila +columna;
                System.out.println("nombre " + nombre);
            }
        }
    }
    public String getNombre(){
        return nombre;
    }
    public int getTamaño(){
        return tamaño;
    }
}
