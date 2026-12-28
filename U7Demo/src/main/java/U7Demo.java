/*
* 1. The Character class - allows you to work with char values;
* 2. The String class - allows you to work with String values;
* 3. Both class are imported implicitly
* 4. You can skip 7.5 (StringBuilder class)
*/

import java.util.Scanner;

public class U7Demo {

    public static void main(String[] args) {
        
        Scanner keyBoard = new Scanner(System.in);
        
        System.out.println("Please enter your full name: >> ");
        String fullName = keyBoard.nextLine();
        String firstName = "";
        String lastName = "";
        
        int loops = fullName.length();
        
        int space = fullName.indexOf(" ");
        
        for (int x = 0; x < space; x++) {
            
            firstName = firstName + fullName.charAt(x);
        }
        
        for (int x = space + 1; x < loops; x++) {
            
            lastName = lastName + fullName.charAt(x);
        }
           
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        
        
        String phoneNumber = "";
        System.out.println("Hey, " + firstName + " , can I get your phone number");
        
        phoneNumber = keyBoard.nextLine();
        
        boolean isValidNumber = false;
        
        while (isValidNumber == false) {
            
            System.out.println("Please enter a valid number with 10 digits.");
            phoneNumber = keyBoard.nextLine();
            
        }
        
    }
}
