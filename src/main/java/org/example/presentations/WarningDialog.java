package org.example.presentations;

import javax.swing.*;
import java.awt.*;

public class WarningDialog {
    public static boolean confirm(Component parent, String message) {
        Object[] options = {"Đồng ý", "Huỷ"};
        int answer = JOptionPane.showOptionDialog(
                parent,
                message,
                "Xác nhận",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE,
                null,
                options,
                options[1]);
        return answer == JOptionPane.YES_OPTION;
    }
}
