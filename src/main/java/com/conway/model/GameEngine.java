package com.conway.model;

public class GameEngine {

    public Grid siguienteGeneracion(Grid actual) {
        int filas = actual.getFilas();
        int columnas = actual.getColumnas();
        Grid siguiente = new Grid(filas, columnas);

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                int vecinosVivos = contarVecinos(actual, f, c);
                boolean estaViva = actual.obtenerEstado(f, c);
                siguiente.establecerEstado(f, c, aplicarReglas(estaViva, vecinosVivos));
            }
        }
        return siguiente;
    }

    private boolean aplicarReglas(boolean estaViva, int vecinosVivos) {
        if (estaViva) {
            return vecinosVivos == 2 || vecinosVivos == 3;
        } else {
            return vecinosVivos == 3;
        }
    }

    int contarVecinos(Grid grid, int fila, int columna) {
        int contador = 0;
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (df == 0 && dc == 0) continue;
                if (grid.obtenerEstado(fila + df, columna + dc)) {
                    contador++;
                }
            }
        }
        return contador;
    }
}
