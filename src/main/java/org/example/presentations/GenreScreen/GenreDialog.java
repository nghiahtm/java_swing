package org.example.presentations.GenreScreen;

import org.example.common.AppTheme;
import org.example.common.constants.StringConstants;
import org.example.models.GenreModel;
import org.example.presentations.WarningDialog;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class GenreDialog extends JDialog {
    private final GenreController controller;
    private final JTextField txtId;
    private final JTextField txtName;
    private final JTable tableGenres;
    private final DefaultTableModel tableModel;

    private List<GenreModel> genres;
    private GenreModel selectedGenre;

    public GenreDialog(JFrame owner) {
        super(owner, "Quản lý thể loại", true);
        controller = new GenreController();

        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        AppTheme.applyWindowIcon(this);
        setSize(520, 440);
        setMinimumSize(new Dimension(440, 360));
        setLocationRelativeTo(owner);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(AppTheme.BG);
        root.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel formWrapper = AppTheme.createCardPanel();
        formWrapper.setLayout(new BorderLayout(0, 8));
        formWrapper.add(AppTheme.createSectionTitle("Thông tin thể loại"), BorderLayout.NORTH);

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
        AppTheme.setPlaceholder(txtName, "Nhập tên thể loại");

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
        form.add(new JLabel("Tên thể loại:"), gbc);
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

        btnAdd.addActionListener(e -> addGenre());
        btnEdit.addActionListener(e -> editGenre());
        btnDelete.addActionListener(e -> deleteGenre());
        btnClear.addActionListener(e -> clearForm());

        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);
        formWrapper.add(btnPanel, BorderLayout.SOUTH);

        root.add(formWrapper, BorderLayout.NORTH);

        String[] columns = {"Mã", "Thể loại"};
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

        tableGenres = new JTable(tableModel);
        AppTheme.styleTable(tableGenres);
        tableGenres.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableGenres.setAutoCreateRowSorter(true);
        tableGenres.setFillsViewportHeight(true);
        tableGenres.getColumnModel().getColumn(0).setPreferredWidth(70);
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        tableGenres.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tableGenres.getColumnModel().getColumn(1).setPreferredWidth(350);

        tableGenres.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }
            int viewRow = tableGenres.getSelectedRow();
            if (viewRow >= 0) {
                int modelRow = tableGenres.convertRowIndexToModel(viewRow);
                selectedGenre = genres.get(modelRow);
                txtId.setText(String.valueOf(selectedGenre.id));
                txtName.setText(selectedGenre.name);
            }
        });

        root.add(AppTheme.wrapTable(tableGenres), BorderLayout.CENTER);
        setContentPane(root);

        loadGenres();
    }

    private void loadGenres() {
        tableGenres.clearSelection();
        selectedGenre = null;
        tableModel.setRowCount(0);
        genres = controller.getGenres();
        for (GenreModel genre : genres) {
            tableModel.addRow(new Object[]{genre.id, genre.name});
        }
    }

    private void clearForm() {
        tableGenres.clearSelection();
        selectedGenre = null;
        txtId.setText("");
        txtName.setText("");
    }

    private void addGenre() {
        if (selectedGenre != null) {
            JOptionPane.showMessageDialog(this, StringConstants.clearToAddGenre);
            return;
        }
        String name = txtName.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, StringConstants.genreNameEmpty);
            return;
        }
        if (controller.isSuccessAdd(new GenreModel(null, name))) {
            loadGenres();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, StringConstants.connectError, "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editGenre() {
        if (selectedGenre == null) {
            JOptionPane.showMessageDialog(this, StringConstants.selectGenreFirst);
            return;
        }
        String name = txtName.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, StringConstants.genreNameEmpty);
            return;
        }
        if (controller.isSuccessEdit(new GenreModel(selectedGenre.id, name))) {
            loadGenres();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, StringConstants.connectError, "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteGenre() {
        if (selectedGenre == null) {
            JOptionPane.showMessageDialog(this, StringConstants.selectGenreFirst);
            return;
        }
        if (WarningDialog.confirm(this, StringConstants.confirmDeleteGenre)) {
            if (controller.isSuccessRemove(selectedGenre.id)) {
                loadGenres();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, StringConstants.genreInUse, "Không thể xoá", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}
