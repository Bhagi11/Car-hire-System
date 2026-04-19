// Car.java
// Stores one car's details

public class Car {
    private String carId;
    private String model;
    private String brand;
    private boolean available;

    public Car(String carId, String model, String brand, boolean available) {
        this.carId = carId;
        this.model = model;
        this.brand = brand;
        this.available = available;
    }

    public String getCarId() {
        return carId;
    }

    public String getModel() {
        return model;
    }

    public String getBrand() {
        return brand;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String toString() {
        String status;
        if (available) {
            status = "Available";
        } else {
            status = "Booked";
        }

        return "Car ID: " + carId +
               ", Model: " + model +
               ", Brand: " + brand +
               ", Status: " + status;
    }

    public String toJson() {
        return "{\"carId\":\"" + carId + "\",\"model\":\"" + model +
               "\",\"brand\":\"" + brand + "\",\"available\":" + available + "}";
    }
}
