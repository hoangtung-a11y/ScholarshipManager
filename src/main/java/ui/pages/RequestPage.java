package ui.pages;

import controller.NavigationController;
import controller.RequestController;
import lib.Repository;
import model.Offer;
import model.Sponsorship;
import model.ContactInfo;
import ui.AppTheme;
import ui.components.CardPanel;
import ui.components.ConfirmDialog;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedHashMap;
import java.util.List;

public class RequestPage extends JPanel {

    private final Repository<Offer>       offerRepo;
    private final Repository<Sponsorship> sponsorRepo;
    private final RequestController       requestCtrl;
    private final NavigationController    nav;
    private final DetailPage              detailPage;

    private boolean showingOffers = true;
    private final JPanel listPanel;

    private final JToggleButton offerTab;
    private final JToggleButton sponsorTab;

    public RequestPage(Repository<Offer> offerRepo,
                       Repository<Sponsorship> sponsorRepo,
                       RequestController requestCtrl,
                       NavigationController nav,
                       DetailPage detailPage) {
        this.offerRepo   = offerRepo;
        this.sponsorRepo = sponsorRepo;
        this.requestCtrl = requestCtrl;
        this.nav         = nav;
        this.detailPage  = detailPage;

        setBackground(AppTheme.BG);
        setLayout(new BorderLayout());

        JPanel toggleBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        toggleBar.setBackground(AppTheme.BG);
        toggleBar.setBorder(BorderFactory.createEmptyBorder(16, 24, 12, 24));

        offerTab  = makeTab("Đơn Học Bổng");
        sponsorTab = makeTab("Đề Nghị Tài Trợ");

        ButtonGroup grp = new ButtonGroup();
        grp.add(offerTab); grp.add(sponsorTab);
        offerTab.setSelected(true);

        offerTab.addActionListener(e  -> { showingOffers = true;  refresh(); });
        sponsorTab.addActionListener(e -> { showingOffers = false; refresh(); });

        toggleBar.add(offerTab);
        toggleBar.add(Box.createHorizontalStrut(8));
        toggleBar.add(sponsorTab);

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(AppTheme.BG);
        listPanel.setBorder(BorderFactory.createEmptyBorder(0, 24, 24, 24));

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(AppTheme.BG);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        add(toggleBar, BorderLayout.NORTH);
        add(scroll,    BorderLayout.CENTER);
        addComponentListener(new ComponentAdapter() {
            @Override public void componentShown(ComponentEvent e) { refresh(); }
        });
        refresh();
    }

    public void refresh() {
        listPanel.removeAll();
        if (showingOffers) buildOfferList();
        else               buildSponsorList();
        listPanel.revalidate();
        listPanel.repaint();
    }

    private void buildOfferList() {
        List<Offer> pending = offerRepo.findByStatus(Offer.STATUS_PENDING, Offer::getStatus);
        if (pending.isEmpty()) { listPanel.add(emptyLabel("Không có đơn học bổng nào đang chờ duyệt.")); return; }
        for (Offer o : pending) { listPanel.add(buildOfferCard(o)); listPanel.add(vGap(10)); }
    }

    private void buildSponsorList() {
        List<Sponsorship> pending = sponsorRepo.findByStatus(Sponsorship.STATUS_PENDING, Sponsorship::getStatus);
        if (pending.isEmpty()) { listPanel.add(emptyLabel("Không có đề nghị tài trợ nào đang chờ duyệt.")); return; }
        for (Sponsorship s : pending) { listPanel.add(buildSponsorCard(s)); listPanel.add(vGap(10)); }
    }

    // ─────────────────────────────────────────────────────────────
    // Card cho Offer
    // ─────────────────────────────────────────────────────────────
    private JPanel buildOfferCard(Offer offer) {
        CardPanel card = new CardPanel();
        card.setClickable(true);
        card.setLayout(new BorderLayout(12, 0));
        card.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));

        // Thông tin
        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);

        JLabel name = bold(offer.getName(), AppTheme.F_BOLD, AppTheme.TEXT);
        JLabel sub  = small("MSSV: " + offer.getStudentId()
                + "  |  Lớp: " + offer.getClassId()
                + "  |  GPA: " + String.format("%.2f", offer.getGpa())
                + "  |  Điểm RL: " + offer.getConduct());
        if (offer.getRewards() != null && !offer.getRewards().isBlank()) {
            JLabel rw = small("Giải thưởng: " + offer.getRewards());
            rw.setForeground(AppTheme.WARNING);
            info.add(name); info.add(vGap(4)); info.add(sub); info.add(vGap(2)); info.add(rw);
        } else {
            info.add(name); info.add(vGap(4)); info.add(sub);
        }

        // Góc phải: số tiền + nút
        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setOpaque(false);

        JLabel amount = new JLabel(AppTheme.formatMoney(offer.getAmountRequested()));
        amount.setFont(AppTheme.F_BOLD);
        amount.setForeground(AppTheme.PRIMARY);
        amount.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btns.setOpaque(false);
        JButton acc = actionBtn("✓ Duyệt",    AppTheme.SUCCESS, Color.WHITE);
        JButton rej = actionBtn("✕ Từ chối",  AppTheme.DANGER_LIGHT, AppTheme.DANGER);
        btns.add(acc); btns.add(rej);

        right.add(amount); right.add(vGap(6)); right.add(btns);

        card.add(info,  BorderLayout.CENTER);
        card.add(right, BorderLayout.EAST);

        // Actions
        acc.addActionListener(e -> {
            Window w = SwingUtilities.getWindowAncestor(this);
            if (ConfirmDialog.showApprove(w,
                    "Cấp <b>" + AppTheme.formatMoneyFull(offer.getAmountRequested()) + "</b> cho sinh viên <b>" + offer.getName() + "</b>?")) {
                boolean ok = requestCtrl.approveOffer(offer);
                if (!ok) JOptionPane.showMessageDialog(this, "Quỹ không đủ tiền để duyệt đơn này!", "Không đủ ngân sách", JOptionPane.WARNING_MESSAGE);
                refresh();
            }
        });
        rej.addActionListener(e -> {
            Window w = SwingUtilities.getWindowAncestor(this);
            if (ConfirmDialog.showReject(w, "Từ chối đơn học bổng của sinh viên <b>" + offer.getName() + "</b>?")) {
                requestCtrl.rejectOffer(offer); refresh();
            }
        });
        card.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) showOfferDetail(offer);
            }
        });
        return card;
    }

    // ─────────────────────────────────────────────────────────────
    // Card cho Sponsorship
    // ─────────────────────────────────────────────────────────────
    private JPanel buildSponsorCard(Sponsorship sp) {
        CardPanel card = new CardPanel();
        card.setClickable(true);
        card.setLayout(new BorderLayout(12, 0));
        card.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);
        info.add(bold(sp.getName(), AppTheme.F_BOLD, AppTheme.TEXT));
        if (sp.getCondition() != null && !sp.getCondition().isBlank()) {
            info.add(vGap(4));
            info.add(small("Điều kiện: " + sp.getCondition()));
        }

        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setOpaque(false);

        JLabel amount = new JLabel(AppTheme.formatMoney(sp.getAmount()));
        amount.setFont(AppTheme.F_BOLD);
        amount.setForeground(AppTheme.SUCCESS);
        amount.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btns.setOpaque(false);
        JButton acc = actionBtn("✓ Nhận",    AppTheme.SUCCESS, Color.WHITE);
        JButton rej = actionBtn("✕ Từ chối", AppTheme.DANGER_LIGHT, AppTheme.DANGER);
        btns.add(acc); btns.add(rej);

        right.add(amount); right.add(vGap(6)); right.add(btns);
        card.add(info,  BorderLayout.CENTER);
        card.add(right, BorderLayout.EAST);

        acc.addActionListener(e -> {
            Window w = SwingUtilities.getWindowAncestor(this);
            if (ConfirmDialog.showApprove(w,
                    "Nhận tài trợ <b>" + AppTheme.formatMoneyFull(sp.getAmount()) + "</b> từ <b>" + sp.getName() + "</b>?")) {
                requestCtrl.approveSponsorship(sp); refresh();
            }
        });
        rej.addActionListener(e -> {
            Window w = SwingUtilities.getWindowAncestor(this);
            if (ConfirmDialog.showReject(w, "Từ chối đề nghị tài trợ từ <b>" + sp.getName() + "</b>?")) {
                requestCtrl.rejectSponsorship(sp); refresh();
            }
        });
        card.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) showSponsorDetail(sp);
            }
        });
        return card;
    }

    // ─────────────────────────────────────────────────────────────
    // Navigate to DetailPage
    // ─────────────────────────────────────────────────────────────
    private void showOfferDetail(Offer o) {
        LinkedHashMap<String, String> f = new LinkedHashMap<>();
        f.put("Tên sinh viên",   o.getName());
        f.put("MSSV",            o.getStudentId());
        f.put("Lớp",             o.getClassId());
        f.put("GPA",             String.format("%.2f", o.getGpa()));
        f.put("Điểm rèn luyện", String.valueOf(o.getConduct()));
        f.put("Giải thưởng",    nvl(o.getRewards()));
        f.put("Số tiền yêu cầu", AppTheme.formatMoneyFull(o.getAmountRequested()));
        f.put("Mô tả",           nvl(o.getDescription()));
        ContactInfo c = o.getContactInfo();
        if (c != null) { f.put("Điện thoại", nvl(c.getPhone())); f.put("Email", nvl(c.getEmail())); f.put("Ngân hàng", nvl(c.getBank())); }
        detailPage.loadDetail(o.getName(), f, NavigationController.PAGE_REQUESTS);
        nav.navigateTo(NavigationController.PAGE_DETAIL);
    }

    private void showSponsorDetail(Sponsorship s) {
        LinkedHashMap<String, String> f = new LinkedHashMap<>();
        f.put("Tên tổ chức / cá nhân", s.getName());
        f.put("Số tiền tài trợ",        AppTheme.formatMoneyFull(s.getAmount()));
        f.put("Điều kiện",              nvl(s.getCondition()));
        f.put("Mô tả",                  nvl(s.getDescription()));
        ContactInfo c = s.getContactInfo();
        if (c != null) { f.put("Điện thoại", nvl(c.getPhone())); f.put("Email", nvl(c.getEmail())); f.put("Ngân hàng", nvl(c.getBank())); }
        detailPage.loadDetail(s.getName(), f, NavigationController.PAGE_REQUESTS);
        nav.navigateTo(NavigationController.PAGE_DETAIL);
    }

    // ─────────────────────────────────────────────────────────────
    // UI Helpers
    // ─────────────────────────────────────────────────────────────
    private JToggleButton makeTab(String text) {
        JToggleButton btn = new JToggleButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(isSelected() ? AppTheme.PRIMARY : AppTheme.CARD);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                if (!isSelected()) { g2.setColor(AppTheme.BORDER); g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 8, 8); }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(AppTheme.F_BOLD);
        btn.setForeground(AppTheme.TEXT);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setPreferredSize(new Dimension(160, 36));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addChangeListener(e -> {
            btn.setForeground(btn.isSelected() ? Color.WHITE : AppTheme.TEXT);
            btn.repaint();
        });
        return btn;
    }

    private JButton actionBtn(String text, Color bg, Color fg) {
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
        btn.setBackground(bg); btn.setForeground(fg);
        btn.setFont(AppTheme.F_SMALL);
        btn.setFocusPainted(false); btn.setBorderPainted(false);
        btn.setOpaque(false); btn.setContentAreaFilled(false);
        btn.setPreferredSize(new Dimension(90, 30));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JLabel bold(String text, Font f, Color c) {
        JLabel l = new JLabel(text); l.setFont(f); l.setForeground(c); return l;
    }
    private JLabel small(String text) {
        JLabel l = new JLabel(text); l.setFont(AppTheme.F_SMALL); l.setForeground(AppTheme.TEXT_SEC); return l;
    }
    private Component vGap(int h) { return Box.createVerticalStrut(h); }
    private JLabel emptyLabel(String msg) {
        JLabel l = new JLabel(msg, SwingConstants.CENTER);
        l.setFont(AppTheme.F_BODY); l.setForeground(AppTheme.TEXT_SEC);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        l.setBorder(BorderFactory.createEmptyBorder(40, 0, 0, 0));
        return l;
    }
    private String nvl(String s) { return (s == null || s.isBlank()) ? "—" : s; }
}
