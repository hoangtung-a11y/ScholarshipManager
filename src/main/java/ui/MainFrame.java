package ui;

import controller.BudgetController;
import controller.NavigationController;
import controller.RequestController;
import lib.Repository;
import model.Bill;
import model.Offer;
import model.Sponsorship;
import ui.pages.*;

import javax.swing.*;
import java.awt.*;

/**
 * MainFrame - cửa sổ chính của ứng dụng.
 * Layout: Sidebar (WEST) | [Header (NORTH) + ContentPanel CardLayout (CENTER)]
 */
public class MainFrame extends JFrame {

    public MainFrame(Repository<Offer>       offerRepo,
                     Repository<Sponsorship> sponsorRepo,
                     Repository<Bill>        billRepo) {
        super("ScholarShip Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 780);
        setMinimumSize(new Dimension(960, 600));
        setLocationRelativeTo(null);

        // ── Controllers ───────────────────────────────────────────
        BudgetController  budgetCtrl  = new BudgetController(billRepo);
        RequestController requestCtrl = new RequestController(offerRepo, sponsorRepo, billRepo, budgetCtrl);

        // ── Navigation (CardLayout) ───────────────────────────────
        CardLayout   cardLayout   = new CardLayout();
        JPanel       contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(AppTheme.BG);
        NavigationController nav = new NavigationController(contentPanel, cardLayout);

        // ── Header ────────────────────────────────────────────────
        Header header = new Header("Yêu Cầu");

        // ── Pages ─────────────────────────────────────────────────
        DetailPage   detailPage  = new DetailPage(nav);
        RequestPage  requestPage = new RequestPage(offerRepo, sponsorRepo, requestCtrl, nav, detailPage);// trang rỗng 
        SponsorPage  sponsorPage = new SponsorPage(budgetCtrl, sponsorRepo, nav, detailPage);
        StudentPage  studentPage = new StudentPage(offerRepo, nav, detailPage);
        BillPage     billPage    = new BillPage(billRepo, budgetCtrl, nav, detailPage);

        nav.registerPage(NavigationController.PAGE_REQUESTS, requestPage);
        nav.registerPage(NavigationController.PAGE_SPONSORS, sponsorPage);
        nav.registerPage(NavigationController.PAGE_STUDENTS, studentPage);
        nav.registerPage(NavigationController.PAGE_BILLS,    billPage);
        nav.registerPage(NavigationController.PAGE_DETAIL,   detailPage);

        // ── Sidebar ───────────────────────────────────────────────
        Sidebar sidebar = new Sidebar(nav, header);

        // ── Vùng phải ─────────────────────────────────────────────
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(AppTheme.BG);
        rightPanel.add(header,       BorderLayout.NORTH);
        rightPanel.add(contentPanel, BorderLayout.CENTER);

        // ── Lắp ráp ───────────────────────────────────────────────
        JPanel root = new JPanel(new BorderLayout());
        root.add(sidebar,    BorderLayout.WEST);
        root.add(rightPanel, BorderLayout.CENTER);
        setContentPane(root);

        // Mở trang đầu tiên
        nav.navigateTo(NavigationController.PAGE_REQUESTS);
    }
}
