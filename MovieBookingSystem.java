import java.util.*;

class Customer {
    String name;
    int seatNumber;

    Customer(String name, int seatNumber) {
        this.name = name;
        this.seatNumber = seatNumber;
    }

    void display() {
        System.out.println("Customer: " + name + " Seat: " + seatNumber);
    }
}

class Show {
    String movieName;
    int totalSeats;
    ArrayList<Customer> customers = new ArrayList<>();

    Show(String movieName, int totalSeats) {
        this.movieName = movieName;
        this.totalSeats = totalSeats;
    }

    void bookSeat(String name, int seat) throws Exception {

        if (seat > totalSeats || seat <= 0) {
            throw new Exception("Invalid Seat Number");
        }

        for (Customer c : customers) {
            if (c.seatNumber == seat) {
                throw new Exception("Seat already booked");
            }
        }

        customers.add(new Customer(name, seat));
        System.out.println("Seat booked successfully");
    }

    void showBookings() {

        if (customers.isEmpty()) {
            System.out.println("No bookings yet");
            return;
        }

        for (Customer c : customers) {
            c.display();
        }
    }
}

public class MovieBookingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Show show = new Show("Avengers", 10);

        while (true) {

            System.out.println("\n--- Movie Ticket Booking ---");
            System.out.println("1. Book Ticket");
            System.out.println("2. View Bookings");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            try {

                switch (ch) {

                    case 1:
                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Seat Number: ");
                        int seat = sc.nextInt();

                        show.bookSeat(name, seat);
                        break;

                    case 2:
                        show.showBookings();
                        break;

                    case 3:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}