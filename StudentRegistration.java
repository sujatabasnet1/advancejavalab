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
import java.util.ArrayList;
import javax.swing.*;

class Student {

    String name, address, contact, faculty, level, email;

    Student(String name, String address, String contact,
            String faculty, String level, String email) {

        this.name = name;
        this.address = address;
        this.contact = contact;
        this.faculty = faculty;
        this.level = level;
        this.email = email;
    }

    public String toString() {

        return "Name: " + name + "\n"
             + "Address: " + address + "\n"
             + "Contact: " + contact + "\n"
             + "Faculty: " + faculty + "\n"
             + "Level: " + level + "\n"
             + "Email: " + email + "\n"
             + "--------------------------\n";
    }
}

public class StudentRegistration implements ActionListener {

    JLabel lbltitle, lblname, lbladdress, lblcontact;
    JLabel lblfaculty, lbllevel, lblemail;

    JTextField txtname, txtaddress, txtcontact, txtemail;

    JComboBox<String> cmbfaculty, cmblevel;

    JButton btnsubmit;

    JFrame frame;
    JPanel panel;

    ArrayList<Student> students = new ArrayList<>();

    void display() {

        // Create Labels
        lbltitle = new JLabel("Student Registration Form");
        lblname = new JLabel("Name");
        lbladdress = new JLabel("Address");
        lblcontact = new JLabel("Contact");
        lblfaculty = new JLabel("Faculty");
        lbllevel = new JLabel("Level");
        lblemail = new JLabel("Email");

        // Create TextFields
        txtname = new JTextField();
        txtaddress = new JTextField();
        txtcontact = new JTextField();
        txtemail = new JTextField();

        // Create Faculty ComboBox
        String faculty[] = {
            "Science", "Management",
            "Humanities", "Education", "Law"
        };

        cmbfaculty = new JComboBox<>(faculty);

        // Create Level ComboBox
        String level[] = {
            "Bachelor", "Master",
            "Intermediate", "PhD"
        };

        cmblevel = new JComboBox<>(level);

        // Create Submit Button
        btnsubmit = new JButton("Submit");
        btnsubmit.addActionListener(this);

        // Set Bounds
        lbltitle.setBounds(100, 20, 250, 30);

        lblname.setBounds(50, 70, 100, 25);
        txtname.setBounds(160, 70, 140, 25);

        lbladdress.setBounds(50, 115, 100, 25);
        txtaddress.setBounds(160, 115, 140, 25);

        lblcontact.setBounds(50, 160, 100, 25);
        txtcontact.setBounds(160, 160, 140, 25);

        lblfaculty.setBounds(50, 205, 100, 25);
        cmbfaculty.setBounds(160, 205, 140, 25);

        lbllevel.setBounds(50, 250, 100, 25);
        cmblevel.setBounds(160, 250, 140, 25);

        lblemail.setBounds(50, 295, 100, 25);
        txtemail.setBounds(160, 295, 140, 25);

        btnsubmit.setBounds(160, 350, 100, 30);

        // Create Panel
        panel = new JPanel();
        panel.setLayout(null);

        // Add Components
        panel.add(lbltitle);
        panel.add(lblname);
        panel.add(txtname);
        panel.add(lbladdress);
        panel.add(txtaddress);
        panel.add(lblcontact);
        panel.add(txtcontact);
        panel.add(lblfaculty);
        panel.add(cmbfaculty);
        panel.add(lbllevel);
        panel.add(cmblevel);
        panel.add(lblemail);
        panel.add(txtemail);
        panel.add(btnsubmit);

        // Create Frame
        frame = new JFrame("Form1");
        frame.add(panel);

        frame.setSize(400, 450);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource().equals(btnsubmit)) {

            if (!txtname.getText().isEmpty()) {

                String name = txtname.getText();
                String address = txtaddress.getText();
                String contact = txtcontact.getText();
                String faculty = cmbfaculty.getSelectedItem().toString();
                String level = cmblevel.getSelectedItem().toString();
                String email = txtemail.getText();

                // Create Student Object
                Student s = new Student(
                    name, address, contact,
                    faculty, level, email
                );

                // Add Object to ArrayList
                students.add(s);

                JOptionPane.showMessageDialog(
                    frame, "Student Registered Successfully!"
                );

                // Clear TextFields
                txtname.setText("");
                txtaddress.setText("");
                txtcontact.setText("");
                txtemail.setText("");

                // Display after three students
                if (students.size() == 3) {

                    newDisplay();
                    btnsubmit.setEnabled(false);
                }

            } else {

                JOptionPane.showMessageDialog(
                    frame, "Name cannot be empty"
                );
            }
        }
    }

    void newDisplay() {

        JFrame displayFrame = new JFrame(
            "Registered Student Information"
        );

        JTextArea area = new JTextArea();
        area.setEditable(false);

        // Display Student Objects
        for (Student s : students) {
            area.append(s.toString());
        }

        JScrollPane scroll = new JScrollPane(area);

        displayFrame.add(scroll);

        displayFrame.setSize(450, 450);
        displayFrame.setLocationRelativeTo(null);
        displayFrame.setDefaultCloseOperation(
            JFrame.DISPOSE_ON_CLOSE
        );

        displayFrame.setVisible(true);
    }

    public static void main(String[] args) {

        StudentRegistration student = new StudentRegistration();
        student.display();
    }
}
