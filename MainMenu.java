// MainMenu.java
// Part 1 text menu

import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        CarHireSystem system = new CarHireSystem();
        int choice;

        do {
            System.out.println("\n===== CAR HIRE SYSTEM =====");
            System.out.println("1. Add Car");
            System.out.println("2. View All Cars");
            System.out.println("3. Book a Car");
            System.out.println("4. View All Bookings");
            System.out.println("5. Check Car Status");
            System.out.println("6. Return Car");
            System.out.println("7. Save Data");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(input.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter Car ID: ");
                        String carId = input.nextLine();

                        System.out.print("Enter Model: ");
                        String model = input.nextLine();

                        System.out.print("Enter Brand: ");
                        String brand = input.nextLine();

                        system.addCar(carId, model, brand);
                        break;

                    case 2:
                        system.viewAllCars();
                        break;

                    case 3:
                        System.out.print("Enter Booking ID: ");
                        String bookingId = input.nextLine();

                        System.out.print("Enter Car ID: ");
                        String bookedCarId = input.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String customerName = input.nextLine();

                        System.out.print("Enter Start Date: ");
                        String startDate = input.nextLine();

                        System.out.print("Enter Return Date: ");
                        String returnDate = input.nextLine();

                        system.bookCar(bookingId, bookedCarId, customerName, startDate, returnDate);
                        break;

                    case 4:
                        system.viewAllBookings();
                        break;

                    case 5:
                        System.out.print("Enter Car ID: ");
                        String statusCarId = input.nextLine();
                        system.checkCarStatus(statusCarId);
                        break;

                    case 6:
                        System.out.print("Enter Booking ID to return: ");
                        String returnBookingId = input.nextLine();
                        system.returnCar(returnBookingId);
                        break;

                    case 7:
                        system.saveAllData();
                        break;

                    case 8:
                        system.saveAllData();
                        System.out.println("Program closed.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a number only.");
                choice = 0;
            }

        } while (choice != 8);

        input.close();
    }
}
