/* -----------------------------
     Student ID:   1951960
     Student Name: Saahil Sanghi      
     Sunshine Seashore Supplies              
     Case | Unit 4                
     Date: 2026-06-19             
  ------------------------------ */
import java.util.Scanner;

public class U4RentalClass {
    
    public static void main(String[] args) {
    
    Rental r1 = new Rental();
    Rental r2 = new Rental(getContractNumber(), getMinutes());
    displayDetails(r1);
    displayDetails(r2);
    
    }
    
    public static String getContractNumber() {
        
        Scanner keyBoard = new Scanner(System.in);
        System.out.println("Enter contract number:>>");
        
        String contractNumber = keyBoard.nextLine();
        return contractNumber;
    }
    
    public static int getMinutes() {
        
        Scanner keyBoard = new Scanner(System.in);
        System.out.println("Enter rental duration in minutes:>>");
        
        int minutes = keyBoard.nextInt();
        return minutes;
    }
    
    public static void displayDetails(Rental r) {
        
        System.out.println("Contract #" + r.getContractNumber());
        System.out.println("for rental of " + r.getRentalHours() +
                " hours and " + r.getExtraMinutes() +
                " minutes at a rate of $" + r.HOURLY_RATE + " per hour and $" +
                r.MINUTE_RATE + " per additional minute.");
        System.out.println("The total rent price is $" + r.getTotalPrice());
        
    }
    
    
}



