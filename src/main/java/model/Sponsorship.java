package model;

import java.util.UUID;

/**
 * Đại diện cho một khoản đề xuất đóng góp từ nhà tài trợ.
 */
public class Sponsorship {

    public static final String STATUS_PENDING = "PENDING";
    public static final String STATUS_ACCEPTED = "ACCEPTED";
    public static final String STATUS_REJECTED = "REJECTED";

    private String id;
    private String name;
    private String status;
    private double amount;
    private String condition;
    private String description;
    private ContactInfo contactInfo;

    public Sponsorship() {}

    /**
     * Constructor dùng khi tạo đề nghị tài trợ mới.
     * id được sinh tự động (UUID v4), status mặc định = PENDING.
     */
    public Sponsorship(String name, double amount, String condition, String description, ContactInfo contactInfo) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.status = STATUS_PENDING;
        this.amount = amount;
        this.condition = condition;
        this.description = description;
        this.contactInfo = contactInfo;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ContactInfo getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(ContactInfo contactInfo) {
        this.contactInfo = contactInfo;
    }
}