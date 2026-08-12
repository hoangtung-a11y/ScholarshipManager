package lib;

import model.Bill;
import model.ContactInfo;
import model.Offer;
import model.Sponsorship;

/**
 * Tạo dữ liệu mẫu nếu file JSON còn trống.
 * Chỉ chạy một lần khi app khởi động lần đầu.
 */
public class DataSeeder {

    public static void seed(Repository<Offer>       offerRepo,
                            Repository<Sponsorship> sponsorRepo,
                            Repository<Bill>        billRepo) {

        seedSponsors(sponsorRepo, billRepo);
        seedOffers(offerRepo, billRepo);
    }

    // ── Nhà tài trợ ──────────────────────────────────────────────
    private static void seedSponsors(Repository<Sponsorship> repo, Repository<Bill> bills) {
        if (!repo.getAll().isEmpty()) return;

        // 2 tài trợ đã duyệt
        Sponsorship s1 = new Sponsorship("Tập đoàn FPT",
                100_000_000, "GPA >= 3.2, chuyên ngành CNTT",
                "Ưu tiên sinh viên năm 3, 4 có định hướng startup.",
                new ContactInfo("0243 795 1234", "scholarship@fpt.com", "FPT Bank 001122334455"));
        s1.setStatus(Sponsorship.STATUS_ACCEPTED);
        repo.add(s1);
        bills.add(new Bill(Bill.TYPE_INCOME, "Tập đoàn FPT", "Quỹ Học Bổng Thanh Bình",
                "FPT Bank 001122334455", "Tài khoản chính của Quỹ", 100_000_000));

        Sponsorship s2 = new Sponsorship("Quỹ Vingroup",
                200_000_000, "GPA >= 3.5, tham gia nghiên cứu khoa học",
                "Học bổng toàn phần cho sinh viên xuất sắc.",
                new ContactInfo("0243 974 5678", "vinfuture@vingroup.net", "Vietcombank 9988776655"));
        s2.setStatus(Sponsorship.STATUS_ACCEPTED);
        repo.add(s2);
        bills.add(new Bill(Bill.TYPE_INCOME, "Quỹ Vingroup", "Quỹ Học Bổng Thanh Bình",
                "Vietcombank 9988776655", "Tài khoản chính của Quỹ", 200_000_000));

        // 2 tài trợ đang chờ duyệt
        repo.add(new Sponsorship("Công ty Viettel",
                50_000_000, "Sinh viên ngành Điện tử - Viễn thông",
                "Hỗ trợ sinh viên nghèo vượt khó.",
                new ContactInfo("1800 1234", "csr@viettel.com.vn", "MB Bank 5544332211")));

        repo.add(new Sponsorship("Ông Nguyễn Hải Đăng",
                30_000_000, "GPA >= 3.0, hoàn cảnh khó khăn",
                "Cá nhân tài trợ theo tâm nguyện.",
                new ContactInfo("0912 345 678", "haidang@gmail.com", "Techcombank 1234567890")));
    }

    // ── Đơn học bổng ─────────────────────────────────────────────
    private static void seedOffers(Repository<Offer> repo, Repository<Bill> bills) {
        if (!repo.getAll().isEmpty()) return;

        // 1 đơn đã duyệt
        Offer o1 = new Offer("20220001", "Nguyễn Văn An", "CNTT-K64",
                3.85, 92, "Giải Nhất HSG Quốc gia Tin học",
                "Gia đình khó khăn, mong nhận hỗ trợ để tập trung học tập.",
                10_000_000,
                new ContactInfo("0901 234 567", "vanan@st.ptit.edu.vn", "Vietcombank 1111222233334444"));
        o1.setStatus(Offer.STATUS_ACCEPTED);
        repo.add(o1);
        bills.add(new Bill(Bill.TYPE_OUTCOME, "Quỹ Học Bổng Thanh Bình", "Nguyễn Văn An",
                "Tài khoản chính của Quỹ", "Vietcombank 1111222233334444", 10_000_000));

        Offer o2 = new Offer("20220001", "Nguyễn Văn An", "CNTT-K64",
                3.85, 92, "Giải Nhất HSG Quốc gia Tin học",
                "Đơn xin học bổng bổ sung học kỳ 2.",
                5_000_000,
                new ContactInfo("0901 234 567", "vanan@st.ptit.edu.vn", "Vietcombank 1111222233334444"));
        o2.setStatus(Offer.STATUS_ACCEPTED);
        repo.add(o2);
        bills.add(new Bill(Bill.TYPE_OUTCOME, "Quỹ Học Bổng Thanh Bình", "Nguyễn Văn An",
                "Tài khoản chính của Quỹ", "Vietcombank 1111222233334444", 5_000_000));

        // 4 đơn đang chờ duyệt
        repo.add(new Offer("20210045", "Trần Thị Bảo Châu", "QTKD-K63",
                3.72, 88, "Giải Ba Olympic Kinh tế",
                "Sinh viên năm 4, cần hỗ trợ để hoàn thành khóa luận tốt nghiệp.",
                8_000_000,
                new ContactInfo("0912 876 543", "baochau@st.ueh.edu.vn", "BIDV 2222333344445555")));

        repo.add(new Offer("20230112", "Lê Hoàng Minh", "KTPM-K65",
                3.55, 85, "",
                "Gia đình đông con, bố mẹ làm nông. Điểm GPA ổn định từ năm nhất.",
                7_500_000,
                new ContactInfo("0978 111 222", "hminh@st.hust.edu.vn", "Agribank 3333444455556666")));

        repo.add(new Offer("20220078", "Phạm Ngọc Yến", "KHMT-K64",
                3.9, 95, "Top 10 ICPC Asia HCM, Giải Khuyến khích Olympic Toán",
                "Thành tích xuất sắc, mong nhận học bổng khuyến học.",
                12_000_000,
                new ContactInfo("0869 333 444", "ngocyen@st.uit.edu.vn", "Sacombank 4444555566667777")));
        repo.add(new Offer("20220080", "Đào Đức An", "CNTT-K67",
                3.9, 100, "Top 10 ICPC Asia Hà Nội, Giải Nhất Olympic Toán, Đập tung nóc đỉnh Olympia",
                "Thành tích học tập của em quá đẳng cấp, mong nhận tất cả học bổng của trường.",
                12_000_000,
                new ContactInfo("0869 333 444", "anlevimatny@st.tlu.edu.vn", "Sacombank 4444555566667777")));
    }
}
