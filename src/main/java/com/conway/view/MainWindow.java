package com.conway.view;

import com.conway.model.Grid;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

    private final GridPanel gridPanel;
    private final ControlPanel controlPanel;

    public MainWindow(Grid grid) {
        super("Juego de la Vida - Conway");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(20, 20, 30));

        gridPanel = new GridPanel(grid);
        controlPanel = new ControlPanel();

        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(60, 60, 90)));
        scrollPane.getViewport().setBackground(new Color(20, 20, 30));

        add(scrollPane, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setResizable(true);
    }

    public GridPanel getGridPanel() {
        return gridPanel;
    }

    public ControlPanel getControlPanel() {
        return controlPanel;
    }
}
