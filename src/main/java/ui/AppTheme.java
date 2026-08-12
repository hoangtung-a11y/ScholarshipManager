package ui;

import java.awt.*;

/**
 * Hệ thống thiết kế: màu sắc, font, kích thước và helper format.
 */
public class AppTheme {

    // ── Màu chính ────────────────────────────────────────────────
    public static final Color PRIMARY         = new Color(0x4361EE);
    public static final Color PRIMARY_LIGHT   = new Color(0xEEF1FD);
    public static final Color PRIMARY_HOVER   = new Color(0x3451D1);
    public static final Color SUCCESS       = new Color(0x2DC653);
    public static final Color SUCCESS_LIGHT = new Color(0xE8F8ED);
    public static final Color DANGER        = new Color(0xE63946);
    public static final Color DANGER_LIGHT  = new Color(0xFEECED);
    public static final Color WARNING       = new Color(0xFF9F1C);
    public static final Color WARNING_LIGHT = new Color(0xFFF4E5);

    // ── Nền & bề mặt ─────────────────────────────────────────────
    public static final Color BG    = new Color(0xF0F2F5);
    public static final Color CARD  = Color.WHITE;
    public static final Color HOVER = new Color(0xF8F9FE);

    // ── Sidebar ───────────────────────────────────────────────────
    public static final Color SIDEBAR_BG   = new Color(0x16213E);
    public static final Color SIDEBAR_ACT  = new Color(0x4361EE);
    public static final Color SIDEBAR_TEXT = new Color(0x8892B0);
    public static final Color SIDEBAR_ACTTEXT = Color.WHITE;

    // ── Văn bản & viền ───────────────────────────────────────────
    public static final Color TEXT     = new Color(0x1D1D1F);
    public static final Color TEXT_SEC = new Color(0x6E6E73);
    public static final Color BORDER   = new Color(0xE5E5EA);

    // ── Font ──────────────────────────────────────────────────────
    public static final Font F_LOGO    = new Font("SansSerif", Font.BOLD,   20);
    public static final Font F_TITLE   = new Font("SansSerif", Font.BOLD,   22);
    public static final Font F_SECTION = new Font("SansSerif", Font.BOLD,   16);
    public static final Font F_BOLD    = new Font("SansSerif", Font.BOLD,   14);
    public static final Font F_BODY    = new Font("SansSerif", Font.PLAIN,  14);
    public static final Font F_SMALL   = new Font("SansSerif", Font.PLAIN,  12);
    public static final Font F_NAV     = new Font("SansSerif", Font.BOLD,   14);

    // ── Kích thước ────────────────────────────────────────────────
    public static final int RADIUS       = 14;
    public static final int SIDEBAR_W    = 220;
    public static final int HEADER_H     = 64;
    public static final int CARD_PAD     = 16;

    // ── Format tiền tệ ───────────────────────────────────────────
    public static String formatMoney(double amount) {
        if (amount >= 1_000_000) {
            return String.format("%,.1f tr VNĐ", amount / 1_000_000);
        }
        return String.format("%,.0f VNĐ", amount);
    }

    public static String formatMoneyFull(double amount) {
        return String.format("%,.0f VNĐ", amount);
    }

    public static String formatDate(long timestamp) {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm");
        return sdf.format(new java.util.Date(timestamp));
    }
}
