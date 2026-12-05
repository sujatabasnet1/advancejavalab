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

public class Question3 extends JFrame {

    Question3() {

        setTitle("Different Font Styles");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new TextPanel());

        setVisible(true);
    }

    class TextPanel extends JPanel {

        public void paintComponent(Graphics g) {
            super.paintComponent(g);

            // Normal Text
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.PLAIN, 25));
            g.drawString("Normal Text", 50, 70);

            // Bold Text
            g.setColor(Color.BLUE);
            g.setFont(new Font("Arial", Font.BOLD, 25));
            g.drawString("Bold Text", 50, 130);

            // Italic Text
            g.setColor(Color.GREEN);
            g.setFont(new Font("Serif", Font.ITALIC, 25));
            g.drawString("Italic Text", 50, 190);

            // Bold and Italic Text
            g.setColor(Color.MAGENTA);
            g.setFont(new Font("Monospaced",
                Font.BOLD | Font.ITALIC, 25));
            g.drawString("Bold Italic Text", 50, 250);
        }
    }

    public static void main(String[] args) {
        new Question3();
    }
}
