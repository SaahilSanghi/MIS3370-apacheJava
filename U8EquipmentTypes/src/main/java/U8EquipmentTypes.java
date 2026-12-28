/* -----------------------------
     Student ID:   1951960
     Student Name: Saahil Sanghi    
     Sunshine Seashore Supplies              
     Case | Unit 8                
     Date: 2026-07-03             
  ------------------------------ */
import java.util.Scanner;
import java.util.Arrays;


public class U8EquipmentTypes {
    
    static String header = "";
    static String[] equipmentTypes = {"Kayak      ", "Surfboard  ", "Paddleboard", "Catamaran  ", "Jet ski    "};
    static double[] equipmentPrices = {30.0, 20.0, 15.0, 25.0, 60.0};

    public static void main(String[] args) {
        
        Scanner keyBoard = new Scanner(System.in);
        String userInput = "";
        int parsedInput;
        
        System.out.println("To display the price list, please enter:");
        System.out.println("-- 1 for the list sorted by the equipment type, or");
        System.out.println("-- 2 for the list sorted by the equipment price.");
        System.out.println("Please enter only 1 or 2.");
        
        userInput = keyBoard.nextLine();
        parsedInput = Integer.parseInt(userInput);
        sortBy(parsedInput);
        
        System.out.println("============================================");
        System.out.println(header);
        System.out.println("============================================");
        System.out.println(" No.    Event Type       Event Price        ");
        System.out.println("--------------------------------------------");
        for(int x = 0; x < equipmentTypes.length; x++) {
        
            System.out.println(" " + (x + 1) + "      " + equipmentTypes[x] + "        " + equipmentPrices[x]);
            
        }
        System.out.println("============================================");
        
        
        
    }
    
    public static void sortBy(int option) {
        
        int typesLength = equipmentTypes.length - 1;
        int pricesLength = equipmentPrices.length - 1;
        String tempType = "";
        double tempPrice = 0.0;
        
        if (option == 1) {
            
            header = "THE PRICE LIST SORTED BY THE EQUIPMENT TYPE";
            
            for(int x = 0; x < equipmentTypes.length - 1; x++) {
                
                for (int y = x + 1; y < equipmentTypes.length; y++) {
                   
                    if (equipmentTypes[x].charAt(0) > equipmentTypes[y].charAt(0)) {
                        
                        tempType = equipmentTypes[y];
                        equipmentTypes[y] = equipmentTypes[x];
                        equipmentTypes[x] = tempType;
                        
                        tempPrice = equipmentPrices[y];
                        equipmentPrices[y] = equipmentPrices[x];
                        equipmentPrices[x] = tempPrice;
                        
                        
                    }
                    
                    
                }
                
            }
        }
        
        else if (option == 2) {
            
            header = "THE PRICE LIST SORTED BY THE EQUIPMENT PRICE";
            
            for(int x = 0; x < equipmentPrices.length - 1; x++) {
                
                for (int y = x + 1; y < equipmentPrices.length; y++) {
                   
                    if (equipmentPrices[x] > equipmentPrices[y]) {
                        
                        tempPrice = equipmentPrices[y];
                        equipmentPrices[y] = equipmentPrices[x];
                        equipmentPrices[x] = tempPrice;
                        
                        tempType = equipmentTypes[y];
                        equipmentTypes[y] = equipmentTypes[x];
                        equipmentTypes[x] = tempType;
                        
                        
                    }  
                }
            }
        }   
    }
}
