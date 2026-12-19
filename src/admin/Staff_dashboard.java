package admin;

import javax.swing.*;
import java.awt.*;

public class Staff_dashboard extends JFrame {

    private int currentStaffId;
    private int staffBranchId;
    private String staffBranchName;

    public Staff_dashboard() {
        this(1, 1);
    }

    public Staff_dashboard(int staffId, int branchId) {
        this.currentStaffId = staffId;
        this.staffBranchId = branchId;

        if (this.staffBranchId == 1) {
            this.staffBranchName = "Branch A";
        } else {
            this.staffBranchName = "Branch B";
        }

        setTitle("Staff Dashboard - Staff ID: " + currentStaffId + " (" + staffBranchName + ")");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH); 

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(220, 220, 220));

        JPanel formPanel = new JPanel(null);
        formPanel.setPreferredSize(new Dimension(450, 260));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        JLabel titleLabel = new JLabel("Staff Dashboard", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(0, 51, 102));
        titleLabel.setBounds(50, 20, 350, 25);
        formPanel.add(titleLabel);

        JButton btnCreateTransfer = new JButton("Create Transfers");
        styleButton(btnCreateTransfer);
        btnCreateTransfer.setBounds(60, 65, 330, 38);
        formPanel.add(btnCreateTransfer);

        btnCreateTransfer.addActionListener(e -> {
            new Add_transfer(currentStaffId, staffBranchId).setVisible(true);
            this.dispose();
        });

        JButton btnViewTransfers = new JButton("View Transfers");
        styleButton(btnViewTransfers);
        btnViewTransfers.setBounds(60, 115, 330, 38);
        formPanel.add(btnViewTransfers);
        
        btnViewTransfers.addActionListener(e -> {
            new View_transfer(currentStaffId, staffBranchId).setVisible(true);
            this.dispose();
        });

        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 13));
        logoutButton.setBackground(new Color(220, 53, 69));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutButton.setBounds(60, 165, 330, 38);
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
        SwingUtilities.invokeLater(() -> new Staff_dashboard(1, 1).setVisible(true));
    }
}