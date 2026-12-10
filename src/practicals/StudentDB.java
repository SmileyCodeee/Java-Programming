package practicals;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentDB extends JFrame implements ActionListener {

    JLabel l1, l2;
    JTextField t1, t2;
    JButton b1;

    StudentDB() {

        // Creating GUI components
        l1 = new JLabel("Student Name:");
        l2 = new JLabel("Email:");

        t1 = new JTextField(15);
        t2 = new JTextField(15);

        b1 = new JButton("Submit");

        // Setting layout
        setLayout(new FlowLayout());

        // Adding components
        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(b1);

        // Event handling
        b1.addActionListener(this);

        // JFrame settings
        setTitle("Student Registration");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // Database connectivity and event handling
    public void actionPerformed(ActionEvent e) {

        try {

            // Establishing database connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb",
                "root",
                "password"
            );

            // SQL query
            String sql = "INSERT INTO students(name, email) VALUES (?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, t1.getText());
            ps.setString(2, t2.getText());

            // Executing query
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                "Record Inserted Successfully!");

            // Closing connection
            ps.close();
            con.close();

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(this,
                "Database Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new StudentDB();
    }
}
