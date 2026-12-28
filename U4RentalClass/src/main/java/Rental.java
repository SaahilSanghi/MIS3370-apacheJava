/* -----------------------------
     Student ID:   1951960
     Student Name: Saahil Sanghi      
     Sunshine Seashore Supplies              
     Case | Unit 4                
     Date: 2026-06-19             
  ------------------------------ */
public class Rental {
    
    // Class Variables
    public static final int MINUTES_IN_HOUR = 60;
    public static final int HOURLY_RATE = 40;
    public static final int MINUTE_RATE = 1;
    
    private String contractNumber;
    private int rentalHours;
    private int extraMinutes;
    private int totalPrice;
       
    // Constructors
    Rental () {
        
        this("A000", 0);
        
    }
    
    Rental(String contractNumber, int minutes) {
        
        this.setContractNumber(contractNumber);
        setHoursAndMinutes(minutes);
    }
    
    // Setter Methods
    public void setContractNumber(String contractNumber) {
        
        this.contractNumber = contractNumber;
    }
    
    public void setHoursAndMinutes(int minutes) {
        
        int rentalPeriod = minutes;
    
        this.rentalHours = rentalPeriod / 60;
        this.extraMinutes = rentalPeriod % 60;
        this.totalPrice = (rentalHours * 40) + this.extraMinutes;
    }
    
    // Getter Methods
   public String getContractNumber() {
       
       return this.contractNumber;
   }
   
   public int getRentalHours() {
       
       return this.rentalHours;
       
   }
   
   public int getExtraMinutes() {
       
       return this.extraMinutes;
       
   }
   
   public int getTotalPrice() {
       
       return this.totalPrice;
       
   }
}
