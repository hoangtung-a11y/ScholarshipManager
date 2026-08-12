package ui;

import javax.swing.*;
import java.awt.*;

public class Header extends JPanel {

    private final JLabel titleLabel;

    public Header(String initialTitle) {
        setPreferredSize(new Dimension(0, AppTheme.HEADER_H));
        setBackground(AppTheme.CARD);
        setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, AppTheme.BORDER));
        setLayout(new BorderLayout());

        titleLabel = new JLabel(initialTitle);
        titleLabel.setFont(AppTheme.F_TITLE);
        titleLabel.setForeground(AppTheme.TEXT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 24, 0, 24));

        add(titleLabel, BorderLayout.CENTER);
    }

    public void setTitle(String title) {
        titleLabel.setText(title);
    }
}
