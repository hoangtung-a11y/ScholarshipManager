package ui.pages;

import controller.NavigationController;
import ui.AppTheme;
import ui.components.CardPanel;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Trang chi tiết trừu tượng.
 * Gọi loadDetail() từ bất kỳ trang nào để điền dữ liệu trước khi navigate.
 *
 * Cách dùng:
 *   detailPage.loadDetail("Nguyễn Văn An", fields, NavigationController.PAGE_REQUESTS);
 *   navController.navigateTo(NavigationController.PAGE_DETAIL);
 */
public class DetailPage extends JPanel {

    private final NavigationController nav;
    private final JLabel titleLabel;
    private final JPanel fieldsPanel;
    private String backCard = NavigationController.PAGE_REQUESTS;

    public DetailPage(NavigationController nav) {
        this.nav = nav;
        setBackground(AppTheme.BG);
        setLayout(new BorderLayout());

        // ── Header dòng back + tiêu đề ───────────────────────────
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(AppTheme.BG);
        topBar.setBorder(BorderFactory.createEmptyBorder(20, 24, 8, 24));

        JButton backBtn = makeBackButton();
        backBtn.addActionListener(e -> nav.navigateTo(backCard));


        titleLabel = new JLabel("Chi tiết");
        titleLabel.setFont(AppTheme.F_SECTION);
        titleLabel.setForeground(AppTheme.TEXT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 5));

        topBar.add(backBtn, BorderLayout.WEST);
        topBar.add(titleLabel, BorderLayout.CENTER);

        // ── Vùng nội dung ─────────────────────────────────────────
        fieldsPanel = new JPanel();
        fieldsPanel.setLayout(new BoxLayout(fieldsPanel, BoxLayout.Y_AXIS));
        fieldsPanel.setBackground(AppTheme.BG);
        fieldsPanel.setBorder(BorderFactory.createEmptyBorder(0, 24, 24, 24));

        JScrollPane scroll = new JScrollPane(fieldsPanel);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(AppTheme.BG);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(topBar, BorderLayout.NORTH);
        add(scroll,  BorderLayout.CENTER);
    }

    public void loadDetail(String title, LinkedHashMap<String, String> fields, String backCard) {
        this.backCard = backCard;
        titleLabel.setText(title);

        fieldsPanel.removeAll();
        fieldsPanel.add(Box.createVerticalStrut(8));

        // Nhóm các field vào một card lớn
        CardPanel card = new CardPanel();
        card.setLayout(new GridBagLayout());
        card.setBorder(BorderFactory.createEmptyBorder(
                AppTheme.CARD_PAD, AppTheme.CARD_PAD,
                AppTheme.CARD_PAD, AppTheme.CARD_PAD));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 16);
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.fill   = GridBagConstraints.HORIZONTAL;

        int row = 0;
        for (Map.Entry<String, String> entry : fields.entrySet()) {
            // Label cột trái
            gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0.3;
            JLabel keyLabel = new JLabel(entry.getKey());
            keyLabel.setFont(AppTheme.F_BOLD);
            keyLabel.setForeground(AppTheme.TEXT_SEC);
            keyLabel.setPreferredSize(new Dimension(160, 28));
            card.add(keyLabel, gbc);

            // Giá trị cột phải
            gbc.gridx = 1; gbc.weightx = 0.7;
            JLabel valLabel = new JLabel("<html>" + entry.getValue() + "</html>");
            valLabel.setFont(AppTheme.F_BODY);
            valLabel.setForeground(AppTheme.TEXT);
            card.add(valLabel, gbc);

            // Đường ngăn cách
            if (row < fields.size() - 1) {
                gbc.gridx = 0; gbc.gridy = row + 1; gbc.gridwidth = 2; gbc.insets = new Insets(0, 8, 0, 8);
                JSeparator sep = new JSeparator();
                sep.setForeground(AppTheme.BORDER);
                card.add(sep, gbc);
                gbc.gridwidth = 1;
                gbc.insets = new Insets(8, 8, 8, 16);
                row += 2;
            } else {
                row++;
            }
        }

        // Spacer ở cuối để grid stretch đúng
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2; gbc.weighty = 1.0;
        card.add(Box.createGlue(), gbc);

        fieldsPanel.add(card);
        fieldsPanel.revalidate();
        fieldsPanel.repaint();
    }

    // ── Helper: nút quay lại ────────────────────────────────────
    private JButton makeBackButton() {
        JButton btn = new JButton("← Quay lại");
        btn.setFont(AppTheme.F_BOLD);
        btn.setForeground(AppTheme.PRIMARY);
        btn.setBackground(AppTheme.PRIMARY_LIGHT);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(120, 34));
        return btn;
    }
}
