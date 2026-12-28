/* -----------------------------
   Student ID:   1951960 
   Student Name: Saahil Sanghi      
   Sunshine Seashore Supplies              
   Case | Unit 6                
   Date: 2026-06-28             
------------------------------ */
import java.util.Scanner;

public class U6PromptUser {
    
    public static void main(String[] args) {
        
        String contractNum = getContractNumber();
        int rentalMinutes = getMinutes();
      
        Rental r1 = new Rental(contractNum, rentalMinutes); 
        Rental r2 = new Rental(contractNum, rentalMinutes);
        Rental r3 = new Rental(contractNum, rentalMinutes);
      
        displayDetails(getShortestRental(r1, r2, r3));
        
        for (int x = 1; x <= getShortestRental(r1, r2, r3).getRentalHours(); x++) {
            
            System.out.println("Have fun and be safe in Hour " + x + ".");
        }
    }
    
    public static String getContractNumber() {
        
        String num;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter contract number: >> ");
        num = input.nextLine();
        return num;
    } 
    
    public static int getMinutes() {
        
        int minutes;
        Scanner keyBoard = new Scanner(System.in);
        System.out.print("Enter rental duration in minutes: >> ");
        minutes = keyBoard.nextInt();
        keyBoard.nextLine();
      
        while (minutes < 60 || minutes > 720) {
          
            System.out.println("Please ONLY enter a number between 60 and 720 inclusive: >> ");
            minutes = keyBoard.nextInt();
            keyBoard.nextLine();
        }
        
        return minutes;
      
    }
    
    public static void displayDetails(Rental r) {
        
        System.out.println("\nOut of contract #" + r.getContractNumber());
        System.out.println("\n with a rental time of " + r.getRentalHours() +
                " hours and " + r.getExtraMinutes() +
                " minutes, \nat a rate of " + r.HOURLY_RATE + " and " +
                r.MINUTE_RATE + " per additional minute, " +
                " \nthe total rental price is $" + r.getTotalPrice());
    }
   
   public static Rental getShortestRental(Rental r1, Rental r2, Rental r3) {
       
       int r1Length = (r1.getRentalHours() * 60) + r1.getExtraMinutes();
       int r2Length = (r2.getRentalHours() * 60) + r2.getExtraMinutes();
       int r3Length = (r3.getRentalHours() * 60) + r3.getExtraMinutes();
       
       Rental shortestRental = r1;
       int shortestLength = r1Length;
    
       if (r2Length < shortestLength) {
           
           shortestRental = r2;
           shortestLength = r2Length;
       
       }
    
       if (r3Length < shortestLength) {
           
           shortestRental = r3;
       
       }
    
       return shortestRental;
       
   }
       
}