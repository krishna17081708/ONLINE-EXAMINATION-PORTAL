package OnlineExamSwing.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

// ADD THIS LINE TO FIX THE ERROR
import OnlineExamSwing.dao.DatabaseConnection; 

public class LoginFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passField;
    private JButton loginButton;

    public LoginFrame() {
        setTitle("Online Examination Portal - Login");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1, 10, 10));

        // UI Components
        JPanel userPanel = new JPanel();
        userPanel.add(new JLabel("Username:"));
        userField = new JTextField(15);
        userPanel.add(userField);

        JPanel passPanel = new JPanel();
        passPanel.add(new JLabel("Password:"));
        passField = new JPasswordField(15);
        passPanel.add(passField);

        loginButton = new JButton("Login");
        
        // Add components to Frame
        add(new JLabel("Welcome to Smart CBT Platform", SwingConstants.CENTER));
        add(userPanel);
        add(passPanel);
        
        JPanel btnPanel = new JPanel();
        btnPanel.add(loginButton);
        add(btnPanel);

        // Login Action
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                authenticateUser();
            }
        });
    }

    private void authenticateUser() {
        String username = userField.getText();
        String password = new String(passField.getPassword());

        try (Connection conn = DatabaseConnection.getConnection()) {
            if (conn == null) {
                JOptionPane.showMessageDialog(this, "Database Connection Failed!");
                return;
            }

            String query = "SELECT role FROM users WHERE username = ? AND password = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                String role = rs.getString("role");
                JOptionPane.showMessageDialog(this, "Login Successful! Role: " + role);
                this.dispose(); // Close login window

                if (role.equals("ADMIN")) {
                    new AdminDashboard().setVisible(true);
                } else {
                    new StudentDashboard().setVisible(true);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password.");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}