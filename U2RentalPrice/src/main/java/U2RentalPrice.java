/* -----------------------------
     Student ID:   1951960
     Student Name: Saahil Sanghi      
     Sunshine Seashore Supplies              
     Case | Unit 2               
     Date: 2026-10-12             
  ------------------------------ */
import javax.swing.JOptionPane;

public class U2RentalPrice {

    public static void main(String[] args) {
        
        int rentalPeriod;
        int rentalHours;
        int rentalMinutes;
        int totalRentPrice;
        String motto = """
                       *********************************************
                       *                                           *
                       * Sunshine Seashore makes it fun in the sun *
                       *                                           *
                       *********************************************
                       """;
        
        rentalPeriod = Integer.parseInt(JOptionPane.showInputDialog(null, "Please enter the rental period in minutes: >>"));
        JOptionPane.showMessageDialog(null, motto);
        rentalHours = rentalPeriod / 60;
        rentalMinutes =rentalPeriod % 60;
        totalRentPrice = (rentalHours * 40) + rentalMinutes;
             
        JOptionPane.showMessageDialog(null, "This rental period is " + rentalHours + " hours and " + rentalMinutes + " minutes.");
        JOptionPane.showMessageDialog(null, "The total rental price is $" + totalRentPrice + ".");
        
    }
}
