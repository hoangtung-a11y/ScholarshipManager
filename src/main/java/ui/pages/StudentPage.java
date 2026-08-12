package ui.pages;

import controller.NavigationController;
import lib.Repository;
import model.ContactInfo;
import model.Offer;
import ui.AppTheme;
import ui.components.CardPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;


public class StudentPage extends JPanel {

    private final Repository<Offer>    offerRepo;
    private final NavigationController nav;
    private final DetailPage           detailPage;
    private final JPanel               listPanel;

    public StudentPage(Repository<Offer> offerRepo,
                       NavigationController nav,
                       DetailPage detailPage) {
        this.offerRepo  = offerRepo;
        this.nav        = nav;
        this.detailPage = detailPage;

        setBackground(AppTheme.BG);
        setLayout(new BorderLayout());

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(AppTheme.BG);
        listPanel.setBorder(BorderFactory.createEmptyBorder(16, 24, 24, 24));

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(AppTheme.BG);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);

        addComponentListener(new ComponentAdapter() {
            @Override public void componentShown(ComponentEvent e) { refresh(); }
        });
        refresh();
    }

    public void refresh() {
        listPanel.removeAll();

        Map<String, List<Offer>> grouped = new LinkedHashMap<>();
        for (Offer o : offerRepo.getAll()) {
            if (Offer.STATUS_ACCEPTED.equals(o.getStatus())) {
                grouped.computeIfAbsent(o.getStudentId(), k -> new ArrayList<>()).add(o);
            }
        }

        if (grouped.isEmpty()) {
            JLabel empty = new JLabel("Chưa có sinh viên nào được duyệt học bổng.", SwingConstants.CENTER);
            empty.setFont(AppTheme.F_BODY); empty.setForeground(AppTheme.TEXT_SEC);
            empty.setBorder(BorderFactory.createEmptyBorder(40, 0, 0, 0));
            listPanel.add(empty);
        } else {
            JLabel count = new JLabel("Tổng cộng: " + grouped.size() + " sinh viên");
            count.setFont(AppTheme.F_BOLD); count.setForeground(AppTheme.TEXT_SEC);
            count.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
            listPanel.add(count);

            for (List<Offer> offers : grouped.values()) {
                listPanel.add(buildStudentCard(offers));
                listPanel.add(Box.createVerticalStrut(10));
            }
        }

        listPanel.revalidate();
        listPanel.repaint();
    }

    private JPanel buildStudentCard(List<Offer> offers) {
        // Dùng đơn đầu tiên làm đại diện
        Offer primary = offers.get(0);
        double totalAmount = offers.stream().mapToDouble(Offer::getAmountRequested).sum();

        CardPanel card = new CardPanel();
        card.setClickable(true);
        card.setLayout(new BorderLayout(12, 0));
        card.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, offers.size() > 1 ? 100 : 80));

        // Thông tin trái
        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);

        JLabel name = new JLabel(primary.getName());
        name.setFont(AppTheme.F_BOLD); name.setForeground(AppTheme.TEXT);

        JLabel sub = new JLabel("MSSV: " + primary.getStudentId()
                + "  |  Lớp: " + primary.getClassId()
                + "  |  GPA: " + String.format("%.2f", primary.getGpa()));
        sub.setFont(AppTheme.F_SMALL); sub.setForeground(AppTheme.TEXT_SEC);

        info.add(name); info.add(Box.createVerticalStrut(4)); info.add(sub);

        if (offers.size() > 1) {
            JLabel badge = new JLabel(offers.size() + " đơn học bổng");
            badge.setFont(AppTheme.F_SMALL); badge.setForeground(AppTheme.PRIMARY);
            info.add(Box.createVerticalStrut(4)); info.add(badge);
        }

        // Thông tin phải: tổng tiền
        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setOpaque(false);

        JLabel amt = new JLabel(AppTheme.formatMoney(totalAmount));
        amt.setFont(new Font("SansSerif", Font.BOLD, 16));
        amt.setForeground(AppTheme.PRIMARY);
        amt.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel lbl = new JLabel("tổng học bổng");
        lbl.setFont(AppTheme.F_SMALL); lbl.setForeground(AppTheme.TEXT_SEC);
        lbl.setAlignmentX(Component.RIGHT_ALIGNMENT);

        right.add(amt); right.add(Box.createVerticalStrut(2)); right.add(lbl);

        card.add(info,  BorderLayout.CENTER);
        card.add(right, BorderLayout.EAST);

        card.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) showStudentDetail(primary, offers, totalAmount);
            }
        });
        return card;
    }

    private void showStudentDetail(Offer o, List<Offer> allOffers, double total) {
        LinkedHashMap<String, String> f = new LinkedHashMap<>();
        f.put("Tên sinh viên",   o.getName());
        f.put("MSSV",            o.getStudentId());
        f.put("Lớp",             o.getClassId());
        f.put("GPA",             String.format("%.2f", o.getGpa()));
        f.put("Điểm rèn luyện", String.valueOf(o.getConduct()));
        f.put("Số đơn được duyệt", String.valueOf(allOffers.size()));
        f.put("Tổng học bổng",   AppTheme.formatMoneyFull(total));
        if (o.getRewards() != null && !o.getRewards().isBlank())
            f.put("Giải thưởng", o.getRewards());
        ContactInfo c = o.getContactInfo();
        if (c != null) {
            f.put("Điện thoại", nvl(c.getPhone()));
            f.put("Email",      nvl(c.getEmail()));
            f.put("Ngân hàng",  nvl(c.getBank()));
        }
        detailPage.loadDetail(o.getName(), f, NavigationController.PAGE_STUDENTS);
        nav.navigateTo(NavigationController.PAGE_DETAIL);
    }

    private String nvl(String s) { return (s == null || s.isBlank()) ? "—" : s; }
}
