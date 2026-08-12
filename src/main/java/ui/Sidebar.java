package ui;

import controller.NavigationController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Sidebar điều hướng bên trái.
 * Mỗi nav item là một JPanel tự vẽ, hiển thị icon text + label.
 * Khi click: chuyển trang qua NavigationController và cập nhật Header.
 */
public class Sidebar extends JPanel {

    private final NavigationController nav;
    private final Header header;
    private final List<NavItem> navItems = new ArrayList<>();

    public Sidebar(NavigationController nav, Header header) {
        this.nav = nav;
        this.header = header;
        setPreferredSize(new Dimension(AppTheme.SIDEBAR_W, 0));
        setBackground(AppTheme.SIDEBAR_BG);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setOpaque(false);
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

        // ── Logo ──────────────────────────────────────────────────
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        logoPanel.setOpaque(false);
        logoPanel.setPreferredSize(new Dimension(AppTheme.SIDEBAR_W, 72));
        logoPanel.setMaximumSize(new Dimension(AppTheme.SIDEBAR_W, 72));

        JLabel logo = new JLabel("\uD83C\uDF93 ThanhBinh");
        logo.setFont(AppTheme.F_LOGO);
        logo.setForeground(Color.WHITE);
        logoPanel.add(logo);

        topPanel.add(Box.createVerticalStrut(18));
        topPanel.add(logoPanel);
        topPanel.add(Box.createVerticalStrut(6));

        // ── Nav items ─────────────────────────────────────────────
        addNavItem(topPanel, "\uD83D\uDCCB", "Yêu Cầu",     NavigationController.PAGE_REQUESTS, true);
        addNavItem(topPanel, "\uD83C\uDFE6", "Nhà Tài Trợ", NavigationController.PAGE_SPONSORS, false);
        addNavItem(topPanel, "\uD83C\uDF93", "Sinh Viên",    NavigationController.PAGE_STUDENTS, false);
        addNavItem(topPanel, "\uD83D\uDCC4", "Hóa Đơn",     NavigationController.PAGE_BILLS,    false);

        add(topPanel, BorderLayout.NORTH);
    }

    private void addNavItem(JPanel parent, String icon, String label, String card, boolean selected) {
        NavItem item = new NavItem(icon, label, card, selected);
        navItems.add(item);
        parent.add(item);
        parent.add(Box.createVerticalStrut(6));
    }

    // ─────────────────────────────────────────────────────────────
    // NavItem: một ô navigation có thể click
    // ─────────────────────────────────────────────────────────────
    private class NavItem extends JPanel {
        private boolean active;
        private boolean hovered = false;
        private final String card;

        NavItem(String icon, String label, String card, boolean active) {
            this.card   = card;
            this.active = active;
            setOpaque(false);
            setPreferredSize(new Dimension(AppTheme.SIDEBAR_W, 46));
            setMaximumSize(new Dimension(AppTheme.SIDEBAR_W, 46));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setLayout(new FlowLayout(FlowLayout.LEFT, 30, 10));

            JLabel iconLbl  = new JLabel(icon);
            JLabel textLbl  = new JLabel(label);
            iconLbl.setFont(new Font("SansSerif", Font.PLAIN, 16));
            textLbl.setFont(AppTheme.F_NAV);
            updateColors(iconLbl, textLbl);

            add(iconLbl);
            add(textLbl);

            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
                @Override public void mouseExited(MouseEvent e)  { hovered = false; repaint(); }
                @Override public void mouseClicked(MouseEvent e) {
                    for (NavItem ni : navItems) ni.setActive(false);
                    setActive(true);
                    nav.navigateTo(card);
                    header.setTitle(label);
                }
            });
        }

        private void updateColors(JLabel icon, JLabel text) {
            Color c = active ? AppTheme.SIDEBAR_ACTTEXT : AppTheme.SIDEBAR_TEXT;
            icon.setForeground(c);
            text.setForeground(c);
        }

        public void setActive(boolean active) {
            this.active = active;
            // Update child label colors
            for (Component c : getComponents()) {
                if (c instanceof JLabel lbl) {
                    lbl.setForeground(active ? AppTheme.SIDEBAR_ACTTEXT : AppTheme.SIDEBAR_TEXT);
                }
            }
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (active) {
                g2.setColor(AppTheme.SIDEBAR_ACT);
                g2.fillRoundRect(10, 2, getWidth() - 20, getHeight() - 4, 10, 10);
            } else if (hovered) {
                g2.setColor(new Color(255, 255, 255, 15));
                g2.fillRoundRect(10, 2, getWidth() - 20, getHeight() - 4, 10, 10);
            }

            g2.dispose();
            super.paintComponent(g);
        }
    }
}
