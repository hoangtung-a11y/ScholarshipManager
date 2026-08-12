package model;

import java.util.UUID;

/**
 * Đại diện cho một đơn xin cấp học bổng từ sinh viên.
 */
public class Offer {

    public static final String STATUS_PENDING = "PENDING";
    public static final String STATUS_ACCEPTED = "ACCEPTED";
    public static final String STATUS_REJECTED = "REJECTED";

    private String id;
    private String studentId;
    private String name;
    private String status;
    private String classId;
    private double gpa;
    private int conduct;
    private String rewards;
    private String description;
    private double amountRequested;
    private ContactInfo contactInfo;

    public Offer() {}

    /**
     * Constructor dùng khi tạo đơn mới (chưa có sẵn id).
     * id được sinh tự động dưới dạng UUID v4 và mặc định status = PENDING.
     */
    public Offer(String studentId, String name, String classId, double gpa, int conduct,
                 String rewards, String description, double amountRequested, ContactInfo contactInfo) {
        this.id = UUID.randomUUID().toString();
        this.studentId = studentId;
        this.name = name;
        this.status = STATUS_PENDING;
        this.classId = classId;
        this.gpa = gpa;
        this.conduct = conduct;
        this.rewards = rewards;
        this.description = description;
        this.amountRequested = amountRequested;
        this.contactInfo = contactInfo;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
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

    public String getClassId() {
        return classId;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public int getConduct() {
        return conduct;
    }

    public void setConduct(int conduct) {
        this.conduct = conduct;
    }

    public String getRewards() {
        return rewards;
    }

    public void setRewards(String rewards) {
        this.rewards = rewards;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getAmountRequested() {
        return amountRequested;
    }

    public void setAmountRequested(double amountRequested) {
        this.amountRequested = amountRequested;
    }

    public ContactInfo getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(ContactInfo contactInfo) {
        this.contactInfo = contactInfo;
    }
}