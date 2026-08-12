package controller;

import javax.swing.JPanel;
import java.awt.CardLayout;

/**
 * Điều khiển việc chuyển đổi qua lại giữa các trang (CardLayout)
 * trong vùng hiển thị nội dung chính bên phải MainFrame.
 *
 * Mỗi trang được đăng ký với một "tên thẻ" (card name) duy nhất.
 * Sidebar và các trang khác chỉ cần gọi navigateTo("TenThe") để chuyển trang,
 * không cần biết chi tiết JPanel bên trong CardLayout.
 */
public class NavigationController {

    // Tên các thẻ (card) tương ứng với từng trang chính
    public static final String PAGE_REQUESTS = "REQUESTS";
    public static final String PAGE_SPONSORS = "SPONSORS";
    public static final String PAGE_STUDENTS = "STUDENTS";
    public static final String PAGE_BILLS = "BILLS";
    public static final String PAGE_DETAIL = "DETAIL";

    private final JPanel contentPanel;
    private final CardLayout cardLayout;

    public NavigationController(JPanel contentPanel, CardLayout cardLayout) {
        this.contentPanel = contentPanel;
        this.cardLayout = cardLayout;
    }

    /** Đăng ký một trang mới vào CardLayout với tên thẻ tương ứng. */
    public void registerPage(String cardName, JPanel page) {
        contentPanel.add(page, cardName);
    }

    /** Chuyển sang trang có tên thẻ tương ứng. */
    public void navigateTo(String cardName) {
        cardLayout.show(contentPanel, cardName);
    }
}