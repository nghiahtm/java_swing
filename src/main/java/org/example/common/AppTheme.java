package org.example.common;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.FlatLightLaf;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import javax.swing.table.JTableHeader;
import javax.swing.text.JTextComponent;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class AppTheme {
    public static final Color PRIMARY = new Color(22, 68, 122);
    public static final Color PRIMARY_LIGHT = new Color(224, 238, 252);
    public static final Color BG = new Color(241, 245, 249);
    public static final Color CARD_BG = Color.WHITE;
    public static final Color BORDER_COLOR = new Color(226, 232, 240);
    public static final Color TEXT_DARK = new Color(30, 41, 59);
    public static final Color TEXT_MUTED = new Color(100, 116, 139);

    private static BufferedImage cachedIcon;
    private static boolean iconLoaded;

    public static void setup() {
        FlatLightLaf.setup();
        UIManager.put("Button.arc", 8);
        UIManager.put("Component.arc", 8);
        UIManager.put("TextComponent.arc", 8);
        UIManager.put("Component.focusColor", PRIMARY);
        UIManager.put("Component.focusedBorderColor", PRIMARY);
        UIManager.put("ScrollBar.thumbArc", 999);
        UIManager.put("ScrollBar.width", 10);
        UIManager.put("Table.alternateRowColor", new Color(248, 250, 252));
        UIManager.put("Table.showHorizontalLines", true);
        UIManager.put("Table.showVerticalLines", false);
        UIManager.put("Table.intercellSpacing", new Dimension(0, 1));
        UIManager.put("TableHeader.background", new Color(241, 245, 249));
        UIManager.put("TableHeader.foreground", TEXT_DARK);
        UIManager.put("TableHeader.height", 32);
        UIManager.put("MenuBar.background", Color.WHITE);
        UIManager.put("MenuBar.borderColor", BORDER_COLOR);
        UIManager.put("Panel.background", BG);
        UIManager.put("OptionPane.background", CARD_BG);
        UIManager.put("TabbedPane.selectedBackground", CARD_BG);
    }

    public static BufferedImage getAppIcon() {
        if (!iconLoaded) {
            iconLoaded = true;
            try {
                URL url = AppTheme.class.getResource("/images/logo.png");
                if (url != null) {
                    cachedIcon = ImageIO.read(url);
                }
            } catch (IOException ignored) {
            }
        }
        return cachedIcon;
    }

    public static Icon getScaledIcon(int width, int height) {
        BufferedImage source = getAppIcon();
        if (source == null) {
            return null;
        }
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.drawImage(source, x, y, width, height, null);
                g2.dispose();
            }

            @Override
            public int getIconWidth() {
                return width;
            }

            @Override
            public int getIconHeight() {
                return height;
            }
        };
    }

    public static void applyWindowIcon(Window window) {
        BufferedImage source = getAppIcon();
        if (source == null) {
            return;
        }
        int[] sizes = {16, 24, 32, 48, 64, 128};
        List<Image> icons = new ArrayList<>();
        for (int size : sizes) {
            BufferedImage scaled = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = scaled.createGraphics();
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.drawImage(source, 0, 0, size, size, null);
            g2.dispose();
            icons.add(scaled);
        }
        window.setIconImages(icons);
    }

    public static void stylePrimaryButton(JButton btn) {
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.putClientProperty(FlatClientProperties.STYLE,
                "background: #16447A; foreground: #FFFFFF; hoverBackground: #1D569A; pressedBackground: #123663; borderWidth: 0; font: bold; focusWidth: 0");
    }

    public static void styleDangerButton(JButton btn) {
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.putClientProperty(FlatClientProperties.STYLE,
                "background: #DC2626; foreground: #FFFFFF; hoverBackground: #B91C1C; pressedBackground: #991B1B; borderWidth: 0; font: bold; focusWidth: 0");
    }

    public static void styleSecondaryButton(JButton btn) {
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.putClientProperty(FlatClientProperties.STYLE,
                "background: #FFFFFF; foreground: #1E293B; borderColor: #CBD5E1; hoverBackground: #F1F5F9; pressedBackground: #E2E8F0; focusWidth: 0");
    }

    public static void styleHeaderButton(JButton btn) {
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.putClientProperty(FlatClientProperties.STYLE,
                "background: #235A96; foreground: #FFFFFF; hoverBackground: #2C6DB3; pressedBackground: #1B4A7E; borderWidth: 0; focusWidth: 0");
    }

    public static void setPlaceholder(JTextComponent field, String text) {
        field.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, text);
    }

    public static void enablePasswordReveal(JPasswordField field) {
        field.putClientProperty(FlatClientProperties.STYLE, "showRevealButton: true");
    }

    public static JPanel createCardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(CARD_BG);
        panel.setBorder(new CompoundBorder(
                new LineBorder(BORDER_COLOR),
                new EmptyBorder(12, 14, 12, 14)));
        return panel;
    }

    public static JLabel createSectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 13.5f));
        label.setForeground(PRIMARY);
        label.setBorder(new CompoundBorder(
                new MatteBorder(0, 0, 1, 0, BORDER_COLOR),
                new EmptyBorder(0, 0, 6, 0)));
        return label;
    }

    public static void styleTable(JTable table) {
        table.setRowHeight(28);
        table.setSelectionBackground(PRIMARY_LIGHT);
        table.setSelectionForeground(TEXT_DARK);
        table.setGridColor(BORDER_COLOR);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setBackground(CARD_BG);
        table.setForeground(TEXT_DARK);
        JTableHeader header = table.getTableHeader();
        if (header != null) {
            header.setFont(header.getFont().deriveFont(Font.BOLD));
            header.setReorderingAllowed(false);
        }
    }

    public static JScrollPane wrapTable(JTable table) {
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new LineBorder(BORDER_COLOR));
        scroll.getViewport().setBackground(CARD_BG);
        return scroll;
    }
}
