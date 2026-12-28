package org.example.presentations.PublisherScreen;

import org.example.common.AppTheme;
import org.example.common.constants.StringConstants;
import org.example.models.PublisherModel;
import org.example.presentations.WarningDialog;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PublisherDialog extends JDialog {
    private final PublisherController controller;
    private final JTextField txtId;
    private final JTextField txtName;
    private final JTextField txtSearch;
    private final JTable tablePublishers;
    private final DefaultTableModel tableModel;

    private List<PublisherModel> publishers;
    private PublisherModel selectedPublisher;

    public PublisherDialog(JFrame owner) {
        super(owner, "Quản lý nhà xuất bản", true);
        controller = new PublisherController();

        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        AppTheme.applyWindowIcon(this);
        setSize(560, 480);
        setMinimumSize(new Dimension(460, 380));
        setLocationRelativeTo(owner);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(AppTheme.BG);
        root.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel formWrapper = AppTheme.createCardPanel();
        formWrapper.setLayout(new BorderLayout(0, 8));
        formWrapper.add(AppTheme.createSectionTitle("Thông tin nhà xuất bản"), BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;

        txtId = new JTextField(10);
        txtId.setEditable(false);
        txtId.setPreferredSize(new Dimension(100, 30));
        txtName = new JTextField();
        txtName.setPreferredSize(new Dimension(200, 30));
        AppTheme.setPlaceholder(txtName, "Nhập tên nhà xuất bản");

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        form.add(new JLabel("Mã:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(txtId, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        form.add(new JLabel("Tên NXB:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(txtName, gbc);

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

        btnAdd.addActionListener(e -> addPublisher());
        btnEdit.addActionListener(e -> editPublisher());
        btnDelete.addActionListener(e -> deletePublisher());
        btnClear.addActionListener(e -> clearForm());

        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);
        formWrapper.add(btnPanel, BorderLayout.SOUTH);

        root.add(formWrapper, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(0, 6));
        center.setOpaque(false);

        JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        searchBar.setOpaque(false);
        searchBar.add(new JLabel("Tìm kiếm:"));
        txtSearch = new JTextField(20);
        txtSearch.setPreferredSize(new Dimension(200, 30));
        AppTheme.setPlaceholder(txtSearch, "Nhập tên NXB...");
        txtSearch.addActionListener(e -> loadPublishers(txtSearch.getText().trim()));
        JButton btnSearch = new JButton("Tìm");
        btnSearch.setPreferredSize(new Dimension(68, 30));
        AppTheme.stylePrimaryButton(btnSearch);
        btnSearch.addActionListener(e -> loadPublishers(txtSearch.getText().trim()));
        JButton btnReload = new JButton("Tải lại");
        btnReload.setPreferredSize(new Dimension(76, 30));
        AppTheme.styleSecondaryButton(btnReload);
        btnReload.addActionListener(e -> {
            txtSearch.setText("");
            loadPublishers("");
        });
        searchBar.add(txtSearch);
        searchBar.add(btnSearch);
        searchBar.add(btnReload);
        center.add(searchBar, BorderLayout.NORTH);

        String[] columns = {"Mã", "Nhà xuất bản"};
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

        tablePublishers = new JTable(tableModel);
        AppTheme.styleTable(tablePublishers);
        tablePublishers.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablePublishers.setAutoCreateRowSorter(true);
        tablePublishers.setFillsViewportHeight(true);
        tablePublishers.getColumnModel().getColumn(0).setPreferredWidth(70);
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        tablePublishers.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tablePublishers.getColumnModel().getColumn(1).setPreferredWidth(380);

        tablePublishers.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }
            int viewRow = tablePublishers.getSelectedRow();
            if (viewRow >= 0) {
                int modelRow = tablePublishers.convertRowIndexToModel(viewRow);
                selectedPublisher = publishers.get(modelRow);
                txtId.setText(String.valueOf(selectedPublisher.id));
                txtName.setText(selectedPublisher.name);
            }
        });

        center.add(AppTheme.wrapTable(tablePublishers), BorderLayout.CENTER);
        root.add(center, BorderLayout.CENTER);
        setContentPane(root);

        loadPublishers("");
    }

    private void loadPublishers(String keyword) {
        tablePublishers.clearSelection();
        selectedPublisher = null;
        tableModel.setRowCount(0);
        publishers = controller.getPublishers(keyword);
        for (PublisherModel publisher : publishers) {
            tableModel.addRow(new Object[]{publisher.id, publisher.name});
        }
    }

    private void clearForm() {
        tablePublishers.clearSelection();
        selectedPublisher = null;
        txtId.setText("");
        txtName.setText("");
    }

    private void addPublisher() {
        if (selectedPublisher != null) {
            JOptionPane.showMessageDialog(this, StringConstants.clearToAddPublisher);
            return;
        }
        String name = txtName.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, StringConstants.publisherNameEmpty);
            return;
        }
        if (controller.isAddPublisher(new PublisherModel(null, name))) {
            loadPublishers(txtSearch.getText().trim());
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, StringConstants.connectError, "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editPublisher() {
        if (selectedPublisher == null) {
            JOptionPane.showMessageDialog(this, StringConstants.selectPublisherFirst);
            return;
        }
        String name = txtName.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, StringConstants.publisherNameEmpty);
            return;
        }
        if (controller.isEditPublisher(new PublisherModel(selectedPublisher.id, name))) {
            loadPublishers(txtSearch.getText().trim());
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, StringConstants.connectError, "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deletePublisher() {
        if (selectedPublisher == null) {
            JOptionPane.showMessageDialog(this, StringConstants.selectPublisherFirst);
            return;
        }
        if (WarningDialog.confirm(this, StringConstants.confirmDeletePublisher)) {
            String result = controller.removePublisher(selectedPublisher.id);
            if ("OK".equals(result)) {
                loadPublishers(txtSearch.getText().trim());
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, result, "Không thể xoá", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}
