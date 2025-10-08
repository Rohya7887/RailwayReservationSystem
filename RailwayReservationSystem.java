import java.io.*;
import java.util.*;

public class RailwayReservationSystem {
    private static List<Train> trains = new ArrayList<>();
    private static List<Booking> bookings = new ArrayList<>();
    private static int bookingCounter = 1;
    private static int passengerCounter = 1;

    private static final String TRAINS_FILE = "trains.dat";
    private static final String BOOKINGS_FILE = "bookings.dat";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Load data from files
        loadData();

        // जर train list रिकामी असेल तर default trains add करायच्या
        if (trains.isEmpty()) {
            trains.add(new Train(101, "Mumbai", "Pune", 250, 50));
            trains.add(new Train(102, "Pune", "Delhi", 1200, 100));
            trains.add(new Train(103, "Delhi", "Goa", 1500, 75));
        }

        while (true) {
            System.out.println("\n=== Railway Reservation System ===");
            System.out.println("1. Show All Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. Show All Bookings");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. Save & Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> showAllTrains();
                case 2 -> bookTicket(sc);
                case 3 -> showAllBookings();
                case 4 -> cancelTicket(sc);
                case 5 -> {
                    saveData();
                    System.out.println("Data saved. Exiting system...");
                    return;
                }
                default -> System.out.println("Invalid Choice!");
            }
        }
    }

    // Save data to files
    private static void saveData() {
        try (ObjectOutputStream out1 = new ObjectOutputStream(new FileOutputStream(TRAINS_FILE));
             ObjectOutputStream out2 = new ObjectOutputStream(new FileOutputStream(BOOKINGS_FILE))) {

            out1.writeObject(trains);
            out2.writeObject(bookings);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load data from files
    private static void loadData() {
        try (ObjectInputStream in1 = new ObjectInputStream(new FileInputStream(TRAINS_FILE));
             ObjectInputStream in2 = new ObjectInputStream(new FileInputStream(BOOKINGS_FILE))) {

            trains = (List<Train>) in1.readObject();
            bookings = (List<Booking>) in2.readObject();

            // counters update karayche (max id peksha ek jast)
            bookingCounter = bookings.stream().mapToInt(Booking::getBookingId).max().orElse(0) + 1;
            passengerCounter = bookings.stream().mapToInt(b -> b.getPassenger().getPassengerId()).max().orElse(0) + 1;

        } catch (Exception e) {
            System.out.println("No previous data found, starting fresh...");
        }
    }

    // Method to show trains
    private static void showAllTrains() {
        System.out.println("\nAvailable Trains:");
        for (Train t : trains) {
            System.out.println(t);
        }
    }

    // Method to book ticket
    private static void bookTicket(Scanner sc) {
        System.out.print("Enter Train No: ");
        int trainNo = sc.nextInt();

        Train selectedTrain = null;
        for (Train t : trains) {
            if (t.getTrainNo() == trainNo && t.getSeats() > 0) {
                selectedTrain = t;
                break;
            }
        }

        if (selectedTrain == null) {
            System.out.println("Train not found or No seats available!");
            return;
        }

        sc.nextLine(); // buffer clear
        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine(); // buffer clear
        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        Passenger p = new Passenger(passengerCounter++, name, age, gender);
        Booking b = new Booking(bookingCounter++, p, selectedTrain);

        bookings.add(b);
        selectedTrain.setSeats(selectedTrain.getSeats() - 1); // seat kam karne
        System.out.println("✅ Ticket Booked Successfully! " + b);
    }

    // Show All Bookings
    private static void showAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No Bookings Found!");
        } else {
            for (Booking b : bookings) {
                System.out.println(b);
            }
        }
    }

    // Cancel Ticket
    private static void cancelTicket(Scanner sc) {
        System.out.print("Enter Booking ID to cancel: ");
        int id = sc.nextInt();

        Booking toRemove = null;
        for (Booking b : bookings) {
            if (b.getBookingId() == id) {
                toRemove = b;
                break;
            }
        }

        if (toRemove != null) {
            bookings.remove(toRemove);
            Train t = toRemove.getTrain();
            t.setSeats(t.getSeats() + 1); // seat wapas karne
            System.out.println("❌ Booking Cancelled Successfully!");
        } else {
            System.out.println("Booking ID Not Found!");
        }
    }
}
