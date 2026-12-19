package admin;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.sql.*;

public class Login extends JFrame {

    static final String DB_URL = "jdbc:mysql://localhost:3306/bank_management";
    static final String DB_USER = "root";
    static final String DB_PASSWORD = "root";

    public Login() {
        setTitle("Banking Management Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(220, 220, 220));

        JPanel formPanel = new JPanel(null);
        formPanel.setPreferredSize(new Dimension(450, 450));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        JLabel titleLabel = new JLabel("Login", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(0, 51, 102));
        titleLabel.setBounds(75, 20, 300, 25);
        formPanel.add(titleLabel);

        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Arial", Font.BOLD, 13));
        userLabel.setBounds(60, 65, 300, 20);
        formPanel.add(userLabel);

        JTextField userText = new JTextField("Enter Username");
        userText.setBounds(60, 90, 320, 35);
        userText.setFont(new Font("Arial", Font.PLAIN, 13));
        userText.setForeground(Color.GRAY);
        formPanel.add(userText);

        userText.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (userText.getText().equals("Enter Username")) {
                    userText.setText("");
                    userText.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (userText.getText().isEmpty()) {
                    userText.setText("Enter Username");
                    userText.setForeground(Color.GRAY);
                }
            }
        });

        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Arial", Font.BOLD, 13));
        passLabel.setBounds(60, 135, 300, 20);
        formPanel.add(passLabel);

        JPasswordField passText = new JPasswordField("Enter Password");
        passText.setBounds(60, 160, 320, 35);
        passText.setFont(new Font("Arial", Font.PLAIN, 13));
        passText.setForeground(Color.GRAY);
        passText.setEchoChar((char) 0);
        formPanel.add(passText);

        passText.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                String pass = new String(passText.getPassword());
                if (pass.equals("Enter Password")) {
                    passText.setText("");
                    passText.setForeground(Color.BLACK);
                    passText.setEchoChar('•');
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                String pass = new String(passText.getPassword());
                if (pass.isEmpty()) {
                    passText.setText("Enter Password");
                    passText.setForeground(Color.GRAY);
                    passText.setEchoChar((char) 0);
                }
            }
        });

        JLabel roleLabel = new JLabel("Login As");
        roleLabel.setFont(new Font("Arial", Font.BOLD, 13));
        roleLabel.setBounds(60, 205, 300, 20);
        formPanel.add(roleLabel);

        String[] roles = {"-- Select Role --", "Global Admin", "Local Admin-A", "Local Admin-B", "Staff"};
        JComboBox<String> roleComboBox = new JComboBox<>(roles);
        roleComboBox.setBounds(60, 230, 320, 35);
        roleComboBox.setFont(new Font("Arial", Font.PLAIN, 13));
        roleComboBox.setBackground(Color.WHITE);
        formPanel.add(roleComboBox);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(60, 285, 320, 40);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setBackground(new Color(0, 102, 204));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        formPanel.add(loginButton);

        loginButton.addActionListener(e -> {
            String username = userText.getText().trim();
            String password = new String(passText.getPassword());
            String selectedRole = (String) roleComboBox.getSelectedItem();

            if (username.isEmpty() || username.equals("Enter Username") || 
                password.isEmpty() || password.equals("Enter Password")) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (selectedRole.equals("-- Select Role --")) {
                JOptionPane.showMessageDialog(this, "Please select a valid role!", "Warning", JOptionPane.WARNING_MESSAGE);
            } else {
                if (selectedRole.equals("Global Admin")) {
                    if (username.equals("Global Admin") && password.equals("globaladmin1@")) {
                        JOptionPane.showMessageDialog(this, "Login Successful as Global Admin!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        new GlobalAdmin().setVisible(true); 
                        this.dispose(); 
                    } else {
                        JOptionPane.showMessageDialog(this, "Invalid Username or Password for Global Admin!", "Access Denied", JOptionPane.ERROR_MESSAGE);
                    }
                } else if (selectedRole.equals("Local Admin-A")) {
                    String query = "SELECT * FROM local_admin WHERE username = ? AND password = ? AND (admin_name = 'Local Admin A' OR branch_id = 1)";

                    try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                         PreparedStatement pstmt = conn.prepareStatement(query)) {

                        pstmt.setString(1, username);
                        pstmt.setString(2, password);

                        try (ResultSet rs = pstmt.executeQuery()) {
                            if (rs.next()) {
                                JOptionPane.showMessageDialog(this, "Login Successful as Local Admin A!", "Success", JOptionPane.INFORMATION_MESSAGE);
                                this.dispose();
                                new LocalAdminA().setVisible(true);
                            } else {
                                JOptionPane.showMessageDialog(this, "Invalid credentials for Local Admin A or wrong role selected!", "Access Denied", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(this, "Database Error:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }

                } else if (selectedRole.equals("Local Admin-B")) {
                    String query = "SELECT * FROM local_admin WHERE username = ? AND password = ? AND (admin_name = 'Local Admin B' OR branch_id = 2)";

                    try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                         PreparedStatement pstmt = conn.prepareStatement(query)) {

                        pstmt.setString(1, username);
                        pstmt.setString(2, password);

                        try (ResultSet rs = pstmt.executeQuery()) {
                            if (rs.next()) {
                                JOptionPane.showMessageDialog(this, "Login Successful as Local Admin B!", "Success", JOptionPane.INFORMATION_MESSAGE);
                                this.dispose();
                                new LocalAdminB().setVisible(true);
                            } else {
                                JOptionPane.showMessageDialog(this, "Invalid credentials for Local Admin B or wrong role selected!", "Access Denied", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(this, "Database Error:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else if (selectedRole.equals("Staff")) {

                	String query = "SELECT staff_id, branch_id FROM staff WHERE username = ? AND password = ?";

                    try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                         PreparedStatement pstmt = conn.prepareStatement(query)) {

                        pstmt.setString(1, username);
                        pstmt.setString(2, password);

                        try (ResultSet rs = pstmt.executeQuery()) {
                            if (rs.next()) {
                                int staffId = rs.getInt("staff_id");
                                int branchId = rs.getInt("branch_id"); 

                                JOptionPane.showMessageDialog(this, "Login Successful as Staff! Staff ID: " + staffId + " (Branch ID: " + branchId + ")", "Success", JOptionPane.INFORMATION_MESSAGE);
                                this.dispose();
                                
                                new Staff_dashboard(staffId, branchId).setVisible(true);
                            } else {
                                JOptionPane.showMessageDialog(this, "Invalid Username or Password for Staff!", "Access Denied", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(this, "Database Error:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        mainPanel.add(formPanel);
        add(mainPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}