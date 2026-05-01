import java.util.Scanner;

class Ride {
    int id;
    String pickup, drop;
    double fare;

    Ride(int id, String p, String d, double f) {
        this.id = id;
        pickup = p;
        drop = d;
        fare = f;
    }
}

class Node {
    Ride ride;
    Node next;

    Node(Ride r) {
        ride = r;
        next = null;
    }
}

class RideHistory {
    Node head;

    void addRide(Ride r) {
        Node n = new Node(r);

        if (head == null) {
            head = n;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = n;
    }

    void displayRides() {
        if (head == null) {
            System.out.println("No rides found.");
            return;
        }

        Node temp = head;
        while (temp != null) {
            System.out.println("ID: " + temp.ride.id + " Pickup: " + temp.ride.pickup + " Drop: " + temp.ride.drop + " Fare: " + temp.ride.fare);
            temp = temp.next;
        }
    }

    void deleteLastRide() {
        if (head == null) {
            System.out.println("No rides to delete.");
            return;
        }

        if (head.next == null) {
            head = null;
            System.out.println("Last ride deleted.");
            return;
        }

        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;
        System.out.println("Last ride deleted.");
    }

    void searchRide(String loc) {
        Node temp = head;
        boolean found = false;

        while (temp != null) {
            if (temp.ride.pickup.equalsIgnoreCase(loc) ||
                    temp.ride.drop.equalsIgnoreCase(loc)) {

                System.out.println("Found Ride -> ID: " + temp.ride.id + " Pickup: " + temp.ride.pickup + " Drop: " + temp.ride.drop + " Fare: " + temp.ride.fare);
                found = true;
            }
            temp = temp.next;
        }

        if (!found) {
            System.out.println("Ride not found.");
        }
    }

    void reverseHistory() {
        Node prev = null, curr = head, next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;
        System.out.println("Ride history reversed.");
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RideHistory history = new RideHistory();

        int choice;

        do {
            System.out.println("\n--- Ride Booking History System ---");
            System.out.println("1. Add Ride");
            System.out.println("2. Display Rides");
            System.out.println("3. Delete Last Ride");
            System.out.println("4. Search Ride");
            System.out.println("5. Reverse History");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Ride ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Pickup Location: ");
                    String pickup = sc.nextLine();

                    System.out.print("Enter Drop Location: ");
                    String drop = sc.nextLine();

                    System.out.print("Enter Fare: ");
                    double fare = sc.nextDouble();

                    history.addRide(new Ride(id, pickup, drop, fare));
                    System.out.println("Ride Added.");
                    break;

                case 2:
                    history.displayRides();
                    break;

                case 3:
                    history.deleteLastRide();
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Enter Location to Search: ");
                    String loc = sc.nextLine();
                    history.searchRide(loc);
                    break;

                case 5:
                    history.reverseHistory();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 6);

        sc.close();
    }
}