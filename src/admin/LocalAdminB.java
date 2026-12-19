package admin;

import javax.swing.*;
import java.awt.*;

public class LocalAdminB extends JFrame {

    public LocalAdminB() {
        setTitle("Local Admin B Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH); 

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(220, 220, 220));

        JPanel formPanel = new JPanel(null);
        formPanel.setPreferredSize(new Dimension(450, 420));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        JLabel titleLabel = new JLabel("Local Admin B Dashboard", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(0, 51, 102));
        titleLabel.setBounds(50, 20, 350, 25);
        formPanel.add(titleLabel);

        JButton btnViewClients = new JButton("View Clients");
        styleButton(btnViewClients);
        btnViewClients.setBounds(60, 65, 330, 38);
        formPanel.add(btnViewClients);

        btnViewClients.addActionListener(e -> {
            new branchB_client().setVisible(true);
            this.dispose();
        });

        JButton btnViewTransactions = new JButton("View Transactions");
        styleButton(btnViewTransactions);
        btnViewTransactions.setBounds(60, 115, 330, 38);
        formPanel.add(btnViewTransactions);
        
        btnViewTransactions.addActionListener(e -> {
            new branchB_transfer().setVisible(true);
            this.dispose();
        });

        // 3. View Reports
        JButton btnViewReports = new JButton("Manage Reports");
        styleButton(btnViewReports);
        btnViewReports.setBounds(60, 165, 330, 38);
        formPanel.add(btnViewReports);
        
        btnViewReports.addActionListener(e -> {
            new branchB_report().setVisible(true);
            this.dispose();
        });

        JButton btnViewStaff = new JButton("Manage Staff");
        styleButton(btnViewStaff);
        btnViewStaff.setBounds(60, 215, 330, 38);
        formPanel.add(btnViewStaff);
        
        btnViewStaff.addActionListener(e -> {
            new branchB_staff().setVisible(true);
            this.dispose();
        });

        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 13));
        logoutButton.setBackground(new Color(220, 53, 69));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutButton.setBounds(60, 265, 330, 38);
        formPanel.add(logoutButton);

        logoutButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new Login().setVisible(true);
            }
        });

        mainPanel.add(formPanel);
        add(mainPanel);
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(new Color(0, 102, 204));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LocalAdminB().setVisible(true));
    }
}