/* -----------------------------
   Student ID:   1951960 
   Student Name: Saahil Sanghi      
   Sunshine Seashore Supplies              
   Case | Unit 5                
   Date: 2026-06-24             
------------------------------ */
import java.util.Scanner;

public class U5Pricing {

    public static void main(String[] args) {
        
        Scanner keyBoard = new Scanner(System.in);
        
        String contractNumber1;
        String contractNumber2;
        String contractNumber3;
        int minutes1;
        int minutes2;
        int minutes3;
        
        System.out.println("Please enter the contract number for the first reservation: ");
        contractNumber1 = keyBoard.nextLine();
        System.out.println("Enter the reservation length in minutes for the first reservation: ");
        minutes1 = keyBoard.nextInt();
        keyBoard.nextLine();
        
        Rental r1 = new Rental(contractNumber1, minutes1);
           
        System.out.println("Please enter the contract number for the second reservation: ");
        contractNumber2 = keyBoard.nextLine();
        System.out.println("Enter the reservation length in minutes for the second reservation: ");
        minutes2 = keyBoard.nextInt();
        keyBoard.nextLine();
        
        Rental r2 = new Rental(contractNumber2, minutes2);
           
        System.out.println("Please enter the contract number for the third reservation: ");
        contractNumber3 = keyBoard.nextLine();
        System.out.println("Enter the reservation length in minutes for the third reservation: ");
        minutes3 = keyBoard.nextInt();
        keyBoard.nextLine();
        
        Rental r3 = new Rental(contractNumber3, minutes3);
        
        displayDetails(r1);
        System.out.println();
        displayDetails(r2);
        System.out.println();
        displayDetails(r3);
        System.out.println();
        
        System.out.println(longerReservation(r1, r2).getContractNumber() + " is the longer reservation.\n");
        System.out.println(longerReservation(r1, r3).getContractNumber() + " is the longer reservation.\n");
        System.out.println(longerReservation(r2, r3).getContractNumber() + " is the longer reservation.\n");
              
    }
    
    public static void displayDetails(Rental r) {
        
        System.out.println("\nContract #" + r.getContractNumber());
        System.out.println("for rental of " + r.getRentalHours() +
                " hours and " + r.getExtraMinutes() +
                " minutes at a rate of $" + r.HOURLY_RATE + " per hour and $" +
                r.MINUTE_RATE + " per additional minute.");
        System.out.println("The total rent price is $" + r.getTotalPrice());
        
    }
    
    public static Rental longerReservation(Rental res1, Rental res2) {
        
        int r1Length = (res1.getRentalHours() * 60) + res1.getExtraMinutes();
        int r2Length = (res2.getRentalHours() * 60) + res2.getExtraMinutes();
        
        System.out.println("Reservation " + res1.getContractNumber() + " is " +
                res1.getRentalHours() + " hours and " + res1.getExtraMinutes() +
                " minutes long.");
        System.out.println("Reservation " + res2.getContractNumber() + " is " +
                res2.getRentalHours() + " hours and " + res2.getExtraMinutes() +
                " minutes long.");
        
        if (r1Length < r2Length) {
        
           return res2;
           
        }
        else {

           return res1;
        }
    }
}