package model;

import lib.Util;

/**
 * Ghi lại một bản nhật ký tài chính, được tạo ra mỗi khi
 * một đơn yêu cầu (Offer hoặc Sponsorship) được phê duyệt.
 */
public class Bill {

    public static final String TYPE_INCOME = "INCOME";   // Thu tiền vào quỹ
    public static final String TYPE_OUTCOME = "OUTCOME"; // Chi tiền ra khỏi quỹ

    private String id;
    private String type;
    private String sender;
    private String receiver;
    private String senderAccount;
    private String receiverAccount;
    private double amount;
    private long timestamp;

    public Bill() {}

    /**
     * Constructor dùng khi tạo hóa đơn mới.
     * id được sinh tự động (UUID v4), timestamp = thời điểm hiện tại.
     */
    public Bill(String type, String sender, String receiver,
                String senderAccount, String receiverAccount, double amount) {
        this.id = Util.generateShortId();
        this.type = type;
        this.sender = sender;
        this.receiver = receiver;
        this.senderAccount = senderAccount;
        this.receiverAccount = receiverAccount;
        this.amount = amount;
        this.timestamp = System.currentTimeMillis();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getSenderAccount() {
        return senderAccount;
    }

    public void setSenderAccount(String senderAccount) {
        this.senderAccount = senderAccount;
    }

    public String getReceiverAccount() {
        return receiverAccount;
    }

    public void setReceiverAccount(String receiverAccount) {
        this.receiverAccount = receiverAccount;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}