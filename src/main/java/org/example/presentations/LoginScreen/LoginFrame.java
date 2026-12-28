package org.example.presentations.LoginScreen;

import org.example.common.AppTheme;
import org.example.common.Session;
import org.example.common.constants.StringConstants;
import org.example.models.Authorization;
import org.example.models.UserModel;
import org.example.presentations.BookScreen.BookFrame;
import org.example.usecase.AuthUseCase;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final JTextField txtUsername;
    private final JPasswordField txtPassword;
    private final AuthUseCase authUseCase;

    public LoginFrame() {
        authUseCase = new AuthUseCase();

        setTitle("Đăng nhập");
        AppTheme.applyWindowIcon(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 440);
        setMinimumSize(new Dimension(380, 400));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(AppTheme.BG);
        root.setBorder(new EmptyBorder(20, 24, 20, 24));

        JPanel card = new JPanel(new BorderLayout(0, 18));
        card.setBackground(AppTheme.CARD_BG);
        card.setBorder(new CompoundBorder(
                new LineBorder(AppTheme.BORDER_COLOR),
                new EmptyBorder(26, 30, 26, 30)));
        card.setPreferredSize(new Dimension(350, 360));

        JPanel topPanel = new JPanel(new BorderLayout(0, 8));
        topPanel.setOpaque(false);

        Icon logoIcon = AppTheme.getScaledIcon(68, 68);
        if (logoIcon != null) {
            JLabel lblLogo = new JLabel(logoIcon, SwingConstants.CENTER);
            topPanel.add(lblLogo, BorderLayout.CENTER);
        }

        JPanel titleBox = new JPanel(new GridLayout(2, 1, 0, 2));
        titleBox.setOpaque(false);
        JLabel lblTitle = new JLabel("Quản lý sách", SwingConstants.CENTER);
        lblTitle.setFont(lblTitle.getFont().deriveFont(Font.BOLD, 20f));
        lblTitle.setForeground(AppTheme.PRIMARY);
        JLabel lblSub = new JLabel("Đăng nhập hệ thống", SwingConstants.CENTER);
        lblSub.setFont(lblSub.getFont().deriveFont(Font.PLAIN, 12.5f));
        lblSub.setForeground(AppTheme.TEXT_MUTED);
        titleBox.add(lblTitle);
        titleBox.add(lblSub);
        topPanel.add(titleBox, BorderLayout.SOUTH);

        card.add(topPanel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setOpaque(false);

        JLabel lblUser = new JLabel("Tên đăng nhập");
        lblUser.setFont(lblUser.getFont().deriveFont(Font.BOLD, 12f));
        lblUser.setForeground(AppTheme.TEXT_DARK);
        lblUser.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(lblUser);
        formPanel.add(Box.createVerticalStrut(5));

        txtUsername = new JTextField();
        txtUsername.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        txtUsername.setPreferredSize(new Dimension(280, 34));
        txtUsername.setAlignmentX(Component.LEFT_ALIGNMENT);
        AppTheme.setPlaceholder(txtUsername, "Nhập tên đăng nhập");
        formPanel.add(txtUsername);

        formPanel.add(Box.createVerticalStrut(12));

        JLabel lblPass = new JLabel("Mật khẩu");
        lblPass.setFont(lblPass.getFont().deriveFont(Font.BOLD, 12f));
        lblPass.setForeground(AppTheme.TEXT_DARK);
        lblPass.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(lblPass);
        formPanel.add(Box.createVerticalStrut(5));

        txtPassword = new JPasswordField();
        txtPassword.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        txtPassword.setPreferredSize(new Dimension(280, 34));
        txtPassword.setAlignmentX(Component.LEFT_ALIGNMENT);
        AppTheme.setPlaceholder(txtPassword, "Nhập mật khẩu");
        AppTheme.enablePasswordReveal(txtPassword);
        formPanel.add(txtPassword);

        formPanel.add(Box.createVerticalStrut(20));

        JButton btnLogin = new JButton("Đăng nhập");
        btnLogin.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        btnLogin.setPreferredSize(new Dimension(280, 38));
        btnLogin.setAlignmentX(Component.LEFT_ALIGNMENT);
        AppTheme.stylePrimaryButton(btnLogin);
        btnLogin.addActionListener(e -> handleLogin());
        formPanel.add(btnLogin);

        card.add(formPanel, BorderLayout.CENTER);

        root.add(card);
        setContentPane(root);
        getRootPane().setDefaultButton(btnLogin);
    }

    private void handleLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, StringConstants.loginEmpty, "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        UserModel user = authUseCase.getUser(new Authorization(username, password));
        if (user == null) {
            JOptionPane.showMessageDialog(this, StringConstants.loginFailed, "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
            txtPassword.requestFocus();
            return;
        }
        Session.currentUser = user;
        dispose();
        new BookFrame().setVisible(true);
    }
}
