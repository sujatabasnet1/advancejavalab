/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class RegistrationForm implements ActionListener {

    JLabel lblname, lblpassword, lblcountry;
    JLabel lblgender, lbllevel, lblpackage;

    JTextField txtname;
    JPasswordField txtpassword;

    JComboBox<String> cmbcountry;

    JCheckBox chkMale, chkFemale;

    JList<String> lstlevel;

    JRadioButton rStandard, rPremium;

    JButton btnsubmit;

    JFrame frame;
    JPanel panel;

    void display() {

        // Create Labels
        lblname = new JLabel("Name:");
        lblpassword = new JLabel("Password:");
        lblcountry = new JLabel("Select Country:");
        lblgender = new JLabel("Gender:");
        lbllevel = new JLabel("Select Level:");
        lblpackage = new JLabel("Select Package:");

        // Create Text Fields
        txtname = new JTextField();
        txtpassword = new JPasswordField();

        // Create Country ComboBox
        String country[] = {
            "Nepal", "India", "China", "USA", "Japan"
        };

        cmbcountry = new JComboBox<>(country);

        // Create Gender CheckBoxes
        chkMale = new JCheckBox("Male");
        chkFemale = new JCheckBox("Female");

        // Create Level List
        String levels[] = {
            "Schooling",
            "Intermediate",
            "Bachelors",
            "Masters"
        };

        lstlevel = new JList<>(levels);
        lstlevel.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scroll = new JScrollPane(lstlevel);

        // Create Package RadioButtons
        rStandard = new JRadioButton("Standard");
        rPremium = new JRadioButton("Premium");

        ButtonGroup group = new ButtonGroup();
        group.add(rStandard);
        group.add(rPremium);

        // Create Submit Button
        btnsubmit = new JButton("Submit");
        btnsubmit.addActionListener(this);

        // Set Bounds
        lblname.setBounds(30, 20, 120, 25);
        txtname.setBounds(170, 20, 150, 25);

        lblpassword.setBounds(30, 60, 120, 25);
        txtpassword.setBounds(170, 60, 150, 25);

        lblcountry.setBounds(30, 100, 120, 25);
        cmbcountry.setBounds(170, 100, 150, 25);

        lblgender.setBounds(30, 140, 120, 25);
        chkMale.setBounds(170, 140, 70, 25);
        chkFemale.setBounds(250, 140, 90, 25);

        lbllevel.setBounds(30, 180, 120, 25);
        scroll.setBounds(170, 180, 150, 90);

        lblpackage.setBounds(30, 290, 120, 25);
        rStandard.setBounds(170, 290, 100, 25);
        rPremium.setBounds(270, 290, 100, 25);

        btnsubmit.setBounds(150, 350, 100, 30);

        // Create Panel
        panel = new JPanel();
        panel.setLayout(null);

        // Add Components to Panel
        panel.add(lblname);
        panel.add(txtname);

        panel.add(lblpassword);
        panel.add(txtpassword);

        panel.add(lblcountry);
        panel.add(cmbcountry);

        panel.add(lblgender);
        panel.add(chkMale);
        panel.add(chkFemale);

        panel.add(lbllevel);
        panel.add(scroll);

        panel.add(lblpackage);
        panel.add(rStandard);
        panel.add(rPremium);

        panel.add(btnsubmit);

        // Create Frame
        frame = new JFrame("Register Form...");
        frame.add(panel);

        frame.setSize(430, 450);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource().equals(btnsubmit)) {

            if (!txtname.getText().isEmpty()) {

                String name = txtname.getText();

                String password = new String(
                    txtpassword.getPassword()
                );

                String country = cmbcountry.getSelectedItem().toString();

                String gender = "";

                if (chkMale.isSelected()) {
                    gender += "Male ";
                }

                if (chkFemale.isSelected()) {
                    gender += "Female";
                }

                String level = lstlevel.getSelectedValue();

                String pack = "";

                if (rStandard.isSelected()) {
                    pack = "Standard";
                }

                if (rPremium.isSelected()) {
                    pack = "Premium";
                }

                JOptionPane.showMessageDialog(
                    frame, "Successfully Registered"
                );

                newDisplay(name, password, country,
                           gender, level, pack);

            } else {

                JOptionPane.showMessageDialog(
                    frame, "Name cannot be empty"
                );
            }
        }
    }

    void newDisplay(String name, String password,
                    String country, String gender,
                    String level, String pack) {

        // Create New Frame
        JFrame displayFrame = new JFrame(
            "Registered Information"
        );

        JPanel displayPanel = new JPanel();
        displayPanel.setLayout(null);

        // Create Labels
        JLabel nameLabel = new JLabel("Name: " + name);

        JLabel passwordLabel = new JLabel(
            "Password: " + "*".repeat(password.length())
        );

        JLabel countryLabel = new JLabel(
            "Country: " + country
        );

        JLabel genderLabel = new JLabel(
            "Gender: " + gender
        );

        JLabel levelLabel = new JLabel(
            "Level: " + level
        );

        JLabel packageLabel = new JLabel(
            "Package: " + pack
        );

        // Set Bounds
        nameLabel.setBounds(20, 20, 300, 25);
        passwordLabel.setBounds(20, 55, 300, 25);
        countryLabel.setBounds(20, 90, 300, 25);
        genderLabel.setBounds(20, 125, 300, 25);
        levelLabel.setBounds(20, 160, 300, 25);
        packageLabel.setBounds(20, 195, 300, 25);

        // Add Labels
        displayPanel.add(nameLabel);
        displayPanel.add(passwordLabel);
        displayPanel.add(countryLabel);
        displayPanel.add(genderLabel);
        displayPanel.add(levelLabel);
        displayPanel.add(packageLabel);

        // Add Panel to Frame
        displayFrame.add(displayPanel);

        displayFrame.setSize(350, 300);
        displayFrame.setLocationRelativeTo(null);
        displayFrame.setDefaultCloseOperation(
            JFrame.DISPOSE_ON_CLOSE
        );

        displayFrame.setVisible(true);
    }

    public static void main(String[] args) {

        RegistrationForm info = new RegistrationForm();
        info.display();
    }
}

