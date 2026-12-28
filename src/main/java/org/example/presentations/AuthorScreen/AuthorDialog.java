package org.example.presentations.AuthorScreen;

import com.toedter.calendar.JDateChooser;
import org.example.common.AppTheme;
import org.example.common.constants.DateFormatConstant;
import org.example.common.constants.StringConstants;
import org.example.models.AuthorModel;
import org.example.presentations.WarningDialog;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AuthorDialog extends JDialog {
    private final AuthorController controller;
    private final JTextField txtId;
    private final JTextField txtName;
    private final JCheckBox chkHasDob;
    private final JDateChooser dateChooser;
    private final JTextArea txtTitle;
    private final JTable tableAuthors;
    private final DefaultTableModel tableModel;

    private List<AuthorModel> authors;
    private AuthorModel selectedAuthor;

    public AuthorDialog(JFrame owner) {
        super(owner, "Quản lý tác giả", true);
        controller = new AuthorController();

        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        AppTheme.applyWindowIcon(this);
        setSize(720, 520);
        setMinimumSize(new Dimension(600, 420));
        setLocationRelativeTo(owner);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(AppTheme.BG);
        root.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel formWrapper = AppTheme.createCardPanel();
        formWrapper.setLayout(new BorderLayout(0, 8));
        formWrapper.add(AppTheme.createSectionTitle("Thông tin tác giả"), BorderLayout.NORTH);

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
        AppTheme.setPlaceholder(txtName, "Nhập tên tác giả");
        dateChooser = new JDateChooser();
        dateChooser.setPreferredSize(new Dimension(180, 30));
        dateChooser.setDateFormatString(DateFormatConstant.dateVi);
        dateChooser.setLocale(new Locale("vi"));
        dateChooser.setEnabled(false);
        chkHasDob = new JCheckBox();
        chkHasDob.setToolTipText("Có ngày sinh");
        chkHasDob.addActionListener(e -> dateChooser.setEnabled(chkHasDob.isSelected()));
        JPanel dobPanel = new JPanel(new BorderLayout(4, 0));
        dobPanel.setOpaque(false);
        chkHasDob.setOpaque(false);
        dobPanel.add(chkHasDob, BorderLayout.WEST);
        dobPanel.add(dateChooser, BorderLayout.CENTER);
        txtTitle = new JTextArea(3, 20);
        txtTitle.setLineWrap(true);
        txtTitle.setWrapStyleWord(true);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        form.add(new JLabel("Mã:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 0.3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(txtId, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        form.add(new JLabel("Ngày sinh:"), gbc);
        gbc.gridx = 3;
        gbc.weightx = 0.7;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(dobPanel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        form.add(new JLabel("Tên tác giả:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(txtName, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.fill = GridBagConstraints.NONE;
        form.add(new JLabel("Tiểu sử:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        form.add(new JScrollPane(txtTitle), gbc);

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

        btnAdd.addActionListener(e -> addAuthor());
        btnEdit.addActionListener(e -> editAuthor());
        btnDelete.addActionListener(e -> deleteAuthor());
        btnClear.addActionListener(e -> clearForm());

        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);
        formWrapper.add(btnPanel, BorderLayout.SOUTH);

        root.add(formWrapper, BorderLayout.NORTH);

        String[] columns = {"Mã", "Tên tác giả", "Ngày sinh", "Tiểu sử"};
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

        tableAuthors = new JTable(tableModel);
        AppTheme.styleTable(tableAuthors);
        tableAuthors.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableAuthors.setAutoCreateRowSorter(true);
        tableAuthors.setFillsViewportHeight(true);
        tableAuthors.getColumnModel().getColumn(0).setPreferredWidth(50);
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        tableAuthors.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tableAuthors.getColumnModel().getColumn(1).setPreferredWidth(180);
        tableAuthors.getColumnModel().getColumn(2).setPreferredWidth(100);
        tableAuthors.getColumnModel().getColumn(3).setPreferredWidth(260);

        tableAuthors.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }
            int viewRow = tableAuthors.getSelectedRow();
            if (viewRow >= 0) {
                int modelRow = tableAuthors.convertRowIndexToModel(viewRow);
                selectedAuthor = authors.get(modelRow);
                fillForm(selectedAuthor);
            }
        });

        root.add(AppTheme.wrapTable(tableAuthors), BorderLayout.CENTER);
        setContentPane(root);

        loadAuthors();
    }

    private void loadAuthors() {
        tableAuthors.clearSelection();
        selectedAuthor = null;
        tableModel.setRowCount(0);
        authors = controller.getAuthors();
        for (AuthorModel author : authors) {
            tableModel.addRow(new Object[]{
                    author.getId(),
                    author.getName(),
                    author.getDob(),
                    author.getTitle()
            });
        }
    }

    private void fillForm(AuthorModel author) {
        txtId.setText(String.valueOf(author.getId()));
        txtName.setText(author.getName());
        txtTitle.setText(author.getTitle());
        if (author.getDob() == null || author.getDob().isEmpty()) {
            chkHasDob.setSelected(false);
            dateChooser.setEnabled(false);
        } else {
            try {
                Date date = new SimpleDateFormat(DateFormatConstant.dateVi).parse(author.getDob());
                dateChooser.setDate(date);
                chkHasDob.setSelected(true);
                dateChooser.setEnabled(true);
            } catch (ParseException e) {
                chkHasDob.setSelected(false);
                dateChooser.setEnabled(false);
            }
        }
    }

    private String getFormattedDob() {
        if (!chkHasDob.isSelected()) {
            return "";
        }
        Date selectedDate = dateChooser.getDate();
        if (selectedDate == null) {
            return "";
        }
        return new SimpleDateFormat(DateFormatConstant.dateDB).format(selectedDate);
    }

    private void clearForm() {
        tableAuthors.clearSelection();
        selectedAuthor = null;
        txtId.setText("");
        txtName.setText("");
        txtTitle.setText("");
        chkHasDob.setSelected(false);
        dateChooser.setEnabled(false);
        dateChooser.setDate(new Date());
    }

    private void addAuthor() {
        if (selectedAuthor != null) {
            JOptionPane.showMessageDialog(this, StringConstants.clearToAddAuthor);
            return;
        }
        String name = txtName.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, StringConstants.authorNameEmpty);
            return;
        }
        AuthorModel author = new AuthorModel(null, name, getFormattedDob(), txtTitle.getText().trim());
        if (controller.isSuccessAdd(author)) {
            loadAuthors();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, StringConstants.connectError, "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editAuthor() {
        if (selectedAuthor == null) {
            JOptionPane.showMessageDialog(this, StringConstants.selectAuthorFirst);
            return;
        }
        String name = txtName.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, StringConstants.authorNameEmpty);
            return;
        }
        AuthorModel author = new AuthorModel(selectedAuthor.getId(), name, getFormattedDob(), txtTitle.getText().trim());
        if (controller.isSuccessEdit(author)) {
            loadAuthors();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, StringConstants.connectError, "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteAuthor() {
        if (selectedAuthor == null) {
            JOptionPane.showMessageDialog(this, StringConstants.selectAuthorFirst);
            return;
        }
        if (WarningDialog.confirm(this, StringConstants.confirmDeleteAuthor)) {
            if (controller.isRemoveAuthor(selectedAuthor.getId())) {
                loadAuthors();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, StringConstants.authorInUse, "Không thể xoá", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}
