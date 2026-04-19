package traffic_offense_system;

import java.awt.*;
import javax.swing.*;

public class Theme {

    // 🎨 COLORS (your palette)
    public static final Color BACKGROUND = new Color(249, 248, 246); // #F9F8F6
    public static final Color CARD = new Color(217, 207, 199);       // #D9CFC7
    public static final Color BUTTON = new Color(201, 181, 156);     // #C9B59C
    public static final Color HOVER = new Color(217, 207, 199);

    public static final Color TEXT = Color.BLACK;

    // 🔤 FONTS
    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FIELD_FONT = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 14);

    // 🔘 BUTTON STYLE METHOD
    public static void styleButton(JButton button) {
        button.setFont(BUTTON_FONT);
        button.setBackground(BUTTON);
        button.setForeground(TEXT);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // hover
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(HOVER);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(BUTTON);
            }
        });
    }
}