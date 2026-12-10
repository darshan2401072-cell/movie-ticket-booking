
import java.util.Scanner;

public class MovieTicket {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Movie Name: ");
        String movieName = sc.nextLine();

        System.out.print("Enter Ticket Price: ");
        double ticketPrice = sc.nextDouble();

        System.out.print("Enter Number of Tickets: ");
        int tickets = sc.nextInt();

        Booking b = new Booking(movieName, ticketPrice, tickets);

        System.out.println("\n--- Movie Ticket Details ---");
        b.displayMovie();

        sc.close();
    }
}

class Movie {
    String movieName;
    double ticketPrice;

    Movie(String movieName, double ticketPrice) {
        this.movieName = movieName;
        this.ticketPrice = ticketPrice;
    }

    void displayMovie() {
        System.out.println("Movie: " + movieName);
        System.out.println("Ticket Price: " + ticketPrice);
    }
}

class Booking extends Movie {

    private int tickets;

    Booking(String movieName, double ticketPrice, int tickets) {
        super(movieName, ticketPrice);
        this.tickets = tickets;
    }

    public int getTickets() {
        return tickets;
    }

    @Override
    void displayMovie() {
        super.displayMovie();
        System.out.println("Number of Tickets: " + tickets);
        System.out.println("Total Amount: " + (ticketPrice * tickets));
    }
}