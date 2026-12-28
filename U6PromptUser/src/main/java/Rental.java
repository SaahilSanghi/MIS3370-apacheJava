/* -----------------------------
   Student ID:   1951960 
   Student Name: Saahil Sanghi      
   Sunshine Seashore Supplies              
   Case | Unit 6               
   Date: 2026-06-28             
------------------------------ */
public class Rental {

    public final static int MINUTES_IN_HOUR = 60;
    public final static int HOURLY_RATE = 40;
    public final static int MINUTE_RATE = 1;
    private String contractNumber;
    private int rentalHours;
    private int extraMinutes;
    private double totalPrice;

    public Rental(String num, int minutes) {
        
        setContractNumber(num);
        setHoursAndMinutes(minutes);
        
    }

    public Rental() {
        
        this("A000", 0);
    
    }

    public void setContractNumber(String num) {
        
        this.contractNumber = num;
    }

    public void setHoursAndMinutes(int minutes) {
        
        this.rentalHours = minutes / MINUTES_IN_HOUR;
        this.extraMinutes = minutes % MINUTES_IN_HOUR;
        if(minutes<MINUTES_IN_HOUR) {
            
            this.totalPrice = HOURLY_RATE;
            
        } 
            
        else {
            
            this.totalPrice = this.rentalHours * HOURLY_RATE + this.extraMinutes * MINUTE_RATE;
            
        }
          
    }

    public String getContractNumber() {
       
        return contractNumber;
        
   }

    public int getRentalHours() {
       
        return rentalHours;
        
   }

    public int getExtraMinutes() {
       
        return extraMinutes;
        
   }

   public double getTotalPrice() {
       
        return totalPrice;
        
   }
   
}