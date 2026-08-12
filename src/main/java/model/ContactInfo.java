package model;
/**
 * Lớp bổ trợ chứa thông tin liên lạc và giao dịch ngân hàng
 * của một đối tác (sinh viên hoặc nhà tài trợ).
 */
public class ContactInfo {

    private String phone;
    private String email;
    private String bank;

    public ContactInfo() {
    }

    public ContactInfo(String phone, String email, String bank) {
        this.phone = phone;
        this.email = email;
        this.bank = bank;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    @Override
    public String toString() {
        return "ContactInfo{phone='" + phone + "', email='" + email + "', bank='" + bank + "'}";
    }
}