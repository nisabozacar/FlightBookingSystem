class CreditCardPayment extends AbstractPaymentProcessor {
   private String cardNumber;
   private String cardHolderName;
   private String expiryDate;
   private String cvv;

   public CreditCardPayment(AbstractBooking var1, String var2, String var3, String var4, String var5) {
      super(var1);
      this.cardNumber = var2;
      this.cardHolderName = var3;
      this.expiryDate = var4;
      this.cvv = var5;
   }

   public boolean processPayment() {
      if (this.validatePaymentDetails()) {
         this.status = PaymentStatus.COMPLETED;
         this.paymentTime = System.currentTimeMillis();
         System.out.println("Payment Succesfull!");
         return true;
      } else {
         System.out.println("Payment could not be received");
         this.status = PaymentStatus.FAILED;
         return false;
      }
   }

   public boolean validatePaymentDetails() {
      if (this.cardNumber.length() >= 13 && this.cardNumber.length() <= 19) {
         if (!this.cardHolderName.isEmpty() && this.cardHolderName != null) {
            if (this.expiryDate != null && this.expiryDate.length() == 5) {
               if (this.expiryDate.charAt(2) != '/') {
                  System.out.println("Expiry date must be in this format: MM/YY e.g 08/28");
                  return false;
               } else {
                  String var1 = this.expiryDate.substring(0, 2);
                  String var2 = this.expiryDate.substring(3, 5);
                  if (var1.matches("\\d{2}") && var2.matches("\\d{2}")) {
                     int var3 = Integer.parseInt(var1);
                     if (var3 >= 1 && var3 <= 12) {
                        if (this.cvv.length() >= 3 && this.cvv.length() <= 4) {
                           return true;
                        } else {
                           System.out.println("CVV must 3 or 4 digits.");
                           return false;
                        }
                     } else {
                        System.out.println("Month must be between 1-12");
                        return false;
                     }
                  } else {
                     System.out.println("Expiry date must be in this format: MM/YY e.g 08/28");
                     return false;
                  }
               }
            } else {
               System.out.println("Expiry date must be in this format: MM/YY e.g 08/28");
               return false;
            }
         } else {
            System.out.println("Card holder name can't be empty");
            return false;
         }
      } else {
         System.out.println("Card number must be 13-19 digits");
         return false;
      }
   }
}
