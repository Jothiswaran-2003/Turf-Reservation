public class TurfReservation {

    private int id;
    private String customerName;
    private String phone;
    private String date;
    private String timeSlot;
    private double amount;

    // Constructor
    public TurfReservation(String customerName, String phone, String date,
                           String timeSlot, double amount) {
        this.customerName = customerName;
        this.phone = phone;
        this.date = date;
        this.timeSlot = timeSlot;
        this.amount = amount;
    }

    // Getters
    public String getCustomerName() { return customerName; }
    public String getPhone() { return phone; }
    public String getDate() { return date; }
    public String getTimeSlot() { return timeSlot; }
    public double getAmount() { return amount; }
}