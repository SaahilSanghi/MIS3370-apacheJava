/* -----------------------------
     Student ID:   1951960
     Student Name: Saahil Sanghi     
     Sunshine Seashore Supplies              
     Case | Unit 6                
     Date: 2026-07-01            
  ------------------------------ */

public class Rental {

    public final static int MINUTES_IN_HOUR = 60;
    public final static int HOURLY_RATE = 40;
    public final static int MINUTE_RATE = 1;
    private String contractNumber;
    private String phoneNumber;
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
       
        if (num.length() != 4) {
          
            this.contractNumber = "A000";
          
        }
      
        if ((num.charAt(0) >= 65 && num.charAt(0) <= 90) || (num.charAt(0) >= 97 && num.charAt(0) <= 122)){
          
            for (int x = 1; x < 4; x++) {
              
                if (!(Character.isDigit(num.charAt(x)))) {
                  
                    this.contractNumber = "A000";
                  
                }
            }
    
        }
        
        else {
            
            this.contractNumber = num;
        }
      
    }

   public void setHoursAndMinutes(int minutes) {
      this.rentalHours = minutes / MINUTES_IN_HOUR;
      this.extraMinutes = minutes % MINUTES_IN_HOUR;
      if(minutes<MINUTES_IN_HOUR) 
          this.totalPrice = HOURLY_RATE;
      else 
          this.totalPrice = this.rentalHours * HOURLY_RATE + this.extraMinutes * MINUTE_RATE;
   }
   
   public void setContactPhone(String phone) {
       
       String phoneNumber = "";
       
       for (int x = 0; x < phone.length(); x++) {
           
           if (Character.isDigit(phone.charAt(x))) {
               
               phoneNumber = phoneNumber + phone.charAt(x);
           }
           
       }
       
       if (phoneNumber.length() != 10) {
           
           this.phoneNumber = "0000000000";
       }
       
       else {
           
           this.phoneNumber = phoneNumber;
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
   
   public String getPhoneNumber() {
       
       String formatNumber = "(" + this.phoneNumber.substring(0, 2) + ") " +
               this.phoneNumber.substring(3, 6) + "-" +
               this.phoneNumber.substring(7, this.phoneNumber.length());
       
       return formatNumber;
   }
}

