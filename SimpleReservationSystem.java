import java.util.*;

public class SimpleReservationSystem {
    static class Reservation {
        int id;
        String name;
        String date;
        int guests;

        Reservation(int id, String name, String date, int guests) {
            this.id = id;
            this.name = name;
            this.date = date;
            this.guests = guests;
        }

        public String toString() {
            return id + " - " + name + " - " + date + " - " + guests + " guests";
        }
    }

    static ArrayList<Reservation> reservations = new ArrayList<>();
    static int nextId = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("=== Reservation System ===");
            System.out.println("1. Make Reservation");
            System.out.println("2. View Reservations");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. Update Reservation");
            System.out.println("5. Search by Name");
            System.out.println("6. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1: // Make reservation
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Date: ");
                    String date = sc.nextLine();
                    System.out.print("Guests: ");
                    int guests = sc.nextInt();
                    sc.nextLine();

                    reservations.add(new Reservation(nextId++, name, date, guests));
                    System.out.println("Reservation added!");
                    break;

                case 2: // View all reservations
                    if (reservations.isEmpty()) {
                        System.out.println("No reservations.");
                    } else {
                        for (Reservation r : reservations) {
                            System.out.println(r);
                        }
                    }
                    break;

                case 3: // Cancel reservation
                    System.out.print("Enter Reservation ID to cancel: ");
                    int cancelId = sc.nextInt();
                    sc.nextLine();

                    boolean removed = false;
                    for (int i = 0; i < reservations.size(); i++) {
                        if (reservations.get(i).id == cancelId) {
                            reservations.remove(i);
                            removed = true;
                            System.out.println("Reservation canceled.");
                            break;
                        }
                    }
                    if (!removed) {
                        System.out.println("Reservation not found.");
                    }
                    break;

                case 4: // Update reservation
                    System.out.print("Enter Reservation ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    Reservation updateRes = null;
                    for (Reservation r : reservations) {
                        if (r.id == updateId) {
                            updateRes = r;
                            break;
                        }
                    }
                    if (updateRes != null) {
                        System.out.print("New Date (old: " + updateRes.date + "): ");
                        updateRes.date = sc.nextLine();
                        System.out.print("New Guests (old: " + updateRes.guests + "): ");
                        updateRes.guests = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Reservation updated.");
                    } else {
                        System.out.println("Reservation not found.");
                    }
                    break;

                case 5: // Search by name
                    System.out.print("Enter name to search: ");
                    String searchName = sc.nextLine().toLowerCase();
                    boolean found = false;
                    for (Reservation r : reservations) {
                        if (r.name.toLowerCase().contains(searchName)) {
                            System.out.println(r);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("No reservations found for that name.");
                    }
                    break;

                case 6: // Exit
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        }
    }
}
