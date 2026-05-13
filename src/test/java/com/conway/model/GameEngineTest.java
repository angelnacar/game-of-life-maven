package com.conway.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameEngineTest {

    private GameEngine motor;

    @BeforeEach
    void setUp() {
        motor = new GameEngine();
    }

    // --- Pruebas de conteo de vecinos ---

    @Test
    void celdaCentralSinVecinosTieneContadorCero() {
        Grid grid = new Grid(5, 5);
        assertEquals(0, motor.contarVecinos(grid, 2, 2));
    }

    @Test
    void celdaCentralConTodosLosVecinosVivos() {
        Grid grid = new Grid(5, 5);
        for (int f = 1; f <= 3; f++) {
            for (int c = 1; c <= 3; c++) {
                grid.establecerEstado(f, c, true);
            }
        }
        // La celda central (2,2) está viva, pero contarVecinos excluye la propia celda
        assertEquals(8, motor.contarVecinos(grid, 2, 2));
    }

    @Test
    void bordeDelTableroNoProducePunteroNulo() {
        Grid grid = new Grid(5, 5);
        grid.establecerEstado(0, 1, true);
        assertDoesNotThrow(() -> motor.contarVecinos(grid, 0, 0));
    }

    // --- Pruebas de reglas de Conway ---

    @Test
    void celulaMuertaCon3VecinosNace() {
        // Grid con 3 celdas vivas alrededor de (1,1) que está muerta
        Grid grid = new Grid(5, 5);
        grid.establecerEstado(0, 0, true);
        grid.establecerEstado(0, 1, true);
        grid.establecerEstado(0, 2, true);

        Grid siguiente = motor.siguienteGeneracion(grid);
        assertTrue(siguiente.obtenerEstado(1, 1), "Una célula muerta con 3 vecinos debe nacer");
    }

    @Test
    void celulaVivaCon2VecinosSobrevive() {
        Grid grid = new Grid(5, 5);
        grid.establecerEstado(2, 1, true);
        grid.establecerEstado(2, 2, true);
        grid.establecerEstado(2, 3, true);

        Grid siguiente = motor.siguienteGeneracion(grid);
        assertTrue(siguiente.obtenerEstado(2, 2), "Una célula viva con 2 vecinos debe sobrevivir");
    }

    @Test
    void celulaVivaCon3VecinosSobrevive() {
        Grid grid = new Grid(5, 5);
        grid.establecerEstado(1, 1, true);
        grid.establecerEstado(1, 2, true);
        grid.establecerEstado(2, 1, true);
        grid.establecerEstado(2, 2, true);

        Grid siguiente = motor.siguienteGeneracion(grid);
        assertTrue(siguiente.obtenerEstado(1, 1));
        assertTrue(siguiente.obtenerEstado(1, 2));
        assertTrue(siguiente.obtenerEstado(2, 1));
        assertTrue(siguiente.obtenerEstado(2, 2));
    }

    @Test
    void celulaVivaCon1VecinoMuere() {
        Grid grid = new Grid(5, 5);
        grid.establecerEstado(2, 2, true);
        grid.establecerEstado(2, 3, true);

        Grid siguiente = motor.siguienteGeneracion(grid);
        assertFalse(siguiente.obtenerEstado(2, 2), "Una célula con solo 1 vecino debe morir por aislamiento");
    }

    @Test
    void celulaVivaCon4VecinosMuere() {
        Grid grid = new Grid(5, 5);
        grid.establecerEstado(2, 2, true); // objetivo
        grid.establecerEstado(1, 1, true);
        grid.establecerEstado(1, 2, true);
        grid.establecerEstado(2, 1, true);
        grid.establecerEstado(3, 2, true);

        Grid siguiente = motor.siguienteGeneracion(grid);
        assertFalse(siguiente.obtenerEstado(2, 2), "Una célula con 4+ vecinos debe morir por superpoblación");
    }

    // --- Patrones clásicos ---

    @Test
    void blinkerEsOsciladorDePeriodo2() {
        // Blinker horizontal: fila 2, columnas 1-2-3
        Grid grid = new Grid(5, 5);
        grid.establecerEstado(2, 1, true);
        grid.establecerEstado(2, 2, true);
        grid.establecerEstado(2, 3, true);

        Grid gen1 = motor.siguienteGeneracion(grid);

        // Después de 1 generación debe ser vertical: columna 2, filas 1-2-3
        assertTrue(gen1.obtenerEstado(1, 2));
        assertTrue(gen1.obtenerEstado(2, 2));
        assertTrue(gen1.obtenerEstado(3, 2));
        assertFalse(gen1.obtenerEstado(2, 1));
        assertFalse(gen1.obtenerEstado(2, 3));

        Grid gen2 = motor.siguienteGeneracion(gen1);

        // En la generación 2 vuelve a ser horizontal
        assertTrue(gen2.obtenerEstado(2, 1));
        assertTrue(gen2.obtenerEstado(2, 2));
        assertTrue(gen2.obtenerEstado(2, 3));
    }

    @Test
    void blockEsUnEstillLife() {
        // El bloque 2x2 no cambia nunca
        Grid grid = new Grid(6, 6);
        grid.establecerEstado(1, 1, true);
        grid.establecerEstado(1, 2, true);
        grid.establecerEstado(2, 1, true);
        grid.establecerEstado(2, 2, true);

        Grid siguiente = motor.siguienteGeneracion(grid);

        assertTrue(siguiente.obtenerEstado(1, 1));
        assertTrue(siguiente.obtenerEstado(1, 2));
        assertTrue(siguiente.obtenerEstado(2, 1));
        assertTrue(siguiente.obtenerEstado(2, 2));
        assertEquals(4, siguiente.contarPoblacion());
    }

    @Test
    void gridVacioPermaneceVacio() {
        Grid grid = new Grid(10, 10);
        Grid siguiente = motor.siguienteGeneracion(grid);
        assertEquals(0, siguiente.contarPoblacion());
    }

    @Test
    void siguienteGeneracionNoModificaGridActual() {
        Grid grid = new Grid(5, 5);
        grid.establecerEstado(2, 2, true);
        int poblacionAntes = grid.contarPoblacion();

        motor.siguienteGeneracion(grid);

        assertEquals(poblacionAntes, grid.contarPoblacion(), "siguienteGeneracion no debe modificar el grid original");
    }
}
