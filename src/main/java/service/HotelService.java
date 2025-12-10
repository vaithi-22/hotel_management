package service;

import entity.Room;
import entity.RoomType;

import java.util.Scanner;

public class HotelService {
    public static final RoomType[] rooms = new RoomType[8];
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeRooms();
        System.out.println("\n welcome to Raj hotel");

        while (true) {
            System.out.println("\n--- MAIN MENU for HMS ---");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Order Food");
            System.out.println("4. Checkout & Bill");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    viewAvailableRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    orderFood();
                    break;
                case 4:
                    checkout();
                    break;
                case 5:
                    System.out.println("Thank you for using the system.");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }


    // Initialize the hotel with some dummy rooms
    public static void initializeRooms() {
        rooms[1] = new RoomType(1, "singleRoom");
        rooms[2] = new RoomType(2, "doubleRoom");
        rooms[3] = new RoomType(3, "deluxeRoom");
        rooms[4] = new RoomType(4, "doubleDeluxeRoom");
        rooms[5] = new RoomType(5, "singleRoom");
        rooms[6] = new RoomType(6, "doubleDeluxeRoom");
        rooms[7] = new RoomType(7, "doubleDeluxeRoom");

    }

    public static void viewAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        boolean found = false;
        for (int i = 1; i < rooms.length; i++) {
            if (!rooms[i].isBooked()) {
                System.out.println("Room " + rooms[i].getRoomNumber() + " (" + rooms[i].getRoomType() + ")");
                found = true;
            }
        }
        if (!found) System.out.println("All rooms are currently booked.");

    }

    public static void bookRoom() {
        System.out.print("Enter Room Number to book (1-7): ");
        int roomNum = scanner.nextInt();

        if (isValidRoom(roomNum)) {
            if (!rooms[roomNum].isBooked) {
                System.out.print("Enter Guest Name: ");
                scanner.nextLine(); // Consume newline
                String name = scanner.nextLine();
                System.out.print("Enter Contact Number: ");
                String contact = scanner.next();
                System.out.print("Enter email: ");
                String email = scanner.next();

                rooms[roomNum].bookRoom(name, contact, email);
            } else {
                System.out.println("Sorry, Room " + roomNum + " is already occupied.");
            }
        } else {
            System.out.println("Invalid Room Number.");
        }

    }

    public static boolean isValidRoom(int roomNum) {
        return roomNum >= 1 && roomNum < rooms.length;
    }

    public static void orderFood() {
        System.out.print("Enter Room Number for food order: ");
        int roomNum = scanner.nextInt();

        if (isValidRoom(roomNum) && rooms[roomNum].isBooked) {
            System.out.println("1. Sandwich ($10)");
            System.out.println("2. Pasta ($15)");
            System.out.println("3. Biryani with Drink ($25)");
            System.out.println("4. Drinks ($5)");
            System.out.print("Select item: ");
            int item = scanner.nextInt();

            double price = 0;
            if (item == 1) price = 10;
            else if (item == 2) price = 15;
            else if (item == 3) price = 25;
            else if (item == 4) price = 5;
            else System.out.println("Invalid Item.");

            if (price > 0) {
                rooms[roomNum].orderFood(price);
                System.out.println("Food ordered. Added $" + price + " to the bill.");
            }
        } else {
            System.out.println("Room is empty or invalid.");
        }
    }


    public static void checkout() {
        System.out.print("\nEnter Room Number for Checkout: ");
        int roomNum = scanner.nextInt();

        if (isValidRoom(roomNum) && rooms[roomNum].isBooked) {
            Room r = rooms[roomNum];
            double roomPrice = ((r.roomType.equals("Single")) ? 100 : 150);
            double total = roomPrice + r.foodBill;


            System.out.println("\n--- BILL RECEIPT ---");
            System.out.println("Guest Name: " + r.guestName);
            System.out.println("Room Rent (" + r.roomType + "): $" + roomPrice);
            System.out.println("Food Charges: $" + r.foodBill);
            System.out.println("---------------------");
            System.out.println("TOTAL AMOUNT DUE: $" + total);

            System.out.println("---------------------");

            r.checkout(); // Clear room data
            System.out.println("Checkout successful. Room is now available.");
        } else {
            System.out.println("Room is empty or invalid.");
        }

    }
}
