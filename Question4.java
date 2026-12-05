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

public class Question4 extends JFrame {

    JLabel img1, img2, img3;

    Question4() {

        setTitle("Display Three Images");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new FlowLayout());

        ImageIcon image1 = new ImageIcon(
            getClass().getResource("/image1.jpg")
        );

        ImageIcon image2 = new ImageIcon(
            getClass().getResource("/image2.jpg")
        );

        ImageIcon image3 = new ImageIcon(
            getClass().getResource("/image3.jpg")
        );

        Image img = image3.getImage();

        Image newImg = img.getScaledInstance(
            150, 150, Image.SCALE_SMOOTH
        );

        img1 = new JLabel(image1);
        img2 = new JLabel(image2);
        img3 = new JLabel(new ImageIcon(newImg));

        add(img1);
        add(img2);
        add(img3);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Question4();
    }
}
