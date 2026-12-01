import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private boolean[] seats;

    Reservation(int totalSeats) {
        seats = new boolean[totalSeats+1];
    }

    void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {
        if (seatNumber<1 || seatNumber>=seats.length) {
            throw new IllegalArgumentException(
                "Invalid seat number: " + seatNumber + ". Enter a seat between 1 and " + (seats.length-1)
            );
        }

        if (seats[seatNumber]) {
            throw new SeatAlreadyBookedException("Seat " + seatNumber + " is already booked");
        }

        seats[seatNumber]=true;
        System.out.println("Seat" + seatNumber + " reserved successfully");
    }
}

public class RailwayReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation reservation = new Reservation(10);

        try {
            reservation.reserveSeat(3);
        } catch (Exception ignored) {
        }

        System.out.print("\nEnter seat number to reserve (1-10): ");

        try {
            int seatNo = sc.nextInt();
            reservation.reserveSeat(seatNo);
        } catch (InputMismatchException e) {
            System.out.println("Input Error (Please enter a valid integer)");
        } catch (IllegalArgumentException e) {
            System.out.println("Seat Error: " + e.getMessage());
        } catch (SeatAlreadyBookedException e) {
            System.out.println("Booking Error: " + e.getMessage());
        } finally {
            System.out.println("Reservation attempt completed");
            sc.close();
        }
    }
}
