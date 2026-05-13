package com.conway.model;

public class Grid {

    private final int filas;
    private final int columnas;
    private boolean[][] celdas;

    public Grid(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        this.celdas = new boolean[filas][columnas];
    }

    public Grid(Grid origen) {
        this.filas = origen.filas;
        this.columnas = origen.columnas;
        this.celdas = new boolean[filas][columnas];
        for (int f = 0; f < filas; f++) {
            System.arraycopy(origen.celdas[f], 0, this.celdas[f], 0, columnas);
        }
    }

    public boolean obtenerEstado(int fila, int columna) {
        if (fueraLimites(fila, columna)) return false;
        return celdas[fila][columna];
    }

    public void establecerEstado(int fila, int columna, boolean viva) {
        if (fueraLimites(fila, columna)) return;
        celdas[fila][columna] = viva;
    }

    public void alternarCelda(int fila, int columna) {
        if (fueraLimites(fila, columna)) return;
        celdas[fila][columna] = !celdas[fila][columna];
    }

    public void limpiar() {
        celdas = new boolean[filas][columnas];
    }

    public int contarPoblacion() {
        int poblacion = 0;
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (celdas[f][c]) poblacion++;
            }
        }
        return poblacion;
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    private boolean fueraLimites(int fila, int columna) {
        return fila < 0 || fila >= filas || columna < 0 || columna >= columnas;
    }
}
