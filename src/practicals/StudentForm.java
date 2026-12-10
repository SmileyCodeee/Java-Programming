package practicals;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentForm extends JFrame implements ActionListener {

    JCheckBox c1, c2, c3;
    JRadioButton r1, r2;
    JComboBox<String> cb;
    JButton b1;

    StudentForm() {

        // Creating checkboxes
        c1 = new JCheckBox("Java");
        c2 = new JCheckBox("Python");
        c3 = new JCheckBox("C++");

        // Creating radio buttons
        r1 = new JRadioButton("Male");
        r2 = new JRadioButton("Female");

        // Grouping radio buttons
        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);

        // Creating JComboBox
        String courses[] = {"BCA", "BBA", "BSc", "BA"};
        cb = new JComboBox<>(courses);

        // Creating button
        b1 = new JButton("Submit");

        // Setting layout
        setLayout(new FlowLayout());

        // Adding components
        add(new JLabel("Select Languages:"));
        add(c1);
        add(c2);
        add(c3);

        add(new JLabel("Select Gender:"));
        add(r1);
        add(r2);

        add(new JLabel("Select Course:"));
        add(cb);

        add(b1);

        // Event handling
        b1.addActionListener(this);

        // JFrame settings
        setTitle("Student Registration Form");
        setSize(350, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String languages = "";

        if (c1.isSelected())
            languages += "Java ";

        if (c2.isSelected())
            languages += "Python ";

        if (c3.isSelected())
            languages += "C++ ";

        String gender = "";

        if (r1.isSelected())
            gender = "Male";
        else if (r2.isSelected())
            gender = "Female";

        String course = (String) cb.getSelectedItem();

        JOptionPane.showMessageDialog(this,
            "Languages: " + languages +
            "\nGender: " + gender +
            "\nCourse: " + course);
    }

    public static void main(String[] args) {
        new StudentForm();
    }
}
