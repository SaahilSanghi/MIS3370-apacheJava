/* -----------------------------
     Student ID:   1951960
     Student Name: Saahil Sanghi     
     Sunshine Seashore Supplies              
     Case | Unit 6                
     Date: 2026-07-01            
  ------------------------------ */
import java.util.Scanner;
public class U7Phone {
    
    public static void main(String[] args) {
        
        String contractNum = "";
        int rentalMinutes = 0;      
      
        // create rental 1
        contractNum = getContractNumber();
        rentalMinutes = getMinutes();
        Rental r1 = new Rental(contractNum, rentalMinutes); 
      
        // create rental 2
        contractNum = getContractNumber();
        rentalMinutes = getMinutes();
        Rental r2 = new Rental(contractNum, rentalMinutes);
      
        // create rental 3
        contractNum = getContractNumber();
        rentalMinutes = getMinutes();
        Rental r3 = new Rental(contractNum, rentalMinutes);
        
        // to display the rental with the shortest period     
        displayDetails(getShortestRental(r1, r2, r3));
        
        
      
        // get the number of hours in the shortest rental and store it
        int h = getShortestRental(r1, r2, r3).getRentalHours();
      
        // display the greeting for each hour
        for (int i = 1; i <= h; ++i) {
            System.out.println("Have fun and be safe in Hour " + i);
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
       
      int minutes = 0;
      Scanner keyBoard = new Scanner(System.in);
      while (minutes < 60 || minutes > 720) {
        System.out.print("Enter rental duration between 60 and 720 minutes: >> ");
        minutes = keyBoard.nextInt();
        keyBoard.nextLine(); // to clear the buffer
      }
      return minutes;
    }
   
   public static String getUserPhone() {
       
       String userPhone = "";
       Scanner keyBoard = new Scanner(System.in);
       System.out.println("Please enter your 10 digit phone number: >> ");
       userPhone = keyBoard.nextLine();
       
       return userPhone;
       
   }
   
    public static void displayDetails(Rental r) {
        
        System.out.println("\nThe shortest period rental is contract #" + r.getContractNumber() +
            "\nwith a rental time of " + r.getRentalHours() +
            " hours and " + r.getExtraMinutes() +
            " minutes, \nat a rate of " + r.HOURLY_RATE + " and " + 
              r.MINUTE_RATE + " per additional minute, " + 
            " \nthe total rental price is $" + r.getTotalPrice() + "\n");
   } 
    
      public static Rental getLongerRental(Rental r1, Rental r2) {
          
      Rental longer = new Rental();
      int minutes1;
      int minutes2;
      minutes1 = r1.getRentalHours() * Rental.MINUTES_IN_HOUR +
         r1.getExtraMinutes();
      minutes2 = r2.getRentalHours() * Rental.MINUTES_IN_HOUR +
         r2.getExtraMinutes();
      if(minutes1 >= minutes2)
         longer = r1;
      else
         longer = r2;           
      return longer;
   }
      
    public static Rental getShortestRental (Rental r1, Rental r2, Rental r3) {
        
        Rental r = new Rental();
        int m1 = r1.getRentalHours() * 60 + r1.getExtraMinutes();
        int m2 = r2.getRentalHours() * 60 + r2.getExtraMinutes(); 
        int m3 = r3.getRentalHours() * 60 + r3.getExtraMinutes();
        if(m1 < m2 && m1 < m3) {
            r = r1;
        }
        else if(m2 < m1 && m2 < m3) {
            r = r2;
        }
        else {
            r = r3;
        }
        return r;
    }

}

