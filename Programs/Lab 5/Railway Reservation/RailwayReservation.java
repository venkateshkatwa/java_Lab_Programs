// Reference adaptation from Java-main.zip. See SOURCE_AUDIT.md.
import java.util.Scanner;
class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}

class Reservation {

    int s1 = 0, s2 = 0, s3 = 0, s4 = 0, s5 = 0;

    void reserveSeat(int seatNo) throws SeatAlreadyBookedException {

        if (seatNo < 1 || seatNo > 5) {
            throw new IllegalArgumentException("Invalid seat number");
        }

        if (seatNo == 1) {
            if (s1 == 1)
                throw new SeatAlreadyBookedException("Seat already booked");
            s1 = 1;
        }
        else if (seatNo == 2) {
            if (s2 == 1)
                throw new SeatAlreadyBookedException("Seat already booked");
            s2 = 1;
        }
        else if (seatNo == 3) {
            if (s3 == 1)
                throw new SeatAlreadyBookedException("Seat already booked");
            s3 = 1;
        }
        else if (seatNo == 4) {
            if (s4 == 1)
                throw new SeatAlreadyBookedException("Seat already booked");
            s4 = 1;
        }
        else {
            if (s5 == 1)
                throw new SeatAlreadyBookedException("Seat already booked");
            s5 = 1;
        }

        System.out.println("Seat booked successfully");
    }
}

public class RailwayReservation {
    public static void main(String[] args) {
        System.out.println("NAME : Venkatesh Katwa");
        System.out.println("USN : 1BM26CS436T");
        System.out.println();
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try (sc) {
            System.out.println("Enter seat number (1-5) or q to quit:");
            while (sc.hasNextLine()) {
                String request = sc.nextLine().trim();
                if (request.equalsIgnoreCase("q")) {
                    break;
                }
                try {
                    r.reserveSeat(Integer.parseInt(request));
                } catch (SeatAlreadyBookedException e) {
                    System.out.println(e.getMessage());
                } catch (NumberFormatException e) {
                    System.out.println("Incorrect user input");
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                } finally {
                    System.out.println("Transaction completed");
                }
                System.out.println("Enter seat number (1-5) or q to quit:");
            }
        }
    }
}
