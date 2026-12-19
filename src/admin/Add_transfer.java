package admin;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Add_transfer extends JFrame {

    static final String DB_URL = "jdbc:mysql://localhost:3306/bank_management";
    static final String DB_USER = "root";
    static final String DB_PASSWORD = "root";

    private int currentStaffId;
    private int staffBranchId; 
    private String staffBranchName;
    
    private JTextField senderNameText, senderEmailText, senderAddressText, senderPhoneText, senderNrcText;
    private JTextField fromBranchText, toBranchText;
    private JTextField receiverNameText, receiverNrcText, receiverPhoneText, amountText;

    public Add_transfer(int staffId, int branchId) {
        this.currentStaffId = staffId;
        this.staffBranchId = branchId;
        
        if (this.staffBranchId == 1) {
            this.staffBranchName = "Branch A";
        } else {
            this.staffBranchName = "Branch B";
        }

        setTitle("Add New Transfer - Staff ID: " + currentStaffId + " (" + staffBranchName + ")");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH); 

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(220, 220, 220));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(220, 220, 220));

        JLabel titleLabel = new JLabel("Add New Transfer Record - Logged in from " + staffBranchName + " (Staff ID: " + currentStaffId + ")");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(new Color(0, 51, 102));
        topPanel.add(titleLabel, BorderLayout.WEST);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        JPanel wrapperPanel = new JPanel(new GridBagLayout());
        wrapperPanel.setBackground(new Color(220, 220, 220));

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String fromBranchDisplay = staffBranchName;
        String toBranchDisplay = staffBranchName.equals("Branch A") ? "Branch B" : "Branch A";

        // Initialize components
        senderNameText = new JTextField();
        senderEmailText = new JTextField();
        senderAddressText = new JTextField();
        senderPhoneText = new JTextField();
        senderNrcText = new JTextField();

        fromBranchText = new JTextField(fromBranchDisplay);
        fromBranchText.setEditable(false);
        fromBranchText.setForeground(Color.BLACK);

        toBranchText = new JTextField(toBranchDisplay);
        toBranchText.setEditable(false);
        toBranchText.setForeground(Color.BLACK);

        receiverNameText = new JTextField();
        receiverNrcText = new JTextField();
        receiverPhoneText = new JTextField();
        amountText = new JTextField();

        addFormRow(centerPanel, gbc, 0, "Sender Name:", senderNameText);
        addFormRow(centerPanel, gbc, 1, "Sender Email:", senderEmailText);
        addFormRow(centerPanel, gbc, 2, "Sender Address:", senderAddressText);
        addFormRow(centerPanel, gbc, 3, "Sender Phone:", senderPhoneText);
        addFormRow(centerPanel, gbc, 4, "Sender NRC:", senderNrcText);
        addFormRow(centerPanel, gbc, 5, "From Branch:", fromBranchText);
        addFormRow(centerPanel, gbc, 6, "Receiver Name:", receiverNameText);
        addFormRow(centerPanel, gbc, 7, "Receiver NRC:", receiverNrcText);
        addFormRow(centerPanel, gbc, 8, "Receiver Phone:", receiverPhoneText);
        addFormRow(centerPanel, gbc, 9, "To Branch:", toBranchText);
        addFormRow(centerPanel, gbc, 10, "Amount:", amountText);

        wrapperPanel.add(centerPanel);
        
        JScrollPane scrollPane = new JScrollPane(wrapperPanel);
        scrollPane.setBorder(null);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(new Color(220, 220, 220));

        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 13));
        backButton.setBackground(new Color(108, 117, 125));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setPreferredSize(new Dimension(120, 38));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        backButton.addActionListener(e -> {
            new Staff_dashboard(currentStaffId, staffBranchId).setVisible(true);
            this.dispose();
        });

        bottomPanel.add(backButton, BorderLayout.WEST);

        JPanel rightButtonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightButtonsPanel.setBackground(new Color(220, 220, 220));

        JButton saveButton = new JButton("Save Transfer");
        saveButton.setFont(new Font("Arial", Font.BOLD, 13));
        saveButton.setBackground(new Color(40, 167, 69));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFocusPainted(false);
        saveButton.setPreferredSize(new Dimension(140, 38));
        saveButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        saveButton.addActionListener(e -> {
            String senderName = senderNameText.getText().trim();
            String senderEmail = senderEmailText.getText().trim();
            String senderAddress = senderAddressText.getText().trim();
            String senderPhone = senderPhoneText.getText().trim();
            String senderNrc = senderNrcText.getText().trim();
            
            String receiverName = receiverNameText.getText().trim();
            String receiverNrc = receiverNrcText.getText().trim();
            String receiverPhone = receiverPhoneText.getText().trim();
            String amountStr = amountText.getText().trim();

            if (senderName.isEmpty() || senderEmail.isEmpty() || senderAddress.isEmpty() || 
                senderPhone.isEmpty() || senderNrc.isEmpty() || receiverName.isEmpty() || 
                receiverNrc.isEmpty() || receiverPhone.isEmpty() || amountStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                double amount = Double.parseDouble(amountStr);
                
                int fromBranchId = staffBranchId;
                int toBranchId = (staffBranchId == 1) ? 2 : 1;
                
                int receiverId = (int) (System.currentTimeMillis() % 100);
                
                try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                    String query = "INSERT INTO transfer (sender_name, sender_email, sender_address, sender_phone, sender_nrc, receiver_id, receiver_name, receiver_nrc, receiver_phone, from_branch_id, to_branch_id, amount, transfer_date, staff_id, staff_branch_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW(), ?, ?)";
                    
                    try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                        pstmt.setString(1, senderName);
                        pstmt.setString(2, senderEmail);
                        pstmt.setString(3, senderAddress);
                        pstmt.setString(4, senderPhone);
                        pstmt.setString(5, senderNrc);
                        pstmt.setInt(6, receiverId);
                        pstmt.setString(7, receiverName);
                        pstmt.setString(8, receiverNrc);
                        pstmt.setString(9, receiverPhone);
                        pstmt.setInt(10, fromBranchId);
                        pstmt.setInt(11, toBranchId);
                        pstmt.setDouble(12, amount);
                        pstmt.setInt(13, currentStaffId); 
                        pstmt.setInt(14, staffBranchId); 
                        
                        pstmt.executeUpdate();
                        JOptionPane.showMessageDialog(this, "Transfer record saved successfully from " + staffBranchName + "!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        
                        senderNameText.setText("");
                        senderEmailText.setText("");
                        senderAddressText.setText("");
                        senderPhoneText.setText("");
                        senderNrcText.setText("");
                        receiverNameText.setText("");
                        receiverNrcText.setText("");
                        receiverPhoneText.setText("");
                        amountText.setText("");
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for Amount!", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 13));
        logoutButton.setBackground(new Color(220, 53, 69));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setPreferredSize(new Dimension(120, 38));
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        logoutButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new Login().setVisible(true);
            }
        });

        rightButtonsPanel.add(saveButton);
        rightButtonsPanel.add(logoutButton);
        bottomPanel.add(rightButtonsPanel, BorderLayout.EAST);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, int row, String labelText, JComponent field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.3;
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        
        if (field instanceof JTextField) {
            ((JTextField) field).setFont(new Font("Arial", Font.PLAIN, 13));
            ((JTextField) field).setPreferredSize(new Dimension(280, 30));
        } else if (field instanceof JComboBox) {
            field.setFont(new Font("Arial", Font.PLAIN, 13));
            field.setPreferredSize(new Dimension(280, 30));
        }
        panel.add(field, gbc);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Add_transfer(1, 1).setVisible(true));
    }
}