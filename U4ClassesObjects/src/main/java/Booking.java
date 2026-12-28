public class Booking {
    
    private String guestName;
    private int roomNumber;
    final private static double rateNight = 150;
    private int numberNights;
      
    Booking() {  
        //this.guestName = "";
        //this.roomNumber = 999;
        //this.numberNights = 0;
        this("No Name", 999, 0);
    }
    
    Booking(String guestName, int roomNumber, int numberNights) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.numberNights = numberNights;
    }
    
    
    // mutator methods, a.k.a. setters
    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }
    
    public void setNumberNights(int numberNights) {
        this.numberNights = numberNights;
    }
        
    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }
    
    // accesor methods, a.k.a. getters
    public String getGuestName() {
        return this.guestName;
    }
    
    public int getNumberNights() {
        return this.numberNights;
    }
    
    public int getRoomNumber() {
        return this.roomNumber;
    }
}
