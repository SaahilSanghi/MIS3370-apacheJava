/* -----------------------------
     Student ID:   1951960
     Student Name: Saahil Sanghi     
     Sunshine Seashore Supplies            
     Case | Unit 3                
     Date: 2026-06-16             
  ------------------------------ */
import javax.swing.JOptionPane;

public class U3RentalMethods {

    public static void main(String[] args) {
        
        int rentalPeriod;
        rentalPeriod = getMinutes();
        displayMotto();
        displayDetails(rentalPeriod);
    
    }
    
    public static int getMinutes() {
        
        int minutes = Integer.parseInt(JOptionPane.showInputDialog(null, "Please enter the rental period in minutes: >>")); 
        return minutes;
        
    }
    
    public static void displayMotto() {
        
        String motto = """
                       *********************************************
                       *                                           *
                       * Sunshine Seashore makes it fun in the sun *
                       *                                           *
                       *********************************************
                       """;
        JOptionPane.showMessageDialog(null, motto);
        
    }
    
    public static void displayDetails(int minutes) {
        
        int rentalPeriod;
        int rentalMinutes;
        int rentalHours;
        int totalRentPrice;
        
        rentalPeriod = minutes;
        rentalHours = rentalPeriod / 60;
        rentalMinutes =rentalPeriod % 60;
        totalRentPrice = (rentalHours * 40) + rentalMinutes;
        
        JOptionPane.showMessageDialog(null, "This rental period is " + rentalHours + " hours and " + rentalMinutes + " minutes.");
        JOptionPane.showMessageDialog(null, "The total rental price is $" + totalRentPrice + ".");
          
    }
}
