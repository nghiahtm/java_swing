package org.example.presentations.UserScreen;

import org.example.common.AppTheme;
import org.example.common.Session;
import org.example.common.constants.StringConstants;
import org.example.models.UserModel;
import org.example.presentations.WarningDialog;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UserDialog extends JDialog {
    private final UserController controller;
    private final JTextField txtId;
    private final JTextField txtUsername;
    private final JPasswordField txtPassword;
    private final JTextField txtFullName;
    private final JComboBox<String> cbRole;
    private final JTable tableUsers;
    private final DefaultTableModel tableModel;

    private List<UserModel> users;
    private UserModel selectedUser;

    public UserDialog(JFrame owner) {
        super(owner, "Quản lý tài khoản", true);
        controller = new UserController();

        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        AppTheme.applyWindowIcon(this);
        setSize(680, 480);
        setMinimumSize(new Dimension(560, 400));
        setLocationRelativeTo(owner);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(AppTheme.BG);
        root.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel formWrapper = AppTheme.createCardPanel();
        formWrapper.setLayout(new BorderLayout(0, 8));
        formWrapper.add(AppTheme.createSectionTitle("Thông tin tài khoản"), BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;

        txtId = new JTextField(8);
        txtId.setEditable(false);
        txtId.setPreferredSize(new Dimension(100, 30));
        txtUsername = new JTextField();
        txtUsername.setPreferredSize(new Dimension(160, 30));
        AppTheme.setPlaceholder(txtUsername, "Nhập tên đăng nhập");
        txtPassword = new JPasswordField();
        txtPassword.setPreferredSize(new Dimension(160, 30));
        AppTheme.setPlaceholder(txtPassword, "Nhập mật khẩu");
        AppTheme.enablePasswordReveal(txtPassword);
        txtFullName = new JTextField();
        txtFullName.setPreferredSize(new Dimension(240, 30));
        AppTheme.setPlaceholder(txtFullName, "Nhập họ tên");
        cbRole = new JComboBox<>(new String[]{"ADMIN", "USER"});
        cbRole.setPreferredSize(new Dimension(160, 30));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        form.add(new JLabel("Mã:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(txtId, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        form.add(new JLabel("Vai trò:"), gbc);
        gbc.gridx = 3;
        gbc.weightx = 0.6;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(cbRole, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        form.add(new JLabel("Tên đăng nhập:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.5;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(txtUsername, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        form.add(new JLabel("Mật khẩu:"), gbc);
        gbc.gridx = 3;
        gbc.weightx = 0.5;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(txtPassword, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        form.add(new JLabel("Họ tên:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(txtFullName, gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.gridwidth = 3;
        gbc.weightx = 1;
        JLabel lblHint = new JLabel("(Khi sửa tài khoản, để trống mật khẩu nếu muốn giữ nguyên mật khẩu cũ)");
        lblHint.setFont(lblHint.getFont().deriveFont(Font.ITALIC, 11f));
        form.add(lblHint, gbc);

        formWrapper.add(form, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 4));
        btnPanel.setOpaque(false);
        JButton btnAdd = new JButton("Thêm");
        JButton btnEdit = new JButton("Sửa");
        JButton btnDelete = new JButton("Xoá");
        JButton btnClear = new JButton("Làm mới");

        btnAdd.setPreferredSize(new Dimension(80, 32));
        btnEdit.setPreferredSize(new Dimension(76, 32));
        btnDelete.setPreferredSize(new Dimension(76, 32));
        btnClear.setPreferredSize(new Dimension(88, 32));
        AppTheme.stylePrimaryButton(btnAdd);
        AppTheme.styleSecondaryButton(btnEdit);
        AppTheme.styleDangerButton(btnDelete);
        AppTheme.styleSecondaryButton(btnClear);

        btnAdd.addActionListener(e -> addUser());
        btnEdit.addActionListener(e -> editUser());
        btnDelete.addActionListener(e -> deleteUser());
        btnClear.addActionListener(e -> clearForm());

        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);
        formWrapper.add(btnPanel, BorderLayout.SOUTH);

        root.add(formWrapper, BorderLayout.NORTH);

        String[] columns = {"Mã", "Tên đăng nhập", "Họ tên", "Vai trò"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0) {
                    return Integer.class;
                }
                return String.class;
            }
        };

        tableUsers = new JTable(tableModel);
        AppTheme.styleTable(tableUsers);
        tableUsers.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableUsers.setAutoCreateRowSorter(true);
        tableUsers.setFillsViewportHeight(true);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        tableUsers.getColumnModel().getColumn(0).setPreferredWidth(60);
        tableUsers.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tableUsers.getColumnModel().getColumn(1).setPreferredWidth(150);
        tableUsers.getColumnModel().getColumn(2).setPreferredWidth(240);
        tableUsers.getColumnModel().getColumn(3).setPreferredWidth(100);
        tableUsers.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);

        tableUsers.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }
            int viewRow = tableUsers.getSelectedRow();
            if (viewRow >= 0) {
                int modelRow = tableUsers.convertRowIndexToModel(viewRow);
                selectedUser = users.get(modelRow);
                fillForm(selectedUser);
            }
        });

        root.add(AppTheme.wrapTable(tableUsers), BorderLayout.CENTER);
        setContentPane(root);

        loadUsers();
    }

    private void loadUsers() {
        tableUsers.clearSelection();
        selectedUser = null;
        tableModel.setRowCount(0);
        users = controller.getUsers();
        for (UserModel user : users) {
            tableModel.addRow(new Object[]{user.id, user.userName, user.fullName, user.role});
        }
    }

    private void fillForm(UserModel user) {
        txtId.setText(String.valueOf(user.id));
        txtUsername.setText(user.userName);
        txtPassword.setText("");
        txtFullName.setText(user.fullName);
        cbRole.setSelectedItem(user.role);
    }

    private void clearForm() {
        tableUsers.clearSelection();
        selectedUser = null;
        txtId.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        txtFullName.setText("");
        cbRole.setSelectedIndex(0);
    }

    private void addUser() {
        if (selectedUser != null) {
            JOptionPane.showMessageDialog(this, StringConstants.clearToAddUser);
            return;
        }
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        String fullName = txtFullName.getText().trim();
        String role = (String) cbRole.getSelectedItem();

        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, StringConstants.usernameEmpty);
            return;
        }
        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(this, StringConstants.passwordEmpty);
            return;
        }
        if (fullName.isEmpty()) {
            JOptionPane.showMessageDialog(this, StringConstants.fullNameEmpty);
            return;
        }
        if (controller.isUsernameExist(username, null)) {
            JOptionPane.showMessageDialog(this, StringConstants.usernameExist);
            return;
        }

        if (controller.addUser(new UserModel(null, username, password, fullName, role))) {
            loadUsers();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, StringConstants.connectError, "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editUser() {
        if (selectedUser == null) {
            JOptionPane.showMessageDialog(this, StringConstants.selectUserFirst);
            return;
        }
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        String fullName = txtFullName.getText().trim();
        String role = (String) cbRole.getSelectedItem();

        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, StringConstants.usernameEmpty);
            return;
        }
        if (fullName.isEmpty()) {
            JOptionPane.showMessageDialog(this, StringConstants.fullNameEmpty);
            return;
        }
        if (controller.isUsernameExist(username, selectedUser.id)) {
            JOptionPane.showMessageDialog(this, StringConstants.usernameExist);
            return;
        }

        if (controller.editUser(new UserModel(selectedUser.id, username, password, fullName, role))) {
            loadUsers();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, StringConstants.connectError, "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteUser() {
        if (selectedUser == null) {
            JOptionPane.showMessageDialog(this, StringConstants.selectUserFirst);
            return;
        }
        if (Session.currentUser != null && Session.currentUser.id != null && Session.currentUser.id.equals(selectedUser.id)) {
            JOptionPane.showMessageDialog(this, StringConstants.cannotDeleteSelf, "Không thể xoá", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (WarningDialog.confirm(this, StringConstants.confirmDeleteUser)) {
            if (controller.deleteUser(selectedUser.id)) {
                loadUsers();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, StringConstants.connectError, "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
