/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */

import javax.swing.*;
import java.awt.*;

public class Question1 extends JFrame {

    JButton button;
    JPanel panel;

    Question1() {

        setTitle("Color Chooser");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        panel = new JPanel();

        button = new JButton("Choose Color");

        button.addActionListener(e -> {
            Color color = JColorChooser.showDialog(
                this, "Choose Color", Color.WHITE
            );

            if (color != null) {
                panel.setBackground(color);
            }
        });

        panel.add(button);
        add(panel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Question1();
    }
}

