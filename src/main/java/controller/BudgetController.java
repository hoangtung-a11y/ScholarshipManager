package controller;

import lib.Repository;
import model.Bill;

import java.util.List;

/**
 * Tính toán ngân sách (số dư quỹ) một cách động (Computed State)
 * dựa hoàn toàn trên danh sách hóa đơn đã có, KHÔNG lưu trong một
 * biến tĩnh riêng - đúng theo mục 4.1 của đặc tả:
 *
 *      Tổng quỹ = Σ(Bill.amount khi type = INCOME)
 *               - Σ(Bill.amount khi type = OUTCOME)
 */
public class BudgetController {

    private final Repository<Bill> billRepository;

    public BudgetController(Repository<Bill> billRepository) {
        this.billRepository = billRepository;
    }

    /** Tính số dư quỹ hiện tại bằng cách quét toàn bộ hóa đơn. */
    public double getCurrentBalance() {
        List<Bill> bills = billRepository.getAll();
        double total = 0.0;
        for (Bill bill : bills) {
            if (Bill.TYPE_INCOME.equals(bill.getType())) {
                total += bill.getAmount();
            } else if (Bill.TYPE_OUTCOME.equals(bill.getType())) {
                total -= bill.getAmount();
            }
        }
        return total;
    }

    /** Kiểm tra quỹ có đủ để chi ra một khoản tiền cho trước hay không. */
    public boolean hasEnoughFundFor(double amount) {
        return getCurrentBalance() >= amount;
    }

    /** Tổng tiền đã thu vào quỹ (chỉ tính các hóa đơn INCOME). */
    public double getTotalIncome() {
        return billRepository.getAll().stream()
                .filter(bill -> Bill.TYPE_INCOME.equals(bill.getType()))
                .mapToDouble(Bill::getAmount)
                .sum();
    }

    /** Tổng tiền đã chi ra từ quỹ (chỉ tính các hóa đơn OUTCOME). */
    public double getTotalOutcome() {
        return billRepository.getAll().stream()
                .filter(bill -> Bill.TYPE_OUTCOME.equals(bill.getType()))
                .mapToDouble(Bill::getAmount)
                .sum();
    }
}