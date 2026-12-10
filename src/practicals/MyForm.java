package practicals;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MyForm extends JFrame implements ActionListener {

    JLabel l1, l2, l3;
    JTextField t1;
    JPasswordField p1;
    JTextArea a1;
    JButton b1;

    MyForm() {

    // Creating labels
    l1 = new JLabel("Name:");
    l2 = new JLabel("Password:");
    l3 = new JLabel("Description:");

    // Creating text components
    t1 = new JTextField(15);
    p1 = new JPasswordField(15);
    a1 = new JTextArea(5, 15);

    // Creating button
    b1 = new JButton("Submit");

    // Setting layout
    setLayout(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();

    gbc.insets = new Insets(5, 5, 5, 5);
    gbc.anchor = GridBagConstraints.WEST;

    // Row 1 - Name
    gbc.gridx = 0;
    gbc.gridy = 0;
    add(l1, gbc);

    gbc.gridx = 1;
    add(t1, gbc);

    // Row 2 - Password
    gbc.gridx = 0;
    gbc.gridy = 1;
    add(l2, gbc);

    gbc.gridx = 1;
    add(p1, gbc);

    // Row 3 - Description
    gbc.gridx = 0;
    gbc.gridy = 2;
    add(l3, gbc);

    gbc.gridx = 1;
    add(a1, gbc);

    // Row 4 - Submit Button
    gbc.gridx = 1;
    gbc.gridy = 3;
    add(b1, gbc);

    // Event handling
    b1.addActionListener(this);

    // JFrame settings
    setTitle("User Information Form");
    setSize(400, 350);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setVisible(true);
}

    // Event handling
    public void actionPerformed(ActionEvent e) {

        String name = t1.getText();
        String password = new String(p1.getPassword());
        String description = a1.getText();

        JOptionPane.showMessageDialog(this,
            "Name: " + name +
            "\nPassword: " + password +
            "\nDescription: " + description);
    }

    public static void main(String[] args) {
        new MyForm();
    }
}

