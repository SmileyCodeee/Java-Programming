package practicals;
import javax.swing.*;
import java.awt.event.*;

public class MyFrame extends JFrame implements ActionListener {

    JTextField textField;
    JButton button;
    JLabel label;

    MyFrame() {
        // Creating GUI components
        label = new JLabel("Enter your name:");
        textField = new JTextField(15);
        button = new JButton("Submit");

        // Setting layout
        setLayout(new java.awt.FlowLayout());

        // Adding components to JFrame
        add(label);
        add(textField);
        add(button);

        // Registering event listener
        button.addActionListener(this);

        // JFrame settings
        setTitle("Event Handling Example");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // Event handling method
    public void actionPerformed(ActionEvent e) {
        String name = textField.getText();
        JOptionPane.showMessageDialog(this, "Welcome " + name);
    }

    public static void main(String[] args) {
        new MyFrame();
    }
}
