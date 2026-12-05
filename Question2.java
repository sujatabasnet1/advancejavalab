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

public class Question2 extends JFrame {

    Question2() {

        setTitle("Drawing Shapes");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new DrawPanel());

        setVisible(true);
    }

    class DrawPanel extends JPanel {

        public void paintComponent(Graphics g) {
            super.paintComponent(g);

            // Draw Line
            g.setColor(Color.RED);
            g.drawLine(50, 50, 300, 50);

            // Draw Rectangle
            g.setColor(Color.BLUE);
            g.drawRect(50, 100, 150, 80);

            // Draw Oval
            g.setColor(Color.GREEN);
            g.drawOval(250, 100, 150, 80);

            // Draw Circle
            g.setColor(Color.ORANGE);
            g.drawOval(450, 100, 100, 100);
        }
    }

    public static void main(String[] args) {
        new Question2();
    }
}
