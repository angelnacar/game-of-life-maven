package com.conway.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GridTest {

    private Grid grid;

    @BeforeEach
    void setUp() {
        grid = new Grid(5, 5);
    }

    @Test
    void gridNuevaEstaVacia() {
        for (int f = 0; f < 5; f++) {
            for (int c = 0; c < 5; c++) {
                assertFalse(grid.obtenerEstado(f, c));
            }
        }
    }

    @Test
    void establecerYObtenerEstado() {
        grid.establecerEstado(2, 3, true);
        assertTrue(grid.obtenerEstado(2, 3));
    }

    @Test
    void alternarCeldaCambiaEstado() {
        assertFalse(grid.obtenerEstado(1, 1));
        grid.alternarCelda(1, 1);
        assertTrue(grid.obtenerEstado(1, 1));
        grid.alternarCelda(1, 1);
        assertFalse(grid.obtenerEstado(1, 1));
    }

    @Test
    void obtenerEstadoFueraLimitesDevuelveFalso() {
        assertFalse(grid.obtenerEstado(-1, 0));
        assertFalse(grid.obtenerEstado(0, -1));
        assertFalse(grid.obtenerEstado(5, 0));
        assertFalse(grid.obtenerEstado(0, 5));
    }

    @Test
    void establecerEstadoFueraLimitesNoFalla() {
        assertDoesNotThrow(() -> grid.establecerEstado(-1, 0, true));
        assertDoesNotThrow(() -> grid.establecerEstado(0, 99, true));
    }

    @Test
    void limpiarDejaGridVacio() {
        grid.establecerEstado(0, 0, true);
        grid.establecerEstado(2, 2, true);
        grid.limpiar();
        assertEquals(0, grid.contarPoblacion());
    }

    @Test
    void contarPoblacion() {
        grid.establecerEstado(0, 0, true);
        grid.establecerEstado(1, 1, true);
        grid.establecerEstado(2, 2, true);
        assertEquals(3, grid.contarPoblacion());
    }

    @Test
    void constructorCopiaCreaGridIndependiente() {
        grid.establecerEstado(0, 0, true);
        Grid copia = new Grid(grid);
        assertTrue(copia.obtenerEstado(0, 0));
        copia.establecerEstado(0, 0, false);
        assertTrue(grid.obtenerEstado(0, 0), "La copia no debe afectar al original");
    }
}
