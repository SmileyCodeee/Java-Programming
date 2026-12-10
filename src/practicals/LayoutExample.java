package practicals;

import javax.swing.*;
import java.awt.*;

public class LayoutExample extends JFrame {

    LayoutExample() {

        setTitle("Layout Managers Example");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();

        // 1. FlowLayout
        JPanel flow = new JPanel(new FlowLayout());
        flow.add(new JButton("One"));
        flow.add(new JButton("Two"));
        flow.add(new JButton("Three"));

        // 2. BorderLayout
        JPanel border = new JPanel(new BorderLayout());
        border.add(new JButton("North"), BorderLayout.NORTH);
        border.add(new JButton("South"), BorderLayout.SOUTH);
        border.add(new JButton("East"), BorderLayout.EAST);
        border.add(new JButton("West"), BorderLayout.WEST);
        border.add(new JButton("Center"), BorderLayout.CENTER);

        // 3. GridLayout
        JPanel grid = new JPanel(new GridLayout(2, 2, 5, 5));
        grid.add(new JButton("One"));
        grid.add(new JButton("Two"));
        grid.add(new JButton("Three"));
        grid.add(new JButton("Four"));

        // 4. CardLayout
        JPanel card = new JPanel(new CardLayout());
        card.add(new JLabel("First Card", JLabel.CENTER), "Card1");
        card.add(new JLabel("Second Card", JLabel.CENTER), "Card2");

        JButton next = new JButton("Next");
        next.addActionListener(e ->
            ((CardLayout) card.getLayout()).next(card));

        // 5. GridBagLayout
        JPanel gridbag = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gridbag.add(new JButton("Button 1"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gridbag.add(new JButton("Button 2"), gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gridbag.add(new JButton("Button 3"), gbc);

        // Adding Next button to CardLayout panel
        JPanel cardPanel = new JPanel(new BorderLayout());
        cardPanel.add(card, BorderLayout.CENTER);
        cardPanel.add(next, BorderLayout.SOUTH);

        // Adding tabs
        tabs.addTab("FlowLayout", flow);
        tabs.addTab("BorderLayout", border);
        tabs.addTab("GridLayout", grid);
        tabs.addTab("CardLayout", cardPanel);
        tabs.addTab("GridBagLayout", gridbag);

        add(tabs);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new LayoutExample();
    }
}