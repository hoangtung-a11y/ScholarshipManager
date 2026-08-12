package ui.pages;

import controller.BudgetController;
import controller.NavigationController;
import lib.Repository;
import model.ContactInfo;
import model.Sponsorship;
import ui.AppTheme;
import ui.components.CardPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedHashMap;
import java.util.List;

public class SponsorPage extends JPanel {

    private final BudgetController       budgetCtrl;
    private final Repository<Sponsorship> sponsorRepo;
    private final NavigationController   nav;
    private final DetailPage             detailPage;

    private final JPanel budgetCard;
    private final JPanel listPanel;

    public SponsorPage(BudgetController budgetCtrl,
                       Repository<Sponsorship> sponsorRepo,
                       NavigationController nav,
                       DetailPage detailPage) {
        this.budgetCtrl  = budgetCtrl;
        this.sponsorRepo = sponsorRepo;
        this.nav         = nav;
        this.detailPage  = detailPage;

        setBackground(AppTheme.BG);
        setLayout(new BorderLayout());

        // ── Budget card (top) ─────────────────────────────────────
        JPanel topArea = new JPanel();
        topArea.setOpaque(false);
        topArea.setLayout(new BoxLayout(topArea, BoxLayout.Y_AXIS));
        topArea.setBorder(BorderFactory.createEmptyBorder(16, 24, 0, 24));

        budgetCard = new JPanel(new GridLayout(1, 3, 12, 0));
        budgetCard.setOpaque(false);
        budgetCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        topArea.add(budgetCard);
        topArea.add(Box.createVerticalStrut(16));

        // ── Danh sách ─────────────────────────────────────────────
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(AppTheme.BG);
        listPanel.setBorder(BorderFactory.createEmptyBorder(0, 24, 24, 24));

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(AppTheme.BG);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(topArea, BorderLayout.NORTH);
        add(scroll,  BorderLayout.CENTER);

        addComponentListener(new ComponentAdapter() {
            @Override public void componentShown(ComponentEvent e) { refresh(); }
        });
        refresh();
    }

    public void refresh() {
        buildBudgetCard();
        buildList();
    }

    // ── Tổng quỹ ──────────────────────────────────────────────────
    private void buildBudgetCard() {
        budgetCard.removeAll();
        budgetCard.add(statCell("Số dư hiện tại",   AppTheme.formatMoneyFull(budgetCtrl.getCurrentBalance()), AppTheme.PRIMARY));
        budgetCard.add(statCell("Tổng thu vào",      AppTheme.formatMoneyFull(budgetCtrl.getTotalIncome()),    AppTheme.SUCCESS));
        budgetCard.add(statCell("Tổng chi ra",       AppTheme.formatMoneyFull(budgetCtrl.getTotalOutcome()),   AppTheme.DANGER));
        budgetCard.revalidate();
        budgetCard.repaint();
    }

    private JPanel statCell(String label, String value, Color accentColor) {
        CardPanel cell = new CardPanel();
        cell.setLayout(new BoxLayout(cell, BoxLayout.Y_AXIS));
        cell.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        // Thanh màu nhỏ bên trên
        JPanel accent = new JPanel();
        accent.setBackground(accentColor);
        accent.setMaximumSize(new Dimension(Integer.MAX_VALUE, 4));
        accent.setPreferredSize(new Dimension(0, 4));
        accent.setOpaque(true);
        // Không thể thêm accent trực tiếp với rounded, dùng border màu thay thế
        cell.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 0, 0, 0, accentColor),
                BorderFactory.createEmptyBorder(14, 20, 14, 20)
        ));

        JLabel valLabel = new JLabel(value);
        valLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        valLabel.setForeground(accentColor);

        JLabel lbl = new JLabel(label);
        lbl.setFont(AppTheme.F_SMALL);
        lbl.setForeground(AppTheme.TEXT_SEC);

        cell.add(valLabel);
        cell.add(Box.createVerticalStrut(4));
        cell.add(lbl);
        return cell;
    }

    // ── Danh sách Sponsor đã duyệt ────────────────────────────────
    private void buildList() {
        listPanel.removeAll();

        JLabel sectionLbl = new JLabel("Nhà tài trợ đã duyệt");
        sectionLbl.setFont(AppTheme.F_SECTION);
        sectionLbl.setForeground(AppTheme.TEXT);
        sectionLbl.setBorder(BorderFactory.createEmptyBorder(4, 0, 10, 0));
        listPanel.add(sectionLbl);

        List<Sponsorship> accepted = sponsorRepo.findByStatus(Sponsorship.STATUS_ACCEPTED, Sponsorship::getStatus);
        if (accepted.isEmpty()) {
            JLabel empty = new JLabel("Chưa có nhà tài trợ nào được duyệt.", SwingConstants.CENTER);
            empty.setFont(AppTheme.F_BODY); empty.setForeground(AppTheme.TEXT_SEC);
            listPanel.add(empty);
        } else {
            for (Sponsorship sp : accepted) {
                listPanel.add(buildSponsorCard(sp));
                listPanel.add(Box.createVerticalStrut(10));
            }
        }

        listPanel.revalidate();
        listPanel.repaint();
    }

    private JPanel buildSponsorCard(Sponsorship sp) {
        CardPanel card = new CardPanel();
        card.setClickable(true);
        card.setLayout(new BorderLayout(12, 0));
        card.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));

        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);

        JLabel name = new JLabel(sp.getName());
        name.setFont(AppTheme.F_BOLD); name.setForeground(AppTheme.TEXT);

        ContactInfo c = sp.getContactInfo();
        String contactStr = (c != null) ? c.getEmail() + "  •  " + c.getPhone() : "";
        JLabel contact = new JLabel(contactStr);
        contact.setFont(AppTheme.F_SMALL); contact.setForeground(AppTheme.TEXT_SEC);

        info.add(name);
        if (!contactStr.isBlank()) { info.add(Box.createVerticalStrut(4)); info.add(contact); }

        JLabel amount = new JLabel(AppTheme.formatMoney(sp.getAmount()));
        amount.setFont(new Font("SansSerif", Font.BOLD, 16));
        amount.setForeground(AppTheme.SUCCESS);

        card.add(info,   BorderLayout.CENTER);
        card.add(amount, BorderLayout.EAST);

        card.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    LinkedHashMap<String, String> f = new LinkedHashMap<>();
                    f.put("Tên",            sp.getName());
                    f.put("Số tiền",        AppTheme.formatMoneyFull(sp.getAmount()));
                    f.put("Điều kiện",      nvl(sp.getCondition()));
                    f.put("Mô tả",          nvl(sp.getDescription()));
                    if (sp.getContactInfo() != null) {
                        ContactInfo ci = sp.getContactInfo();
                        f.put("Điện thoại", nvl(ci.getPhone()));
                        f.put("Email",      nvl(ci.getEmail()));
                        f.put("Ngân hàng",  nvl(ci.getBank()));
                    }
                    detailPage.loadDetail(sp.getName(), f, NavigationController.PAGE_SPONSORS);
                    nav.navigateTo(NavigationController.PAGE_DETAIL);
                }
            }
        });
        return card;
    }

    private String nvl(String s) { return (s == null || s.isBlank()) ? "—" : s; }
}
