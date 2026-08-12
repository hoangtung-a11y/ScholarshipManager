package ui.components;

import ui.AppTheme;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Panel có góc bo tròn, viền nhẹ và hiệu ứng hover.
 * Dùng làm "card" cho các item trong danh sách.
 */
public class CardPanel extends JPanel {

    private boolean hovered = false;
    private boolean clickable = false;

    public CardPanel() {
        setOpaque(false);
        setBackground(AppTheme.CARD);
    }

    /** Bật hiệu ứng hover (dùng cho các row item có thể click). */
    public void setClickable(boolean clickable) {
        this.clickable = clickable;
        if (clickable) {
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
                @Override public void mouseExited(MouseEvent e)  { hovered = false; repaint(); }
            });
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color bg = (clickable && hovered) ? AppTheme.HOVER : getBackground();
        g2.setColor(bg);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1,
                AppTheme.RADIUS, AppTheme.RADIUS);

        g2.setColor(AppTheme.BORDER);
        g2.setStroke(new BasicStroke(1f));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1,
                AppTheme.RADIUS, AppTheme.RADIUS);

        g2.dispose();
        super.paintComponent(g);
    }
}
