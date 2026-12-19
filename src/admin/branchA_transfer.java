package admin;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.sql.*;

public class branchA_transfer extends JFrame {

    // ================= DATABASE CONNECTION =================
    static final String DB_URL = "jdbc:mysql://localhost:3306/bank_management";
    static final String DB_USER = "root";
    static final String DB_PASSWORD = "root";

    public branchA_transfer() {

        // ================= FRAME SETTINGS =================
        setTitle("View All Transactions (Local Admin - Branch A)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // ================= MAIN PANEL =================
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );
        mainPanel.setBackground(new Color(220, 220, 220));

        // ================= TOP PANEL =================
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(220, 220, 220));

        JLabel titleLabel =
                new JLabel("View All Transactions (Local Admin - Branch A)");

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        titleLabel.setForeground(
                new Color(0, 51, 102)
        );

        topPanel.add(titleLabel, BorderLayout.WEST);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // ================= CENTER PANEL =================
        JPanel centerPanel =
                new JPanel(new BorderLayout(5, 5));

        centerPanel.setBackground(Color.WHITE);

        centerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15
                )
        );

        JLabel subTitle =
                new JLabel("Branch A Transaction Records");

        subTitle.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        subTitle.setBorder(
                BorderFactory.createEmptyBorder(
                        0, 0, 10, 0
                )
        );

        centerPanel.add(
                subTitle,
                BorderLayout.NORTH
        );

        // ================= TABLE COLUMNS =================

        String[] columns = {

                "From Branch",
                "Transfer ID",
                "Receiver ID",
                "Receiver Name",
                "Receiver NRC",
                "Receiver Phone",
                "To Branch",
                "Amount",
                "Transfer Date",
                "Client ID",
                "Staff ID"

        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table =
                new JTable(model);

        table.setRowHeight(30);

        table.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        table.getTableHeader().setPreferredSize(
                new Dimension(0, 35)
        );

        // ================= COLUMN WIDTHS =================

        int[] columnWidths = {

                110, // From Branch
                100, // Transfer ID
                100, // Receiver ID
                150, // Receiver Name
                140, // Receiver NRC
                130, // Receiver Phone
                110, // To Branch
                120, // Amount
                150, // Transfer Date
                100, // Client ID
                100  // Staff ID

        };

        for (int i = 0;
             i < columnWidths.length;
             i++) {

            TableColumn column =
                    table.getColumnModel()
                         .getColumn(i);

            column.setPreferredWidth(
                    columnWidths[i]
            );
        }

        table.setAutoResizeMode(
                JTable.AUTO_RESIZE_ALL_COLUMNS
        );

        // ================= LOAD DATABASE DATA =================

        loadTransferData(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        centerPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        mainPanel.add(
                centerPanel,
                BorderLayout.CENTER
        );

        // ================= BOTTOM PANEL =================

        JPanel bottomPanel =
                new JPanel(new BorderLayout());

        bottomPanel.setBackground(
                new Color(220, 220, 220)
        );

        // ================= BACK BUTTON =================

        JButton backButton =
                new JButton("Back");

        backButton.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        backButton.setBackground(
                new Color(108, 117, 125)
        );

        backButton.setForeground(Color.WHITE);

        backButton.setFocusPainted(false);

        backButton.setPreferredSize(
                new Dimension(120, 38)
        );

        backButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        backButton.addActionListener(e -> {

            new LocalAdminA().setVisible(true);

            this.dispose();

        });

        bottomPanel.add(
                backButton,
                BorderLayout.WEST
        );

        // ================= LOGOUT BUTTON =================

        JButton logoutButton =
                new JButton("Logout");

        logoutButton.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        logoutButton.setBackground(
                new Color(220, 53, 69)
        );

        logoutButton.setForeground(Color.WHITE);

        logoutButton.setFocusPainted(false);

        logoutButton.setPreferredSize(
                new Dimension(120, 38)
        );

        logoutButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        logoutButton.addActionListener(e -> {

            int confirm =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Are you sure you want to logout?",
                            "Logout",
                            JOptionPane.YES_NO_OPTION
                    );

            if (confirm ==
                    JOptionPane.YES_OPTION) {

                dispose();

                new Login().setVisible(true);
            }

        });

        bottomPanel.add(
                logoutButton,
                BorderLayout.EAST
        );

        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );

        add(mainPanel);
    }

    // LOAD TRANSFER DATA FROM MYSQL

    private void loadTransferData(
            DefaultTableModel model) {

        String query =

                "SELECT " +

                "fb.branch_name AS from_branch, " +

                "t.transfer_id, " +

                "t.receiver_id, " +

                "t.receiver_name, " +

                "t.receiver_nrc, " +

                "t.receiver_phone, " +

                "tb.branch_name AS to_branch, " +

                "t.amount, " +

                "t.transfer_date, " +

                "t.client_id, " +

                "t.staff_id " +

                "FROM transfer t " +

                "JOIN branch fb " +

                "ON t.from_branch_id = fb.branch_id " +

                "JOIN branch tb " +

                "ON t.to_branch_id = tb.branch_id " +

                "WHERE fb.branch_name = 'Branch A' " +

                "ORDER BY t.transfer_id";

        try (

                Connection conn =
                        DriverManager.getConnection(
                                DB_URL,
                                DB_USER,
                                DB_PASSWORD
                        );

                PreparedStatement pstmt =
                        conn.prepareStatement(query);

                ResultSet rs =
                        pstmt.executeQuery()

        ) {

            while (rs.next()) {

                String fromBranch =
                        rs.getString("from_branch");

                int transferId =
                        rs.getInt("transfer_id");

                int receiverId =
                        rs.getInt("receiver_id");

                String receiverName =
                        rs.getString("receiver_name");

                String receiverNrc =
                        rs.getString("receiver_nrc");

                String receiverPhone =
                        rs.getString("receiver_phone");

                String toBranch =
                        rs.getString("to_branch");

                double amount =
                        rs.getDouble("amount");

                Timestamp transferDate =
                        rs.getTimestamp("transfer_date");

                int clientId =
                        rs.getInt("client_id");

                int staffId =
                        rs.getInt("staff_id");

                model.addRow(
                        new Object[]{

                                fromBranch,
                                transferId,
                                receiverId,
                                receiverName,
                                receiverNrc,
                                receiverPhone,
                                toBranch,
                                String.format(
                                        "%,.2f",
                                        amount
                                ),
                                transferDate,
                                clientId,
                                staffId

                        }
                );
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(

                    this,

                    "Database Connection Error:\n"
                            + ex.getMessage(),

                    "Database Error",

                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // MAIN METHOD

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->

                new branchA_transfer().setVisible(true)

        );
    }
}