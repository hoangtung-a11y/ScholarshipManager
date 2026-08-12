package ui.components;

import ui.AppTheme;

import javax.swing.*;
import java.awt.*;

/**
 * Modal dialog xác nhận Yes / No.
 * Dùng: boolean ok = ConfirmDialog.show(parentWindow, "Tiêu đề", "Nội dung thông báo");
 */
public class ConfirmDialog extends JDialog {

    private boolean confirmed = false;

    private ConfirmDialog(
            Window owner,
            String title,
            String message,
            String confirmText,
            Color confirmColor
    ) {
        super(owner, title, ModalityType.APPLICATION_MODAL);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(AppTheme.CARD);

        // ── Body ──────────────────────────────────────────────────
        JPanel body = new JPanel(new BorderLayout(12, 0));
        body.setBackground(AppTheme.CARD);
        body.setBorder(BorderFactory.createEmptyBorder(28, 28, 16, 28));

        JLabel icon = new JLabel("?");
        icon.setFont(new Font("SansSerif", Font.BOLD, 28));
        icon.setForeground(confirmColor);
        icon.setPreferredSize(new Dimension(44, 44));
        icon.setHorizontalAlignment(SwingConstants.CENTER);
        icon.setVerticalAlignment(SwingConstants.CENTER);
        icon.setOpaque(true);
        icon.setBackground(blendWithWhite(confirmColor, 0.12f));
        icon.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

        JLabel msg = new JLabel("<html><body style='width:240px'>" + message + "</body></html>");
        msg.setFont(AppTheme.F_BODY);
        msg.setForeground(AppTheme.TEXT);

        body.add(icon, BorderLayout.WEST);
        body.add(msg,  BorderLayout.CENTER);

        // ── Footer ────────────────────────────────────────────────
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        footer.setBackground(AppTheme.CARD);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, AppTheme.BORDER),
                BorderFactory.createEmptyBorder(14, 20, 14, 20)
        ));

        JButton cancelBtn = makeButton("Hủy", AppTheme.BG, AppTheme.TEXT_SEC);
        JButton confirmBtn = makeButton(confirmText, confirmColor, Color.WHITE);

        cancelBtn.addActionListener(e -> dispose());
        confirmBtn.addActionListener(e -> { confirmed = true; dispose(); });

        footer.add(cancelBtn);
        footer.add(confirmBtn);

        root.add(body,   BorderLayout.CENTER);
        root.add(footer, BorderLayout.SOUTH);

        setContentPane(root);
        pack();
        setLocationRelativeTo(owner);
    }

    private JButton makeButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFont(AppTheme.F_BOLD);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setPreferredSize(new Dimension(100, 36));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private Color blendWithWhite(Color c, float alpha) {
        int r = (int)(c.getRed()   * alpha + 255 * (1 - alpha));
        int g = (int)(c.getGreen() * alpha + 255 * (1 - alpha));
        int b = (int)(c.getBlue()  * alpha + 255 * (1 - alpha));
        return new Color(r, g, b);
    }

    /** Hiển thị hộp thoại xác nhận duyệt (màu xanh). */
    public static boolean showApprove(Window owner, String message) {
        ConfirmDialog d = new ConfirmDialog(owner, "Xác nhận duyệt", message, "Xác nhận", AppTheme.SUCCESS);
        d.setVisible(true);
        return d.confirmed;
    }

    /** Hiển thị hộp thoại xác nhận từ chối (màu đỏ). */
    public static boolean showReject(Window owner, String message) {
        ConfirmDialog d = new ConfirmDialog(owner, "Xác nhận từ chối", message, "Từ chối", AppTheme.DANGER);
        d.setVisible(true);
        return d.confirmed;
    }
}
