import java.util.Scanner;

public class U4ClassesObjects {

    public static void main(String[] args) {
        
        Scanner keyBoard = new Scanner(System.in);
        
        Booking b1 = new Booking();
        
        System.out.println("Please, enter the guest name >>>");
        String guestName = keyBoard.nextLine();
        b1.setGuestName(guestName);
        
        System.out.println("Please, enter the room number >>>");
        int roomNumber = keyBoard.nextInt();
        keyBoard.nextLine();
        b1.setRoomNumber(roomNumber);

        
        
        
        
        Booking b2 = new Booking("Saahil Sanghi", 5, 5);
        
        
        //System.out.println("This booking is for room " + b3.roomNumber);
    }
    
    public static void displayBooking(Booking Book) {
        
        System.out.println("This booking is for " + Book.getGuestName() +
                " for " + Book.getNumberNights() + " nights in Room #" + Book.getRoomNumber() + ".");
    }
   
}
