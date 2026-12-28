import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] rooms = {"Hyderabadi Room", "Royal Room", "Sky View Room"};
        int[] price = {1500, 2500, 4000};
        boolean[] booked = {false, false, false};
        String[] guest = {"", "", ""};
        int[] days = {0, 0, 0};
        int[] foodBill = {0, 0, 0};

        System.out.println("=== Rohit Grand Hotel, Hyderabad ===");
        System.out.println("Welcome! Biryani free on Deluxe booking");

        while (true) {
            System.out.println("\n1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Order Food");
            System.out.println("4. View Bill");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                for (int i = 0; i < rooms.length; i++) {
                    System.out.println((i + 1) + ". " + rooms[i] + " - Rs." + price[i] + "/day - " + (booked[i] ? "Booked by " + guest[i] : "Available"));
                }
            } else if (choice == 2) {
                System.out.print("Enter room number (1-3): ");
                int room = sc.nextInt() - 1;
                sc.nextLine();
                if (room >= 0 && room < 3 && !booked[room]) {
                    System.out.print("Enter your name: ");
                    guest[room] = sc.nextLine();
                    System.out.print("How many days? ");
                    days[room] = sc.nextInt();
                    booked[room] = true;
                    System.out.println("Room booked for " + guest[room] + " for " + days[room] + " days!");
                } else {
                    System.out.println("Sorry, this room is not available.");
                }
            } else if (choice == 3) {
                System.out.print("Enter your room number (1-3): ");
                int room = sc.nextInt() - 1;
                if (room >= 0 && room < 3 && booked[room]) {
                    System.out.println("1. Hyderabadi Biryani - Rs.300");
                    System.out.println("2. Irani Chai + Osmania Biscuit - Rs.100");
                    System.out.println("3. Double ka Meetha - Rs.150");
                    System.out.print("Choose food: ");
                    int food = sc.nextInt();
                    if (food == 1) foodBill[room] += 300;
                    else if (food == 2) foodBill[room] += 100;
                    else if (food == 3) foodBill[room] += 150;
                    System.out.println("Food ordered! It will come to your room.");
                } else {
                    System.out.println("First book a room.");
                }
            } else if (choice == 4) {
                System.out.print("Enter your room number (1-3): ");
                int room = sc.nextInt() - 1;
                sc.nextLine();
                if (room >= 0 && room < 3 && booked[room]) {
                    int roomBill = price[room] * days[room];
                    int total = roomBill + foodBill[room];
                    System.out.println("\n--- Bill for " + guest[room] + " ---");
                    System.out.println("Room: Rs." + roomBill);
                    System.out.println("Food: Rs." + foodBill[room]);
                    System.out.print("Enter discount code (or press Enter): ");
                    String code = sc.nextLine();
                    if (code.equalsIgnoreCase("ROHIT10")) {
                        int discount = total * 10 / 100;
                        total = total - discount;
                        System.out.println("Discount: -Rs." + discount);
                    }
                    System.out.println("Total to pay: Rs." + total);
                } else {
                    System.out.println("This room is not booked.");
                }
            } else if (choice == 5) {
                System.out.print("Enter room number to cancel (1-3): ");
                int room = sc.nextInt() - 1;
                if (room >= 0 && room < 3 && booked[room]) {
                    booked[room] = false;
                    guest[room] = "";
                    days[room] = 0;
                    foodBill[room] = 0;
                    System.out.println("Booking cancelled!");
                } else {
                    System.out.println("This room is not booked.");
                }
            } else if (choice == 6) {
                System.out.println("Thank you for visiting Rohit Grand Hotel!");
                break;
            } else {
                System.out.println("Invalid option.");
            }
        }
        sc.close();
    }
}