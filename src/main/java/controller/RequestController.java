package controller;

import lib.Repository;
import model.Bill;
import model.ContactInfo;
import model.Offer;
import model.Sponsorship;

/**
 * Xử lý logic nghiệp vụ khi người dùng Duyệt (Accept) hoặc Từ chối (Reject)
 * một đơn yêu cầu - theo đúng luồng ở mục 4.2 và 4.3 của đặc tả.
 */
public class RequestController {

    public static final String FUND_NAME = "Quỹ Học Bổng Scholarship Manager";
    public static final String FUND_ACCOUNT = "Tài khoản chính của Quỹ";

    private final Repository<Offer> offerRepository;
    private final Repository<Sponsorship> sponsorshipRepository;
    private final Repository<Bill> billRepository;
    private final BudgetController budgetController;

    public RequestController(Repository<Offer> offerRepository,
                             Repository<Sponsorship> sponsorshipRepository,
                             Repository<Bill> billRepository,
                             BudgetController budgetController) {
        this.offerRepository = offerRepository;
        this.sponsorshipRepository = sponsorshipRepository;
        this.billRepository = billRepository;
        this.budgetController = budgetController;
    }

    /**
     * Duyệt một đề nghị tài trợ: chuyển trạng thái -> ACCEPTED,
     * tạo hóa đơn INCOME tương ứng và ghi xuống file.
     */
    public void approveSponsorship(Sponsorship sponsorship) {
        sponsorship.setStatus(Sponsorship.STATUS_ACCEPTED);
        sponsorshipRepository.save();

        ContactInfo contact = sponsorship.getContactInfo();
        String senderAccount = contact != null ? contact.getBank() : "";

        Bill bill = new Bill(
                Bill.TYPE_INCOME,
                sponsorship.getName(),
                FUND_NAME,
                senderAccount,
                FUND_ACCOUNT,
                sponsorship.getAmount()
        );
        billRepository.add(bill);
    }

    /**
     * Duyệt một đơn xin học bổng.
     *
     * @return true nếu duyệt thành công; false nếu quỹ KHÔNG đủ tiền
     *         (trường hợp này KHÔNG thay đổi trạng thái đơn và KHÔNG tạo Bill).
     */
    public boolean approveOffer(Offer offer) {
        if (!budgetController.hasEnoughFundFor(offer.getAmountRequested())) {
            return false;
        }

        offer.setStatus(Offer.STATUS_ACCEPTED);
        offerRepository.save();

        ContactInfo contact = offer.getContactInfo();
        String receiverAccount = contact != null ? contact.getBank() : "";

        Bill bill = new Bill(
                Bill.TYPE_OUTCOME,
                FUND_NAME,
                offer.getName(),
                FUND_ACCOUNT,
                receiverAccount,
                offer.getAmountRequested()
        );
        billRepository.add(bill);
        return true;
    }

    /** Từ chối một đơn xin học bổng: chỉ đổi trạng thái, KHÔNG tạo Bill. */
    public void rejectOffer(Offer offer) {
        offer.setStatus(Offer.STATUS_REJECTED);
        offerRepository.save();
    }

    /** Từ chối một đề nghị tài trợ: chỉ đổi trạng thái, KHÔNG tạo Bill. */
    public void rejectSponsorship(Sponsorship sponsorship) {
        sponsorship.setStatus(Sponsorship.STATUS_REJECTED);
        sponsorshipRepository.save();
    }
}