// Booking.java
// Stores one booking's details

public class Booking {
    private String bookingId;
    private String carId;
    private String customerName;
    private String startDate;
    private String returnDate;

    public Booking(String bookingId, String carId, String customerName, String startDate, String returnDate) {
        this.bookingId = bookingId;
        this.carId = carId;
        this.customerName = customerName;
        this.startDate = startDate;
        this.returnDate = returnDate;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getCarId() {
        return carId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public String toString() {
        return "Booking ID: " + bookingId +
               ", Car ID: " + carId +
               ", Customer Name: " + customerName +
               ", Start Date: " + startDate +
               ", Return Date: " + returnDate;
    }

    public String toJson() {
        return "{\"bookingId\":\"" + bookingId + "\",\"carId\":\"" + carId +
               "\",\"customerName\":\"" + customerName + "\",\"startDate\":\"" + startDate +
               "\",\"returnDate\":\"" + returnDate + "\"}";
    }
}
