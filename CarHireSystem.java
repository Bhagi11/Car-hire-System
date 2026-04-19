// CarHireSystem.java
// Uses collection classes, exceptions and file handling

import java.util.ArrayList;
import java.io.*;

public class CarHireSystem {
    // Collection classes
    private ArrayList<Car> cars;
    private ArrayList<Booking> bookings;

    public CarHireSystem() {
        cars = new ArrayList<Car>();
        bookings = new ArrayList<Booking>();

        loadCars();
        loadBookings();
    }

    public void addCar(String carId, String model, String brand) {
        if (carId.equals("") || model.equals("") || brand.equals("")) {
            System.out.println("Fields cannot be empty.");
            return;
        }

        if (findCarById(carId) != null) {
            System.out.println("Car ID already exists.");
            return;
        }

        Car car = new Car(carId, model, brand, true);
        cars.add(car);
        System.out.println("Car added successfully.");
    }

    public Car findCarById(String carId) {
        for (int i = 0; i < cars.size(); i++) {
            if (cars.get(i).getCarId().equalsIgnoreCase(carId)) {
                return cars.get(i);
            }
        }
        return null;
    }

    public Booking findBookingById(String bookingId) {
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getBookingId().equalsIgnoreCase(bookingId)) {
                return bookings.get(i);
            }
        }
        return null;
    }

    public void viewAllCars() {
        if (cars.size() == 0) {
            System.out.println("No cars found.");
            return;
        }

        for (int i = 0; i < cars.size(); i++) {
            System.out.println(cars.get(i));
        }
    }

    public void viewAllBookings() {
        if (bookings.size() == 0) {
            System.out.println("No bookings found.");
            return;
        }

        for (int i = 0; i < bookings.size(); i++) {
            System.out.println(bookings.get(i));
        }
    }

    public void bookCar(String bookingId, String carId, String customerName, String startDate, String returnDate) {
        if (bookingId.equals("") || carId.equals("") || customerName.equals("")
                || startDate.equals("") || returnDate.equals("")) {
            System.out.println("All booking fields are required.");
            return;
        }

        if (findBookingById(bookingId) != null) {
            System.out.println("Booking ID already exists.");
            return;
        }

        Car car = findCarById(carId);

        if (car == null) {
            System.out.println("Car not found.");
            return;
        }

        if (!car.isAvailable()) {
            System.out.println("Car is already booked.");
            return;
        }

        Booking booking = new Booking(bookingId, carId, customerName, startDate, returnDate);
        bookings.add(booking);
        car.setAvailable(false);

        System.out.println("Car booked successfully.");
    }

    public void checkCarStatus(String carId) {
        Car car = findCarById(carId);

        if (car == null) {
            System.out.println("Car not found.");
            return;
        }

        if (car.isAvailable()) {
            System.out.println("Car is at the depot and available.");
        } else {
            Booking currentBooking = null;

            for (int i = 0; i < bookings.size(); i++) {
                if (bookings.get(i).getCarId().equalsIgnoreCase(carId)) {
                    currentBooking = bookings.get(i);
                }
            }

            if (currentBooking != null) {
                System.out.println("Car is booked by " + currentBooking.getCustomerName()
                        + ". Return date: " + currentBooking.getReturnDate());
            } else {
                System.out.println("Car is booked.");
            }
        }
    }

    public void returnCar(String bookingId) {
        Booking booking = findBookingById(bookingId);

        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        Car car = findCarById(booking.getCarId());
        if (car != null) {
            car.setAvailable(true);
        }

        bookings.remove(booking);
        System.out.println("Car returned successfully.");
    }

    public void saveAllData() {
        saveCars();
        saveBookings();
        System.out.println("All data saved successfully.");
    }

    public void saveCars() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("cars.json"));
            writer.println("[");

            for (int i = 0; i < cars.size(); i++) {
                writer.print("  " + cars.get(i).toJson());
                if (i < cars.size() - 1) {
                    writer.println(",");
                } else {
                    writer.println();
                }
            }

            writer.println("]");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving cars file.");
        }
    }

    public void saveBookings() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("bookings.json"));
            writer.println("[");

            for (int i = 0; i < bookings.size(); i++) {
                writer.print("  " + bookings.get(i).toJson());
                if (i < bookings.size() - 1) {
                    writer.println(",");
                } else {
                    writer.println();
                }
            }

            writer.println("]");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving bookings file.");
        }
    }

    public void loadCars() {
        File file = new File("cars.json");

        if (!file.exists()) {
            return;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            String json = "";

            while ((line = reader.readLine()) != null) {
                json = json + line.trim();
            }
            reader.close();

            json = json.replace("[", "").replace("]", "").trim();

            if (json.length() == 0) {
                return;
            }

            String[] items = json.split("\\},\\{");

            for (int i = 0; i < items.length; i++) {
                String item = items[i];

                if (!item.startsWith("{")) {
                    item = "{" + item;
                }
                if (!item.endsWith("}")) {
                    item = item + "}";
                }

                String carId = getJsonValue(item, "carId");
                String model = getJsonValue(item, "model");
                String brand = getJsonValue(item, "brand");
                String availableText = getJsonValue(item, "available");

                boolean available = Boolean.parseBoolean(availableText);

                if (!carId.equals("")) {
                    cars.add(new Car(carId, model, brand, available));
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading cars file.");
        } catch (Exception e) {
            System.out.println("Invalid cars file format.");
        }
    }

    public void loadBookings() {
        File file = new File("bookings.json");

        if (!file.exists()) {
            return;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            String json = "";

            while ((line = reader.readLine()) != null) {
                json = json + line.trim();
            }
            reader.close();

            json = json.replace("[", "").replace("]", "").trim();

            if (json.length() == 0) {
                return;
            }

            String[] items = json.split("\\},\\{");

            for (int i = 0; i < items.length; i++) {
                String item = items[i];

                if (!item.startsWith("{")) {
                    item = "{" + item;
                }
                if (!item.endsWith("}")) {
                    item = item + "}";
                }

                String bookingId = getJsonValue(item, "bookingId");
                String carId = getJsonValue(item, "carId");
                String customerName = getJsonValue(item, "customerName");
                String startDate = getJsonValue(item, "startDate");
                String returnDate = getJsonValue(item, "returnDate");

                if (!bookingId.equals("")) {
                    bookings.add(new Booking(bookingId, carId, customerName, startDate, returnDate));
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading bookings file.");
        } catch (Exception e) {
            System.out.println("Invalid bookings file format.");
        }
    }

    private String getJsonValue(String jsonObject, String key) {
        String searchText = "\"" + key + "\":";
        int startIndex = jsonObject.indexOf(searchText);

        if (startIndex == -1) {
            return "";
        }

        startIndex = startIndex + searchText.length();

        if (startIndex < jsonObject.length() && jsonObject.charAt(startIndex) == '\"') {
            startIndex++;
            int endIndex = jsonObject.indexOf("\"", startIndex);

            if (endIndex == -1) {
                return "";
            }

            return jsonObject.substring(startIndex, endIndex);
        } else {
            int endIndex = jsonObject.indexOf(",", startIndex);

            if (endIndex == -1) {
                endIndex = jsonObject.indexOf("}", startIndex);
            }

            if (endIndex == -1) {
                return "";
            }

            return jsonObject.substring(startIndex, endIndex).trim();
        }
    }
}
