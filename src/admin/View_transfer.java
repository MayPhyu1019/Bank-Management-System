package admin;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.sql.*;

public class View_transfer extends JFrame {

    static final String DB_URL = "jdbc:mysql://localhost:3306/bank_management";
    static final String DB_USER = "root";
    static final String DB_PASSWORD = "root";

    private int currentStaffId;
    private int staffBranchId;
    private String staffBranchName;
    private JTable table;
    private DefaultTableModel model;

    public View_transfer(int staffId, int branchId) {
        this.currentStaffId = staffId;
        this.staffBranchId = branchId;

        if (this.staffBranchId == 1) {
            this.staffBranchName = "Branch A";
        } else {
            this.staffBranchName = "Branch B";
        }

        setTitle("View Transfer Records - Staff ID: " + currentStaffId + " (" + staffBranchName + ")");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH); 

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(220, 220, 220));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(220, 220, 220));

        JLabel titleLabel = new JLabel("View Transfer Records - " + staffBranchName + " (Staff ID: " + currentStaffId + ")");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 51, 102));
        topPanel.add(titleLabel, BorderLayout.WEST);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel subTitle = new JLabel("My " + staffBranchName + " Transfer Details");
        subTitle.setFont(new Font("Arial", Font.BOLD, 15));
        subTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        centerPanel.add(subTitle, BorderLayout.NORTH);

        String[] columns = {
            "From Branch", "Transfer ID", "Receiver ID", "Receiver Name", 
            "Receiver NRC", "Receiver Phone", "To Branch", "Amount", 
            "Transfer Date", "Client ID", "Staff ID", "Staff Branch"
        };
        
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setPreferredSize(new Dimension(0, 35));

        int[] columnWidths = {110, 100, 100, 150, 140, 130, 110, 120, 150, 100, 100, 110};
        for (int i = 0; i < columnWidths.length; i++) {
            TableColumn column = table.getColumnModel().getColumn(i);
            column.setPreferredWidth(columnWidths[i]);
        }
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(table);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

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
            this.dispose();
            new Staff_dashboard(currentStaffId, staffBranchId).setVisible(true);
        });
        bottomPanel.add(backButton, BorderLayout.WEST);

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
        bottomPanel.add(logoutButton, BorderLayout.EAST);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        loadStaffBranchTransferData();

        add(mainPanel);
    }

    private void loadStaffBranchTransferData() {

    	String query = "SELECT * FROM transfer WHERE staff_id = ? AND staff_branch_id = ?";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, currentStaffId);
            pstmt.setInt(2, staffBranchId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String fromBranchStr = (rs.getInt("from_branch_id") == 1) ? "Branch A" : "Branch B";
                    String toBranchStr = (rs.getInt("to_branch_id") == 1) ? "Branch A" : "Branch B";
                    String staffBranchStr = (rs.getInt("staff_branch_id") == 1) ? "Branch A" : "Branch B";

                    Object[] row = {
                        fromBranchStr,
                        rs.getInt("transfer_id"),
                        rs.getInt("receiver_id"),
                        rs.getString("receiver_name"),
                        rs.getString("receiver_nrc"),
                        rs.getString("receiver_phone"),
                        toBranchStr,
                        rs.getDouble("amount"),
                        rs.getString("transfer_date"),
                        rs.getInt("client_id"),
                        rs.getInt("staff_id"),
                        staffBranchStr
                    };
                    model.addRow(row);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new View_transfer(1, 1).setVisible(true));
    }
}