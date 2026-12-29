import java.util.*;
import java.io.*;

public class HotelReservationSystem {

    static final String FILE_NAME = "reservations.txt";

    static class Reservation {
        int id;
        String name;
        int room;
        int days;

        Reservation(int id, String name, int room, int days) {
            this.id = id;
            this.name = name;
            this.room = room;
            this.days = days;
        }
    }

    static ArrayList<Reservation> reservations = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int nextId = 1;

    static void loadReservations() {
        File file = new File(FILE_NAME);

        if (!file.exists()) return;

        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] data = line.split("\\|", -1);

                if (data.length != 4) continue;

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int room = Integer.parseInt(data[2]);
                int days = Integer.parseInt(data[3]);

                reservations.add(
                    new Reservation(id, name, room, days)
                );

                if (id >= nextId) {
                    nextId = id + 1;
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading reservation records.");
        }
    }

    static void saveReservations() {
        try (PrintWriter writer = new PrintWriter(FILE_NAME)) {
            for (Reservation r : reservations) {
                writer.println(
                    r.id + "|" + r.name + "|" +
                    r.room + "|" + r.days
                );
            }
        } catch (IOException e) {
            System.out.println("Error saving records.");
        }
    }

    static boolean isRoomAvailable(int room) {
        for (Reservation r : reservations) {
            if (r.room == room) {
                return false;
            }
        }
        return true;
    }

    static void displayRooms() {
        System.out.println("\nAvailable Rooms:");

        for (int room = 101; room <= 105; room++) {
            if (isRoomAvailable(room)) {
                System.out.println("Room " + room + " - Available");
            } else {
                System.out.println("Room " + room + " - Booked");
            }
        }
    }

    static void bookRoom() {
        System.out.print("Enter customer name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty() || name.contains("|")) {
            System.out.println("Invalid customer name.");
            return;
        }

        System.out.print("Enter room number (101-105): ");

        int room;
        try {
            room = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid room number.");
            return;
        }

        if (room < 101 || room > 105) {
            System.out.println("Room does not exist.");
            return;
        }

        if (!isRoomAvailable(room)) {
            System.out.println("Room is already booked.");
            return;
        }

        System.out.print("Enter number of days: ");

        int days;
        try {
            days = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number of days.");
            return;
        }

        if (days <= 0) {
            System.out.println("Days must be greater than zero.");
            return;
        }

        Reservation r = new Reservation(
            nextId++, name, room, days
        );

        reservations.add(r);
        saveReservations();

        System.out.println("Booking successful!");
        System.out.println("Reservation ID: " + r.id);
        System.out.println("Total amount: Rs. " + (days * 1500));
    }

    static void viewReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        System.out.println("\n===== RESERVATION DETAILS =====");

        for (Reservation r : reservations) {
            System.out.println(
                "ID: " + r.id +
                " | Name: " + r.name +
                " | Room: " + r.room +
                " | Days: " + r.days +
                " | Amount: Rs. " + (r.days * 1500)
            );
        }
    }

    static void cancelReservation() {
        System.out.print("Enter reservation ID: ");

        int id;
        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid reservation ID.");
            return;
        }

        boolean removed = reservations.removeIf(r -> r.id == id);

        if (removed) {
            saveReservations();
            System.out.println("Reservation cancelled successfully.");
        } else {
            System.out.println("Reservation not found.");
        }
    }

    public static void main(String[] args) {

        loadReservations();

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Display Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. View Reservations");
            System.out.println("4. Cancel Reservation");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    displayRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    viewReservations();
                    break;

                case 4:
                    cancelReservation();
                    break;

                case 5:
                    saveReservations();
                    System.out.println("Thank you for using our system.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}