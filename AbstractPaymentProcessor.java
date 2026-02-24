
abstract class AbstractPaymentProcessor {
   protected String paymentId;
   protected AbstractBooking booking;
   protected double amount;
   protected long paymentTime;
   protected PaymentStatus status;

   public AbstractPaymentProcessor(AbstractBooking var1) {
      this.booking = var1;
   }

   protected String generatePaymentId() {
      return "PAY" + System.currentTimeMillis();
   }

   public abstract boolean processPayment();

   public abstract boolean validatePaymentDetails();

   public boolean refundPayment() {
      if (this.status == PaymentStatus.COMPLETED) {
         this.status = PaymentStatus.REFUNDED;
         return true;
      } else {
         return false;
      }
   }

   public String getPaymentId() {
      return this.paymentId;
   }

   public AbstractBooking getBooking() {
      return this.booking;
   }

   public double getAmount() {
      return this.amount;
   }

   public long getPaymentTime() {
      return this.paymentTime;
   }

   public PaymentStatus getStatus() {
      return this.status;
   }
}
