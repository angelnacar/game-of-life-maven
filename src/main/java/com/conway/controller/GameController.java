package com.conway.controller;

import com.conway.model.GameEngine;
import com.conway.model.Grid;
import com.conway.view.ControlPanel;
import com.conway.view.GridPanel;
import com.conway.view.MainWindow;

import javax.swing.*;

public class GameController {

    private static final int FILAS = 60;
    private static final int COLUMNAS = 80;

    private Grid grid;
    private int generacion;
    private boolean ejecutando;

    private final GameEngine motor;
    private final MainWindow ventana;
    private final GridPanel gridPanel;
    private final ControlPanel controlPanel;
    private Timer timer;

    public GameController() {
        motor = new GameEngine();
        grid = new Grid(FILAS, COLUMNAS);
        generacion = 0;
        ejecutando = false;

        ventana = new MainWindow(grid);
        gridPanel = ventana.getGridPanel();
        controlPanel = ventana.getControlPanel();

        configurarEventos();
        ventana.setVisible(true);
    }

    private void configurarEventos() {
        controlPanel.btnIniciar.addActionListener(e -> iniciarSimulacion());
        controlPanel.btnPausar.addActionListener(e -> pausarSimulacion());
        controlPanel.btnPaso.addActionListener(e -> avanzarPaso());
        controlPanel.btnLimpiar.addActionListener(e -> reiniciarSimulacion());

        controlPanel.sldVelocidad.addChangeListener(e -> {
            if (ejecutando) {
                timer.setDelay(controlPanel.getIntervaloMs());
            }
        });

        controlPanel.cmbPatrones.addActionListener(e -> {
            String seleccion = (String) controlPanel.cmbPatrones.getSelectedItem();
            if (seleccion != null && !seleccion.startsWith("--")) {
                cargarPatron(seleccion);
            }
        });

        gridPanel.setCeldaClickListener((fila, columna) -> {
            if (!ejecutando) {
                grid.alternarCelda(fila, columna);
                gridPanel.actualizarGrid(grid);
                actualizarContadores();
            }
        });
    }

    private void iniciarSimulacion() {
        if (ejecutando) return;
        ejecutando = true;
        controlPanel.setModoEjecutando(true);

        timer = new Timer(controlPanel.getIntervaloMs(), e -> avanzarPaso());
        timer.start();
    }

    private void pausarSimulacion() {
        if (!ejecutando) return;
        ejecutando = false;
        controlPanel.setModoEjecutando(false);
        if (timer != null) timer.stop();
    }

    private void avanzarPaso() {
        grid = motor.siguienteGeneracion(grid);
        generacion++;
        gridPanel.actualizarGrid(grid);
        actualizarContadores();
    }

    private void reiniciarSimulacion() {
        pausarSimulacion();
        grid = new Grid(FILAS, COLUMNAS);
        generacion = 0;
        gridPanel.actualizarGrid(grid);
        actualizarContadores();
        controlPanel.cmbPatrones.setSelectedIndex(0);
    }

    private void actualizarContadores() {
        controlPanel.actualizarContadores(generacion, grid.contarPoblacion());
    }

    private void cargarPatron(String nombre) {
        if (ejecutando) pausarSimulacion();
        grid.limpiar();
        generacion = 0;

        int centroF = FILAS / 2;
        int centroC = COLUMNAS / 2;

        switch (nombre) {
            case "Blinker" -> {
                grid.establecerEstado(centroF, centroC - 1, true);
                grid.establecerEstado(centroF, centroC, true);
                grid.establecerEstado(centroF, centroC + 1, true);
            }
            case "Block" -> {
                grid.establecerEstado(centroF, centroC, true);
                grid.establecerEstado(centroF, centroC + 1, true);
                grid.establecerEstado(centroF + 1, centroC, true);
                grid.establecerEstado(centroF + 1, centroC + 1, true);
            }
            case "Glider" -> {
                grid.establecerEstado(centroF - 1, centroC, true);
                grid.establecerEstado(centroF, centroC + 1, true);
                grid.establecerEstado(centroF + 1, centroC - 1, true);
                grid.establecerEstado(centroF + 1, centroC, true);
                grid.establecerEstado(centroF + 1, centroC + 1, true);
            }
            case "Toad" -> {
                grid.establecerEstado(centroF, centroC, true);
                grid.establecerEstado(centroF, centroC + 1, true);
                grid.establecerEstado(centroF, centroC + 2, true);
                grid.establecerEstado(centroF + 1, centroC - 1, true);
                grid.establecerEstado(centroF + 1, centroC, true);
                grid.establecerEstado(centroF + 1, centroC + 1, true);
            }
            case "Beacon" -> {
                grid.establecerEstado(centroF - 1, centroC - 1, true);
                grid.establecerEstado(centroF - 1, centroC, true);
                grid.establecerEstado(centroF, centroC - 1, true);
                grid.establecerEstado(centroF + 1, centroC + 2, true);
                grid.establecerEstado(centroF + 2, centroC + 1, true);
                grid.establecerEstado(centroF + 2, centroC + 2, true);
            }
            case "Pulsar" -> cargarPulsar(centroF, centroC);
        }

        gridPanel.actualizarGrid(grid);
        actualizarContadores();
    }

    private void cargarPulsar(int f, int c) {
        int[][] offsets = {
            {-6,-4},{-6,-3},{-6,-2},{-6,2},{-6,3},{-6,4},
            {-4,-6},{-3,-6},{-2,-6},{-4,6},{-3,6},{-2,6},
            {-4,-1},{-3,-1},{-2,-1},{-4,1},{-3,1},{-2,1},
            {-1,-4},{-1,-3},{-1,-2},{-1,2},{-1,3},{-1,4},
            {1,-4},{1,-3},{1,-2},{1,2},{1,3},{1,4},
            {2,-6},{3,-6},{4,-6},{2,6},{3,6},{4,6},
            {2,-1},{3,-1},{4,-1},{2,1},{3,1},{4,1},
            {6,-4},{6,-3},{6,-2},{6,2},{6,3},{6,4}
        };
        for (int[] o : offsets) {
            grid.establecerEstado(f + o[0], c + o[1], true);
        }
    }
}
