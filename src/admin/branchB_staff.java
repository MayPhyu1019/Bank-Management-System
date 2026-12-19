package admin;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.sql.*;

public class branchB_staff extends JFrame {

    static final String DB_URL = "jdbc:mysql://localhost:3306/bank_management";
    static final String DB_USER = "root";
    static final String DB_PASSWORD = "root";
    
    private DefaultTableModel model;
    private JTable table;

    public branchB_staff() {
        setTitle("View and Manage Staff (Local Admin - Branch B)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(220, 220, 220));


        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(220, 220, 220));

        JLabel titleLabel = new JLabel("View and Manage Staff (Local Admin - Branch B)");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 51, 102));
        topPanel.add(titleLabel, BorderLayout.WEST);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);

        JLabel subTitle = new JLabel("Branch B Staff Records");
        subTitle.setFont(new Font("Arial", Font.BOLD, 15));
        subTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        headerPanel.add(subTitle, BorderLayout.WEST);

        JButton btnAddStaff = new JButton("+ Add Staff");
        btnAddStaff.setFont(new Font("Arial", Font.BOLD, 12));
        btnAddStaff.setBackground(new Color(40, 167, 69));
        btnAddStaff.setForeground(Color.WHITE);
        btnAddStaff.setFocusPainted(false);
        btnAddStaff.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAddStaff.setPreferredSize(new Dimension(110, 30));

        btnAddStaff.addActionListener(e -> openAddStaffDialog());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(btnAddStaff);
        headerPanel.add(buttonPanel, BorderLayout.EAST);

        centerPanel.add(headerPanel, BorderLayout.NORTH);

        String[] columns = {
                "Branch",
                "Staff ID",
                "Staff Name",
                "Action"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3; 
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

        int[] columnWidths = {200, 150, 250, 200};

        for (int i = 0; i < columnWidths.length; i++) {
            TableColumn column = table.getColumnModel().getColumn(i);
            column.setPreferredWidth(columnWidths[i]);
        }

        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        table.getColumnModel().getColumn(3).setCellRenderer(new ButtonRenderer());
        table.getColumnModel().getColumn(3).setCellEditor(new ButtonEditor(new JCheckBox(), this));

        // LOAD STAFF DATA FROM MYSQL

        loadStaffData();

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
            new LocalAdminB().setVisible(true); 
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
    
    public void loadStaffData() {
        model.setRowCount(0);
        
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
                "WHERE b.branch_name = 'Branch B' " + 
                "ORDER BY s.staff_id";

        try (
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                PreparedStatement pstmt = conn.prepareStatement(query);
                ResultSet rs = pstmt.executeQuery()
        ) {
            while (rs.next()) {
                String branch = rs.getString("branch");
                int staffId = rs.getInt("display_staff_id");
                String staffName = rs.getString("staff_name");

                model.addRow(new Object[]{
                        branch,
                        staffId,
                        staffName,
                        "Edit / Delete"
                });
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

    
    private void openAddStaffDialog() {
        JDialog dialog = new JDialog(this, "Add New Staff (Branch B)", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblName = new JLabel("Staff Name:");
        JTextField txtName = new JTextField(15);
        
        JLabel lblUsername = new JLabel("Username:");
        JTextField txtUsername = new JTextField(15);
        
        JLabel lblPassword = new JLabel("Password:");
        JPasswordField txtPassword = new JPasswordField(15);

        JButton btnSave = new JButton("Save");
        btnSave.setBackground(new Color(40, 167, 69));
        btnSave.setForeground(Color.WHITE);

        gbc.gridx = 0; gbc.gridy = 0;
        dialog.add(lblName, gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        dialog.add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        dialog.add(lblUsername, gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        dialog.add(txtUsername, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        dialog.add(lblPassword, gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        dialog.add(txtPassword, gbc);

        gbc.gridx = 1; gbc.gridy = 3;
        dialog.add(btnSave, gbc);

        btnSave.addActionListener(e -> {
            String name = txtName.getText().trim();
            String username = txtUsername.getText().trim();
            String password = new String(txtPassword.getPassword()).trim();

            if (name.isEmpty() || username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please fill in all fields!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {

            	String branchQuery = "SELECT branch_id FROM branch WHERE branch_name = 'Branch B'";
                Statement stmt = conn.createStatement();
                ResultSet rsBranch = stmt.executeQuery(branchQuery);
                int branchId = 2;
                if (rsBranch.next()) {
                    branchId = rsBranch.getInt("branch_id");
                }

                
                String idQuery = "SELECT COALESCE(MAX(staff_id), 0) + 1 AS next_id FROM staff WHERE branch_id = ?";
                PreparedStatement pstmtId = conn.prepareStatement(idQuery);
                pstmtId.setInt(1, branchId);
                ResultSet rsId = pstmtId.executeQuery();
                int nextStaffId = 1;
                if (rsId.next()) {
                    nextStaffId = rsId.getInt("next_id");
                }

                
                String insertQuery = "INSERT INTO staff (staff_id, staff_name, branch_id, username, password) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement pstmtInsert = conn.prepareStatement(insertQuery);
                pstmtInsert.setInt(1, nextStaffId);
                pstmtInsert.setString(2, name);
                pstmtInsert.setInt(3, branchId);
                pstmtInsert.setString(4, username);
                pstmtInsert.setString(5, password);
                pstmtInsert.executeUpdate();

                JOptionPane.showMessageDialog(dialog, "Staff added successfully!");
                dialog.dispose();
                loadStaffData(); 
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(dialog, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.setVisible(true);
    }

    
    public void openEditStaffDialog(int rowIndex) {
        String currentName = (String) model.getValueAt(rowIndex, 2);

        JDialog dialog = new JDialog(this, "Edit Staff (Branch B)", true);
        dialog.setSize(350, 220);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblName = new JLabel("Staff Name:");
        JTextField txtName = new JTextField(currentName, 15);
        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBackground(new Color(0, 102, 204));
        btnUpdate.setForeground(Color.WHITE);

        gbc.gridx = 0; gbc.gridy = 0;
        dialog.add(lblName, gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        dialog.add(txtName, gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        dialog.add(btnUpdate, gbc);

        btnUpdate.addActionListener(e -> {
            String newName = txtName.getText().trim();
            if (newName.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Name cannot be empty!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                String updateQuery = "UPDATE staff s JOIN branch b ON s.branch_id = b.branch_id SET s.staff_name = ? WHERE s.staff_name = ? AND b.branch_name = 'Branch B'";
                PreparedStatement pstmt = conn.prepareStatement(updateQuery);
                pstmt.setString(1, newName);
                pstmt.setString(2, currentName);
                pstmt.executeUpdate();

                JOptionPane.showMessageDialog(dialog, "Staff updated successfully!");
                dialog.dispose();
                loadStaffData();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(dialog, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.setVisible(true);
    }


    class ButtonRenderer extends JPanel implements javax.swing.table.TableCellRenderer {
        JButton editBtn = new JButton("Edit");
        JButton deleteBtn = new JButton("Delete");

        public ButtonRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 5, 2));
            editBtn.setBackground(new Color(40, 167, 69));
            editBtn.setForeground(Color.WHITE);
            editBtn.setFont(new Font("Arial", Font.BOLD, 11));
            
            deleteBtn.setBackground(new Color(220, 53, 69));
            deleteBtn.setForeground(Color.WHITE);
            deleteBtn.setFont(new Font("Arial", Font.BOLD, 11));

            add(editBtn);
            add(deleteBtn);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            return this;
        }
    }

    class ButtonEditor extends DefaultCellEditor {
        JPanel panel = new JPanel();
        JButton editBtn = new JButton("Edit");
        JButton deleteBtn = new JButton("Delete");
        branchB_staff parentFrame;
        int selectedRow;

        public ButtonEditor(JCheckBox checkBox, branchB_staff frame) {
            super(checkBox);
            this.parentFrame = frame;
            panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 2));

            editBtn.setBackground(new Color(40, 167, 69));
            editBtn.setForeground(Color.WHITE);
            editBtn.setFont(new Font("Arial", Font.BOLD, 11));
            
            deleteBtn.setBackground(new Color(220, 53, 69));
            deleteBtn.setForeground(Color.WHITE);
            deleteBtn.setFont(new Font("Arial", Font.BOLD, 11));

            editBtn.addActionListener(e -> {
                fireEditingStopped();
                parentFrame.openEditStaffDialog(selectedRow);
            });

            deleteBtn.addActionListener(e -> {
                fireEditingStopped();
                String staffName = (String) model.getValueAt(selectedRow, 2);
                int confirm = JOptionPane.showConfirmDialog(panel, "Are you sure you want to delete " + staffName + "?", "Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                        String delQuery = "DELETE s FROM staff s JOIN branch b ON s.branch_id = b.branch_id WHERE s.staff_name = ? AND b.branch_name = 'Branch B'";
                        PreparedStatement pstmt = conn.prepareStatement(delQuery);
                        pstmt.setString(1, staffName);
                        pstmt.executeUpdate();
                        parentFrame.loadStaffData();
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(panel, "Error: " + ex.getMessage());
                    }
                }
            });

            panel.add(editBtn);
            panel.add(deleteBtn);
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            selectedRow = row;
            return panel;
        }

        @Override
        public Object getCellEditorValue() {
            return "";
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new branchB_staff().setVisible(true)
        );
    }
}