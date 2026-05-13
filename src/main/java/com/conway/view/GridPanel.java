package com.conway.view;

import com.conway.model.Grid;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class GridPanel extends JPanel {

    private static final int TAMANIO_CELDA = 12;
    private static final Color COLOR_CELDA_VIVA = new Color(50, 200, 100);
    private static final Color COLOR_CELDA_MUERTA = new Color(20, 20, 30);
    private static final Color COLOR_LINEA_GRID = new Color(40, 40, 55);

    private Grid grid;
    private CeldaClickListener celdaClickListener;

    public GridPanel(Grid grid) {
        this.grid = grid;
        configurarMouse();
        setBackground(COLOR_CELDA_MUERTA);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        dibujarCeldas(g2d);
        dibujarLineasGrid(g2d);
    }

    private void dibujarCeldas(Graphics2D g2d) {
        for (int f = 0; f < grid.getFilas(); f++) {
            for (int c = 0; c < grid.getColumnas(); c++) {
                Color color = grid.obtenerEstado(f, c) ? COLOR_CELDA_VIVA : COLOR_CELDA_MUERTA;
                g2d.setColor(color);
                g2d.fillRect(c * TAMANIO_CELDA, f * TAMANIO_CELDA, TAMANIO_CELDA, TAMANIO_CELDA);
            }
        }
    }

    private void dibujarLineasGrid(Graphics2D g2d) {
        g2d.setColor(COLOR_LINEA_GRID);
        int ancho = grid.getColumnas() * TAMANIO_CELDA;
        int alto = grid.getFilas() * TAMANIO_CELDA;

        for (int f = 0; f <= grid.getFilas(); f++) {
            g2d.drawLine(0, f * TAMANIO_CELDA, ancho, f * TAMANIO_CELDA);
        }
        for (int c = 0; c <= grid.getColumnas(); c++) {
            g2d.drawLine(c * TAMANIO_CELDA, 0, c * TAMANIO_CELDA, alto);
        }
    }

    private void configurarMouse() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                notificarClick(e.getX(), e.getY());
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                notificarClick(e.getX(), e.getY());
            }
        });
    }

    private void notificarClick(int pixelX, int pixelY) {
        int columna = pixelX / TAMANIO_CELDA;
        int fila = pixelY / TAMANIO_CELDA;
        if (celdaClickListener != null) {
            celdaClickListener.onCeldaClick(fila, columna);
        }
    }

    public void actualizarGrid(Grid nuevoGrid) {
        this.grid = nuevoGrid;
        repaint();
    }

    public void setCeldaClickListener(CeldaClickListener listener) {
        this.celdaClickListener = listener;
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(grid.getColumnas() * TAMANIO_CELDA, grid.getFilas() * TAMANIO_CELDA);
    }

    public interface CeldaClickListener {
        void onCeldaClick(int fila, int columna);
    }
}
