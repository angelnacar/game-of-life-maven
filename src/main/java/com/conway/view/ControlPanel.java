package com.conway.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ControlPanel extends JPanel {

    private static final int VELOCIDAD_MIN_MS = 50;
    private static final int VELOCIDAD_MAX_MS = 1000;
    private static final int VELOCIDAD_INICIAL_MS = 200;

    public final JButton btnIniciar;
    public final JButton btnPausar;
    public final JButton btnPaso;
    public final JButton btnLimpiar;
    public final JSlider sldVelocidad;
    public final JLabel lblGeneracion;
    public final JLabel lblPoblacion;
    public final JComboBox<String> cmbPatrones;

    public ControlPanel() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 8));
        setBorder(new EmptyBorder(6, 10, 6, 10));
        setBackground(new Color(30, 30, 45));

        btnIniciar = crearBoton("▶ Iniciar", new Color(50, 180, 80));
        btnPausar = crearBoton("⏸ Pausar", new Color(200, 150, 30));
        btnPaso = crearBoton("⏭ Paso", new Color(60, 120, 200));
        btnLimpiar = crearBoton("✕ Limpiar", new Color(180, 60, 60));

        btnPausar.setEnabled(false);

        sldVelocidad = new JSlider(JSlider.HORIZONTAL, VELOCIDAD_MIN_MS, VELOCIDAD_MAX_MS, VELOCIDAD_INICIAL_MS);
        sldVelocidad.setInverted(true);
        sldVelocidad.setPreferredSize(new Dimension(140, 30));
        sldVelocidad.setBackground(new Color(30, 30, 45));
        sldVelocidad.setForeground(Color.LIGHT_GRAY);
        sldVelocidad.setToolTipText("Velocidad de simulación");

        cmbPatrones = new JComboBox<>(new String[]{
            "-- Patrón --", "Blinker", "Block", "Glider", "Toad", "Beacon", "Pulsar"
        });
        cmbPatrones.setBackground(new Color(45, 45, 65));
        cmbPatrones.setForeground(Color.LIGHT_GRAY);
        cmbPatrones.setPreferredSize(new Dimension(120, 28));

        lblGeneracion = crearEtiqueta("Generación: 0");
        lblPoblacion = crearEtiqueta("Población: 0");

        add(btnIniciar);
        add(btnPausar);
        add(btnPaso);
        add(btnLimpiar);
        add(new JSeparator(JSeparator.VERTICAL));
        add(crearEtiqueta("Velocidad:"));
        add(sldVelocidad);
        add(new JSeparator(JSeparator.VERTICAL));
        add(cmbPatrones);
        add(new JSeparator(JSeparator.VERTICAL));
        add(lblGeneracion);
        add(lblPoblacion);
    }

    private JButton crearBoton(String texto, Color colorFondo) {
        JButton boton = new JButton(texto);
        boton.setBackground(colorFondo);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setFont(new Font("SansSerif", Font.BOLD, 12));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return boton;
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel label = new JLabel(texto);
        label.setForeground(Color.LIGHT_GRAY);
        label.setFont(new Font("SansSerif", Font.PLAIN, 12));
        return label;
    }

    public void actualizarContadores(int generacion, int poblacion) {
        lblGeneracion.setText("Generación: " + generacion);
        lblPoblacion.setText("Población: " + poblacion);
    }

    public void setModoEjecutando(boolean ejecutando) {
        btnIniciar.setEnabled(!ejecutando);
        btnPausar.setEnabled(ejecutando);
        btnPaso.setEnabled(!ejecutando);
    }

    public int getIntervaloMs() {
        return sldVelocidad.getValue();
    }
}
