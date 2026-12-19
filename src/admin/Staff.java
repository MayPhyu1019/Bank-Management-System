package admin;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.sql.*;

public class Staff extends JFrame {

    static final String DB_URL = "jdbc:mysql://localhost:3306/bank_management";
    static final String DB_USER = "root";
    static final String DB_PASSWORD = "root";

    public Staff() {

    	setTitle("View All Staff(Global Admin)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(220, 220, 220));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(220, 220, 220));

        JLabel titleLabel = new JLabel("View All Staff(Global Admin)");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 51, 102));
        topPanel.add(titleLabel, BorderLayout.WEST);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel subTitle = new JLabel("All Staff Records");
        subTitle.setFont(new Font("Arial", Font.BOLD, 15));
        subTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        centerPanel.add(subTitle, BorderLayout.NORTH);

        String[] columns = {
                "Branch",
                "Staff ID",
                "Staff Name"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setPreferredSize(new Dimension(0, 35));

        table.setShowGrid(true);
        table.setGridColor(new Color(210, 210, 210)); 
        table.setIntercellSpacing(new Dimension(1, 1)); 

        int[] columnWidths = {200, 200, 300};

        for (int i = 0; i < columnWidths.length; i++) {
            TableColumn column =
                    table.getColumnModel().getColumn(i);

            column.setPreferredWidth(columnWidths[i]);
        }

        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        loadStaffData(model);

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
            new GlobalAdmin().setVisible(true);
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

        add(mainPanel);
    }

    // LOAD STAFF DATA FROM MYSQL
    
    private void loadStaffData(DefaultTableModel model) {

        String query =
                "SELECT " +
                "b.branch_name AS branch, " +
                "ROW_NUMBER() OVER (" +
                "PARTITION BY s.branch_id " +
                "ORDER BY s.staff_id" +
                ") AS display_staff_id, " +
                "s.staff_name " +
                "FROM staff s " +
                "JOIN branch b " +
                "ON s.branch_id = b.branch_id " +
                "ORDER BY s.branch_id, s.staff_id";

        try (
                Connection conn = DriverManager.getConnection(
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

                String branch =
                        rs.getString("branch");

                int staffId =
                        rs.getInt("display_staff_id");

                String staffName =
                        rs.getString("staff_name");

                model.addRow(new Object[]{
                        branch,
                        staffId,
                        staffName
                });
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
                new Staff().setVisible(true)
        );
    }
}