package org.example.presentations.BookScreen;

import org.example.common.AppTheme;
import org.example.common.Session;
import org.example.common.constants.StringConstants;
import org.example.config.ISBNGenerator;
import org.example.models.AuthorModel;
import org.example.models.BookModel;
import org.example.models.DetailBookModel;
import org.example.models.GenreModel;
import org.example.models.PublisherModel;
import org.example.models.UserModel;
import org.example.presentations.AuthorScreen.AuthorDialog;
import org.example.presentations.GenreScreen.GenreDialog;
import org.example.presentations.LoginScreen.LoginFrame;
import org.example.presentations.PublisherScreen.PublisherDialog;
import org.example.presentations.UserScreen.UserDialog;
import org.example.presentations.WarningDialog;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.NumberFormatter;
import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.util.Calendar;
import java.util.List;

public class BookFrame extends JFrame {
    private final BookController controller;
    private final boolean isAdmin;

    private JTable tableBook;
    private DefaultTableModel tableModel;

    private JTextField txtSearch;
    private JComboBox<GenreModel> cbFilterGenre;
    private JComboBox<PublisherModel> cbFilterPublisher;
    private JTextField txtMinPrice;
    private JTextField txtMaxPrice;

    private JLabel lblIdValue;
    private JTextField txtIsbn;
    private JTextField txtName;
    private JComboBox<AuthorModel> cbAuthor;
    private JComboBox<GenreModel> cbGenre;
    private JComboBox<PublisherModel> cbPublisher;
    private JSpinner spYear;
    private JSpinner spQuantity;
    private JFormattedTextField txtPrice;
    private JTextArea txtTitle;

    private List<DetailBookModel> books;
    private DetailBookModel selectedBook;
    private final int currentYear;

    public BookFrame() {
        controller = new BookController();
        UserModel user = Session.currentUser;
        isAdmin = user != null && user.isAdmin();
        currentYear = Calendar.getInstance().get(Calendar.YEAR);

        setTitle("Quản lý sách");
        AppTheme.applyWindowIcon(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(isAdmin ? 1240 : 1020, 700);
        setMinimumSize(new Dimension(940, 540));
        setLocationRelativeTo(null);

        setJMenuBar(buildMenuBar());

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(AppTheme.BG);
        root.add(buildHeader(user), BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout(12, 12));
        body.setBackground(AppTheme.BG);
        body.setBorder(new EmptyBorder(12, 14, 14, 14));
        body.add(buildCenterPanel(), BorderLayout.CENTER);
        if (isAdmin) {
            body.add(buildFormPanel(), BorderLayout.EAST);
        }
        root.add(body, BorderLayout.CENTER);

        setContentPane(root);

        loadFilterComboBoxes();
        if (isAdmin) {
            loadFormComboBoxes();
        }
        applyFilter();
    }

    private JMenuBar buildMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuSystem = new JMenu("Hệ thống");
        JMenuItem miExport = new JMenuItem("Xuất Excel (CSV)");
        miExport.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_E, InputEvent.CTRL_DOWN_MASK));
        miExport.addActionListener(e -> exportToCsv());

        JMenuItem miLogout = new JMenuItem("Đăng xuất");
        miLogout.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_L, InputEvent.CTRL_DOWN_MASK));
        miLogout.addActionListener(e -> logout());

        JMenuItem miExit = new JMenuItem("Thoát");
        miExit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        miExit.addActionListener(e -> System.exit(0));

        menuSystem.add(miExport);
        menuSystem.add(miLogout);
        menuSystem.addSeparator();
        menuSystem.add(miExit);
        menuBar.add(menuSystem);

        if (isAdmin) {
            JMenu menuManage = new JMenu("Quản lý");

            JMenuItem miAuthors = new JMenuItem("Tác giả");
            miAuthors.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_1, InputEvent.CTRL_DOWN_MASK));
            miAuthors.addActionListener(e -> openAuthorDialog());

            JMenuItem miGenres = new JMenuItem("Thể loại");
            miGenres.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_2, InputEvent.CTRL_DOWN_MASK));
            miGenres.addActionListener(e -> openGenreDialog());

            JMenuItem miPublishers = new JMenuItem("Nhà xuất bản");
            miPublishers.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_3, InputEvent.CTRL_DOWN_MASK));
            miPublishers.addActionListener(e -> openPublisherDialog());

            JMenuItem miUsers = new JMenuItem("Tài khoản");
            miUsers.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_4, InputEvent.CTRL_DOWN_MASK));
            miUsers.addActionListener(e -> openUserDialog());

            menuManage.add(miAuthors);
            menuManage.add(miGenres);
            menuManage.add(miPublishers);
            menuManage.addSeparator();
            menuManage.add(miUsers);
            menuBar.add(menuManage);
        }

        JMenu menuTools = new JMenu("Công cụ");

        JMenuItem miFind = new JMenuItem("Tìm kiếm");
        miFind.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F, InputEvent.CTRL_DOWN_MASK));
        miFind.addActionListener(e -> txtSearch.requestFocusInWindow());

        JMenuItem miReload = new JMenuItem("Tải lại");
        miReload.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F5, 0));
        miReload.addActionListener(e -> resetFilter());

        menuTools.add(miFind);
        menuTools.add(miReload);
        menuBar.add(menuTools);

        return menuBar;
    }

    private JPanel buildHeader(UserModel user) {
        JPanel header = new JPanel(new BorderLayout(10, 0));
        header.setBackground(AppTheme.PRIMARY);
        header.setBorder(new EmptyBorder(10, 16, 10, 16));

        JLabel lblBrand = new JLabel("QUẢN LÝ SÁCH");
        Icon logo = AppTheme.getScaledIcon(32, 32);
        if (logo != null) {
            lblBrand.setIcon(logo);
            lblBrand.setIconTextGap(10);
        }
        lblBrand.setFont(lblBrand.getFont().deriveFont(Font.BOLD, 16f));
        lblBrand.setForeground(Color.WHITE);
        header.add(lblBrand, BorderLayout.WEST);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        rightPanel.setOpaque(false);

        String displayName = user != null ? user.fullName : "";
        String roleText = isAdmin ? "Quản trị viên" : "Nhân viên";
        JLabel lblWelcome = new JLabel("Xin chào, " + displayName + " (" + roleText + ")");
        lblWelcome.setFont(lblWelcome.getFont().deriveFont(Font.PLAIN, 13f));
        lblWelcome.setForeground(Color.WHITE);
        rightPanel.add(lblWelcome);

        JButton btnLogout = new JButton("Đăng xuất");
        btnLogout.setPreferredSize(new Dimension(96, 30));
        AppTheme.styleHeaderButton(btnLogout);
        btnLogout.addActionListener(e -> logout());
        rightPanel.add(btnLogout);

        header.add(rightPanel, BorderLayout.EAST);
        return header;
    }

    private JPanel buildCenterPanel() {
        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setOpaque(false);

        JPanel filterCard = AppTheme.createCardPanel();
        filterCard.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 5, 4, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel lblKeyword = new JLabel("Từ khoá");
        lblKeyword.setForeground(AppTheme.TEXT_MUTED);
        filterCard.add(lblKeyword, gbc);

        txtSearch = new JTextField();
        txtSearch.setPreferredSize(new Dimension(180, 30));
        AppTheme.setPlaceholder(txtSearch, "Nhập tên sách hoặc ISBN...");
        txtSearch.addActionListener(e -> applyFilter());
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        filterCard.add(txtSearch, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel lblGenreFilter = new JLabel("Thể loại");
        lblGenreFilter.setForeground(AppTheme.TEXT_MUTED);
        filterCard.add(lblGenreFilter, gbc);

        cbFilterGenre = new JComboBox<>();
        cbFilterGenre.setPreferredSize(new Dimension(145, 30));
        gbc.gridx = 3;
        gbc.weightx = 0.35;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        filterCard.add(cbFilterGenre, gbc);

        gbc.gridx = 4;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel lblPubFilter = new JLabel("NXB");
        lblPubFilter.setForeground(AppTheme.TEXT_MUTED);
        filterCard.add(lblPubFilter, gbc);

        cbFilterPublisher = new JComboBox<>();
        cbFilterPublisher.setPreferredSize(new Dimension(150, 30));
        gbc.gridx = 5;
        gbc.weightx = 0.35;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        filterCard.add(cbFilterPublisher, gbc);

        JPanel priceRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        priceRow.setOpaque(false);
        JLabel lblPriceFrom = new JLabel("Giá:");
        lblPriceFrom.setForeground(AppTheme.TEXT_MUTED);
        priceRow.add(lblPriceFrom);
        txtMinPrice = new JTextField(10);
        txtMinPrice.setPreferredSize(new Dimension(105, 30));
        AppTheme.setPlaceholder(txtMinPrice, "Tối thiểu");
        txtMinPrice.addActionListener(e -> applyFilter());
        priceRow.add(txtMinPrice);
        JLabel lblTo = new JLabel("–");
        lblTo.setForeground(AppTheme.TEXT_MUTED);
        priceRow.add(lblTo);
        txtMaxPrice = new JTextField(10);
        txtMaxPrice.setPreferredSize(new Dimension(105, 30));
        AppTheme.setPlaceholder(txtMaxPrice, "Tối đa");
        txtMaxPrice.addActionListener(e -> applyFilter());
        priceRow.add(txtMaxPrice);

        JButton btnFilter = new JButton("Lọc / Tìm");
        btnFilter.setPreferredSize(new Dimension(92, 30));
        AppTheme.stylePrimaryButton(btnFilter);
        btnFilter.addActionListener(e -> applyFilter());

        JButton btnReset = new JButton("Đặt lại");
        btnReset.setPreferredSize(new Dimension(78, 30));
        AppTheme.styleSecondaryButton(btnReset);
        btnReset.addActionListener(e -> resetFilter());

        priceRow.add(Box.createHorizontalStrut(4));
        priceRow.add(btnFilter);
        priceRow.add(btnReset);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 6;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        filterCard.add(priceRow, gbc);

        center.add(filterCard, BorderLayout.NORTH);

        String[] columns = {"ISBN", "Tên sách", "Tác giả", "Thể loại", "Nhà xuất bản", "Năm XB", "Số lượng", "Giá bán"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 5 || columnIndex == 6 || columnIndex == 7) {
                    return Integer.class;
                }
                return String.class;
            }
        };

        tableBook = new JTable(tableModel);
        AppTheme.styleTable(tableBook);
        tableBook.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableBook.setAutoCreateRowSorter(true);
        tableBook.setFillsViewportHeight(true);

        DecimalFormat priceFormat = new DecimalFormat("#,##0");
        DefaultTableCellRenderer priceRenderer = new DefaultTableCellRenderer() {
            @Override
            protected void setValue(Object value) {
                if (value instanceof Number) {
                    setText(priceFormat.format(value));
                } else {
                    super.setValue(value);
                }
            }
        };
        priceRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
        tableBook.getColumnModel().getColumn(7).setCellRenderer(priceRenderer);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        tableBook.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);
        tableBook.getColumnModel().getColumn(6).setCellRenderer(centerRenderer);

        tableBook.getColumnModel().getColumn(0).setPreferredWidth(112);
        tableBook.getColumnModel().getColumn(1).setPreferredWidth(195);
        tableBook.getColumnModel().getColumn(2).setPreferredWidth(125);
        tableBook.getColumnModel().getColumn(3).setPreferredWidth(105);
        tableBook.getColumnModel().getColumn(4).setPreferredWidth(115);
        tableBook.getColumnModel().getColumn(5).setPreferredWidth(60);
        tableBook.getColumnModel().getColumn(6).setPreferredWidth(65);
        tableBook.getColumnModel().getColumn(7).setPreferredWidth(85);

        tableBook.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting() || !isAdmin) {
                return;
            }
            int viewRow = tableBook.getSelectedRow();
            if (viewRow >= 0) {
                int modelRow = tableBook.convertRowIndexToModel(viewRow);
                selectedBook = books.get(modelRow);
                fillForm(selectedBook);
            }
        });

        center.add(AppTheme.wrapTable(tableBook), BorderLayout.CENTER);
        return center;
    }

    private JPanel buildFormPanel() {
        JPanel wrapper = AppTheme.createCardPanel();
        wrapper.setLayout(new BorderLayout(0, 10));
        wrapper.setPreferredSize(new Dimension(360, 0));

        wrapper.add(AppTheme.createSectionTitle("Thông tin sách"), BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 4, 5, 4);
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel lblId = new JLabel("Mã sách");
        lblId.setForeground(AppTheme.TEXT_MUTED);
        form.add(lblId, gbc);
        lblIdValue = new JLabel("");
        lblIdValue.setFont(lblIdValue.getFont().deriveFont(Font.BOLD));
        lblIdValue.setForeground(AppTheme.PRIMARY);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(lblIdValue, gbc);
        row++;

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel lblIsbn = new JLabel("ISBN");
        lblIsbn.setForeground(AppTheme.TEXT_MUTED);
        form.add(lblIsbn, gbc);
        txtIsbn = new JTextField();
        txtIsbn.setPreferredSize(new Dimension(140, 30));
        AppTheme.setPlaceholder(txtIsbn, "13 chữ số");
        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(txtIsbn, gbc);
        JButton btnGenerate = new JButton("Tạo mã");
        btnGenerate.setPreferredSize(new Dimension(78, 30));
        AppTheme.styleSecondaryButton(btnGenerate);
        btnGenerate.addActionListener(e -> txtIsbn.setText(ISBNGenerator.generateISBN()));
        gbc.gridx = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        form.add(btnGenerate, gbc);
        row++;

        txtName = new JTextField();
        txtName.setPreferredSize(new Dimension(180, 30));
        AppTheme.setPlaceholder(txtName, "Nhập tên sách");
        addFormRow(form, gbc, row++, "Tên sách", txtName);

        cbAuthor = new JComboBox<>();
        cbAuthor.setPreferredSize(new Dimension(180, 30));
        addFormRow(form, gbc, row++, "Tác giả", cbAuthor);

        cbGenre = new JComboBox<>();
        cbGenre.setPreferredSize(new Dimension(180, 30));
        addFormRow(form, gbc, row++, "Thể loại", cbGenre);

        cbPublisher = new JComboBox<>();
        cbPublisher.setPreferredSize(new Dimension(180, 30));
        addFormRow(form, gbc, row++, "Nhà xuất bản", cbPublisher);

        SpinnerModel yearModel = new SpinnerNumberModel(currentYear, currentYear - 100, currentYear + 100, 1);
        spYear = new JSpinner(yearModel);
        spYear.setPreferredSize(new Dimension(180, 30));
        spYear.setEditor(new JSpinner.NumberEditor(spYear, "0000"));
        addFormRow(form, gbc, row++, "Năm XB", spYear);

        spQuantity = new JSpinner(new SpinnerNumberModel(0, 0, 100000, 1));
        spQuantity.setPreferredSize(new Dimension(180, 30));
        addFormRow(form, gbc, row++, "Số lượng", spQuantity);

        NumberFormatter numberFormatter = new NumberFormatter(new DecimalFormat("#,##0"));
        numberFormatter.setAllowsInvalid(true);
        txtPrice = new JFormattedTextField();
        txtPrice.setPreferredSize(new Dimension(180, 30));
        AppTheme.setPlaceholder(txtPrice, "0");
        txtPrice.setFormatterFactory(new DefaultFormatterFactory(numberFormatter));
        addFormRow(form, gbc, row++, "Giá bán", txtPrice);

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.fill = GridBagConstraints.NONE;
        JLabel lblDesc = new JLabel("Mô tả");
        lblDesc.setForeground(AppTheme.TEXT_MUTED);
        form.add(lblDesc, gbc);

        txtTitle = new JTextArea(4, 20);
        txtTitle.setLineWrap(true);
        txtTitle.setWrapStyleWord(true);
        JScrollPane titleScroll = new JScrollPane(txtTitle);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        form.add(titleScroll, gbc);

        wrapper.add(form, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 4));
        btnPanel.setOpaque(false);
        JButton btnAdd = new JButton("Thêm");
        JButton btnEdit = new JButton("Sửa");
        JButton btnDelete = new JButton("Xoá");
        JButton btnClear = new JButton("Làm mới");

        btnAdd.setPreferredSize(new Dimension(74, 32));
        btnEdit.setPreferredSize(new Dimension(70, 32));
        btnDelete.setPreferredSize(new Dimension(70, 32));
        btnClear.setPreferredSize(new Dimension(84, 32));

        AppTheme.stylePrimaryButton(btnAdd);
        AppTheme.styleSecondaryButton(btnEdit);
        AppTheme.styleDangerButton(btnDelete);
        AppTheme.styleSecondaryButton(btnClear);

        btnAdd.addActionListener(e -> addBook());
        btnEdit.addActionListener(e -> editBook());
        btnDelete.addActionListener(e -> deleteBook());
        btnClear.addActionListener(e -> clearForm());

        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);

        wrapper.add(btnPanel, BorderLayout.SOUTH);
        return wrapper;
    }

    private void addFormRow(JPanel form, GridBagConstraints gbc, int row, String label, JComponent field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.NONE;
        JLabel lbl = new JLabel(label);
        lbl.setForeground(AppTheme.TEXT_MUTED);
        form.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(field, gbc);
    }

    private void loadFilterComboBoxes() {
        GenreModel currentGenre = (GenreModel) cbFilterGenre.getSelectedItem();
        Integer prevGenreId = currentGenre != null ? currentGenre.id : null;
        cbFilterGenre.removeAllItems();
        cbFilterGenre.addItem(new GenreModel(null, "-- Tất cả --"));
        List<GenreModel> genres = controller.getGenres();
        for (GenreModel genre : genres) {
            cbFilterGenre.addItem(genre);
            if (prevGenreId != null && prevGenreId.equals(genre.id)) {
                cbFilterGenre.setSelectedItem(genre);
            }
        }

        PublisherModel currentPublisher = (PublisherModel) cbFilterPublisher.getSelectedItem();
        Integer prevPublisherId = currentPublisher != null ? currentPublisher.id : null;
        cbFilterPublisher.removeAllItems();
        cbFilterPublisher.addItem(new PublisherModel(null, "-- Tất cả --"));
        List<PublisherModel> publishers = controller.getPublishers();
        for (PublisherModel publisher : publishers) {
            cbFilterPublisher.addItem(publisher);
            if (prevPublisherId != null && prevPublisherId.equals(publisher.id)) {
                cbFilterPublisher.setSelectedItem(publisher);
            }
        }
    }

    private void loadFormComboBoxes() {
        cbAuthor.removeAllItems();
        cbAuthor.addItem(new AuthorModel(null, "-- Chọn tác giả --"));
        List<AuthorModel> authors = controller.getAuthors();
        for (AuthorModel author : authors) {
            cbAuthor.addItem(author);
        }

        cbGenre.removeAllItems();
        cbGenre.addItem(new GenreModel(null, "-- Chọn thể loại --"));
        List<GenreModel> genres = controller.getGenres();
        for (GenreModel genre : genres) {
            cbGenre.addItem(genre);
        }

        cbPublisher.removeAllItems();
        cbPublisher.addItem(new PublisherModel(null, "-- Chọn NXB --"));
        List<PublisherModel> publishers = controller.getPublishers();
        for (PublisherModel publisher : publishers) {
            cbPublisher.addItem(publisher);
        }
    }

    private Integer parseOptionalPrice(String text) {
        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return null;
        }
        String clean = trimmed.replace(",", "").replace(".", "");
        return Integer.parseInt(clean);
    }

    private void applyFilter() {
        Integer minPrice = null;
        Integer maxPrice = null;
        try {
            minPrice = parseOptionalPrice(txtMinPrice.getText());
            maxPrice = parseOptionalPrice(txtMaxPrice.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, StringConstants.priceRangeInvalid);
            return;
        }
        if ((minPrice != null && minPrice < 0) || (maxPrice != null && maxPrice < 0)
                || (minPrice != null && maxPrice != null && minPrice > maxPrice)) {
            JOptionPane.showMessageDialog(this, StringConstants.priceRangeInvalid);
            return;
        }

        String keyword = txtSearch.getText().trim();
        GenreModel filterGenre = (GenreModel) cbFilterGenre.getSelectedItem();
        PublisherModel filterPublisher = (PublisherModel) cbFilterPublisher.getSelectedItem();
        Integer genreId = filterGenre != null ? filterGenre.id : null;
        Integer publisherId = filterPublisher != null ? filterPublisher.id : null;

        tableBook.clearSelection();
        selectedBook = null;
        tableModel.setRowCount(0);
        books = controller.getBooks(keyword, genreId, publisherId, minPrice, maxPrice);
        for (DetailBookModel book : books) {
            String authorName = book.getAuthorModel().getId() == 0 ? "" : book.getAuthorModel().getName();
            String genreName = book.getGenre().id == 0 ? "" : book.getGenre().name;
            String publisherName = book.getPublisher().id == 0 ? "" : book.getPublisher().name;
            tableModel.addRow(new Object[]{
                    book.getIsbn(),
                    book.getName(),
                    authorName,
                    genreName,
                    publisherName,
                    book.getYearPublish(),
                    book.getQuantity(),
                    book.getSellPricing()
            });
        }
    }

    private void resetFilter() {
        txtSearch.setText("");
        txtMinPrice.setText("");
        txtMaxPrice.setText("");
        if (cbFilterGenre.getItemCount() > 0) {
            cbFilterGenre.setSelectedIndex(0);
        }
        if (cbFilterPublisher.getItemCount() > 0) {
            cbFilterPublisher.setSelectedIndex(0);
        }
        applyFilter();
    }

    private void refreshAll() {
        loadFilterComboBoxes();
        if (isAdmin) {
            loadFormComboBoxes();
            clearForm();
        }
        applyFilter();
    }

    private void openAuthorDialog() {
        new AuthorDialog(this).setVisible(true);
        refreshAll();
    }

    private void openGenreDialog() {
        new GenreDialog(this).setVisible(true);
        refreshAll();
    }

    private void openPublisherDialog() {
        new PublisherDialog(this).setVisible(true);
        refreshAll();
    }

    private void openUserDialog() {
        new UserDialog(this).setVisible(true);
    }

    private void fillForm(DetailBookModel book) {
        lblIdValue.setText(String.valueOf(book.getIDBook()));
        txtIsbn.setText(book.getIsbn());
        txtName.setText(book.getName());
        txtTitle.setText(book.getBookTitle());
        spYear.setValue(book.getYearPublish());
        spQuantity.setValue(book.getQuantity());
        txtPrice.setValue(book.getSellPricing());

        selectAuthor(book.getAuthorModel().getId());
        selectGenre(book.getGenre().id);
        selectPublisher(book.getPublisher().id);
    }

    private void selectAuthor(Integer id) {
        cbAuthor.setSelectedIndex(0);
        if (id == null) {
            return;
        }
        for (int i = 1; i < cbAuthor.getItemCount(); i++) {
            AuthorModel item = cbAuthor.getItemAt(i);
            if (id.equals(item.getId())) {
                cbAuthor.setSelectedIndex(i);
                return;
            }
        }
    }

    private void selectGenre(Integer id) {
        cbGenre.setSelectedIndex(0);
        if (id == null) {
            return;
        }
        for (int i = 1; i < cbGenre.getItemCount(); i++) {
            GenreModel item = cbGenre.getItemAt(i);
            if (id.equals(item.id)) {
                cbGenre.setSelectedIndex(i);
                return;
            }
        }
    }

    private void selectPublisher(Integer id) {
        cbPublisher.setSelectedIndex(0);
        if (id == null) {
            return;
        }
        for (int i = 1; i < cbPublisher.getItemCount(); i++) {
            PublisherModel item = cbPublisher.getItemAt(i);
            if (id.equals(item.id)) {
                cbPublisher.setSelectedIndex(i);
                return;
            }
        }
    }

    private void clearForm() {
        tableBook.clearSelection();
        selectedBook = null;
        lblIdValue.setText("");
        txtIsbn.setText("");
        txtName.setText("");
        txtTitle.setText("");
        txtPrice.setValue(null);
        txtPrice.setText("");
        spYear.setValue(currentYear);
        spQuantity.setValue(0);
        if (cbAuthor.getItemCount() > 0) {
            cbAuthor.setSelectedIndex(0);
        }
        if (cbGenre.getItemCount() > 0) {
            cbGenre.setSelectedIndex(0);
        }
        if (cbPublisher.getItemCount() > 0) {
            cbPublisher.setSelectedIndex(0);
        }
    }

    private BookModel buildAndValidateBook(Integer excludeId) {
        String name = txtName.getText().trim();
        String isbn = txtIsbn.getText().trim();
        String title = txtTitle.getText().trim();
        int year = (Integer) spYear.getValue();
        int quantity = (Integer) spQuantity.getValue();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, StringConstants.bookNameEmpty);
            return null;
        }
        if (!isbn.matches("\\d{13}")) {
            JOptionPane.showMessageDialog(this, StringConstants.isbnInvalid);
            return null;
        }
        AuthorModel author = (AuthorModel) cbAuthor.getSelectedItem();
        if (author == null || author.getId() == null) {
            JOptionPane.showMessageDialog(this, StringConstants.authorRequired);
            return null;
        }
        GenreModel genre = (GenreModel) cbGenre.getSelectedItem();
        if (genre == null || genre.id == null) {
            JOptionPane.showMessageDialog(this, StringConstants.genreRequired);
            return null;
        }
        PublisherModel publisher = (PublisherModel) cbPublisher.getSelectedItem();
        if (publisher == null || publisher.id == null) {
            JOptionPane.showMessageDialog(this, StringConstants.publisherRequired);
            return null;
        }
        if (quantity < 0) {
            JOptionPane.showMessageDialog(this, StringConstants.quantityInvalid);
            return null;
        }

        String rawPrice = txtPrice.getText().trim();
        int price = 0;
        if (!rawPrice.isEmpty()) {
            if (rawPrice.startsWith("-")) {
                JOptionPane.showMessageDialog(this, StringConstants.priceInvalid);
                return null;
            }
            String digitsOnly = rawPrice.replaceAll("[^0-9]", "");
            if (digitsOnly.isEmpty()) {
                JOptionPane.showMessageDialog(this, StringConstants.priceInvalid);
                return null;
            }
            try {
                price = Integer.parseInt(digitsOnly);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, StringConstants.priceInvalid);
                return null;
            }
        }

        if (controller.isIsbnExist(isbn, excludeId)) {
            JOptionPane.showMessageDialog(this, StringConstants.isbnExist);
            return null;
        }

        return new BookModel(name, isbn, title, year, publisher.id, genre.id, author.getId(), excludeId, price, quantity);
    }

    private void addBook() {
        if (selectedBook != null) {
            JOptionPane.showMessageDialog(this, StringConstants.clearToAddBook);
            return;
        }
        BookModel book = buildAndValidateBook(null);
        if (book == null) {
            return;
        }
        if (controller.addBook(book)) {
            applyFilter();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, StringConstants.connectError, "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editBook() {
        if (selectedBook == null) {
            JOptionPane.showMessageDialog(this, StringConstants.selectBookFirst);
            return;
        }
        BookModel book = buildAndValidateBook(selectedBook.getIDBook());
        if (book == null) {
            return;
        }
        if (controller.editBook(book)) {
            applyFilter();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, StringConstants.connectError, "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteBook() {
        if (selectedBook == null) {
            JOptionPane.showMessageDialog(this, StringConstants.selectBookFirst);
            return;
        }
        if (WarningDialog.confirm(this, StringConstants.confirmDeleteBook)) {
            if (controller.removeBook(selectedBook.getIDBook())) {
                applyFilter();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, StringConstants.connectError, "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void exportToCsv() {
        if (books == null || books.isEmpty()) {
            JOptionPane.showMessageDialog(this, StringConstants.exportEmpty);
            return;
        }
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Xuất danh sách sách ra Excel (CSV)");
        chooser.setFileFilter(new FileNameExtensionFilter("CSV File (*.csv)", "csv"));
        chooser.setSelectedFile(new File("danh_sach_sach.csv"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".csv")) {
            file = new File(file.getAbsolutePath() + ".csv");
        }
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            writer.write('\uFEFF');
            writer.write("ISBN,Tên sách,Tác giả,Thể loại,Nhà xuất bản,Năm XB,Số lượng,Giá bán,Mô tả");
            writer.newLine();
            for (DetailBookModel book : books) {
                String authorName = book.getAuthorModel().getId() == 0 ? "" : book.getAuthorModel().getName();
                String genreName = book.getGenre().id == 0 ? "" : book.getGenre().name;
                String publisherName = book.getPublisher().id == 0 ? "" : book.getPublisher().name;
                String line = csvCell(book.getIsbn()) + ","
                        + csvCell(book.getName()) + ","
                        + csvCell(authorName) + ","
                        + csvCell(genreName) + ","
                        + csvCell(publisherName) + ","
                        + book.getYearPublish() + ","
                        + book.getQuantity() + ","
                        + book.getSellPricing() + ","
                        + csvCell(book.getBookTitle());
                writer.write(line);
                writer.newLine();
            }
            JOptionPane.showMessageDialog(this, StringConstants.exportSuccess + "\n" + file.getAbsolutePath());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, StringConstants.connectError, "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String csvCell(String value) {
        if (value == null) {
            return "\"\"";
        }
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    private void logout() {
        if (WarningDialog.confirm(this, StringConstants.confirmLogout)) {
            Session.currentUser = null;
            dispose();
            new LoginFrame().setVisible(true);
        }
    }
}
