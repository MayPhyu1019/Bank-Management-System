package admin;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.sql.*;

public class branchA_report extends JFrame {

    static final String DB_URL = "jdbc:mysql://localhost:3306/bank_management";
    static final String DB_USER = "root";
    static final String DB_PASSWORD = "root";
    static final String TARGET_BRANCH = "Branch A";

    private DefaultTableModel model;
    private JTable table;
    private JComboBox<String> dateComboBox;

    public branchA_report() {
        setTitle("Daily Transactions Records (Local Admin - Branch A)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH); 

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(220, 220, 220));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(220, 220, 220));

        JLabel titleLabel = new JLabel("Daily Transactions Records (Local Admin - Branch A)");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 51, 102));
        topPanel.add(titleLabel, BorderLayout.WEST);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel headerFilterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        headerFilterPanel.setBackground(Color.WHITE);
        headerFilterPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        JLabel subTitle = new JLabel("Daily Transactions Records");
        subTitle.setFont(new Font("Arial", Font.BOLD, 15));
        headerFilterPanel.add(subTitle);

        JLabel dateLabel = new JLabel("   Transfer Date:");
        dateLabel.setFont(new Font("Arial", Font.BOLD, 13));
        headerFilterPanel.add(dateLabel);

        dateComboBox = new JComboBox<>();
        dateComboBox.setFont(new Font("Arial", Font.PLAIN, 13));
        dateComboBox.setPreferredSize(new Dimension(160, 28));
        
        loadTransactionDates(); 
        
        dateComboBox.addActionListener(e -> {
            String selectedDate = (String) dateComboBox.getSelectedItem();
            if (selectedDate != null && !selectedDate.equals("Select Date")) {
                loadTransactionData(selectedDate);
            }
        });
        headerFilterPanel.add(dateComboBox);

        centerPanel.add(headerFilterPanel, BorderLayout.NORTH);

        String[] columns = {
            "From Branch", "Transfer ID", "Receiver ID", "Receiver Name", 
            "Receiver NRC", "Receiver Phone", "To Branch", "Amount", 
            "Transfer Date", "Client ID", "Staff ID"
        };
        
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };

        table = new JTable(model);
        table.setRowHeight(35);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setPreferredSize(new Dimension(0, 35));

        table.setShowGrid(true);
        table.setGridColor(new Color(210, 210, 210));
        table.setIntercellSpacing(new Dimension(1, 1));

        int[] columnWidths = {110, 90, 90, 130, 130, 120, 110, 120, 150, 90, 90};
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
            new LocalAdminA().setVisible(true);
            this.dispose();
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
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new Login().setVisible(true);
            }
        });
        bottomPanel.add(logoutButton, BorderLayout.EAST);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadTransactionDates() {
        dateComboBox.removeAllItems();
        dateComboBox.addItem("Select Date");

        String query = 
            "SELECT DISTINCT DATE(t.transfer_date) AS tdate " +
            "FROM transfer t " +
            "LEFT JOIN branch b ON t.from_branch_id = b.branch_id " +
            "WHERE b.branch_name = ? " +
            "ORDER BY tdate DESC";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, TARGET_BRANCH);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String dateStr = rs.getString("tdate");
                    if (dateStr != null) {
                        dateComboBox.addItem(dateStr);
                    }
                }
            }
        } catch (SQLException ex) {

        }
    }

    private void loadTransactionData(String dateFilter) {
        model.setRowCount(0); 
        
        String query = 
            "SELECT " +
            "b_from.branch_name AS from_branch, " +
            "t.transfer_id, " +
            "t.receiver_id, " +
            "t.receiver_name, " +
            "t.receiver_nrc, " +
            "t.receiver_phone, " +
            "b_to.branch_name AS to_branch, " +
            "t.amount, " +
            "t.transfer_date, " +
            "t.client_id, " +
            "t.staff_id " +
            "FROM transfer t " +
            "LEFT JOIN branch b_from ON t.from_branch_id = b_from.branch_id " +
            "LEFT JOIN branch b_to ON t.to_branch_id = b_to.branch_id " +
            "WHERE b_from.branch_name = ? AND DATE(t.transfer_date) = ? " +
            "ORDER BY t.transfer_id DESC";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, TARGET_BRANCH);
            pstmt.setString(2, dateFilter);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String fromBranch = rs.getString("from_branch");
                    String transferId = rs.getString("transfer_id");
                    String receiverId = rs.getString("receiver_id");
                    String receiverName = rs.getString("receiver_name");
                    String receiverNrc = rs.getString("receiver_nrc");
                    String receiverPhone = rs.getString("receiver_phone");
                    String toBranch = rs.getString("to_branch");
                    double amount = rs.getDouble("amount");
                    String transferDate = rs.getString("transfer_date");
                    String clientId = rs.getString("client_id");
                    String staffId = rs.getString("staff_id");

                    model.addRow(new Object[]{
                        fromBranch, transferId, receiverId, receiverName,
                        receiverNrc, receiverPhone, toBranch, String.format("%,.2f", amount),
                        transferDate, clientId, staffId
                    });
                }
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Database Connection Error:\n" + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new branchA_report().setVisible(true));
    }
}