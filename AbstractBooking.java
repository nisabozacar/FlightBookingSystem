abstract class AbstractBooking {
   protected String bookingId;
   protected AbstractFlight flight;
   protected Passenger[] passengers;
   protected Seat[] assignedSeats;
   protected long bookingTime;
   protected BookingStatus status;
   protected AbstractPricingStrategy pricingStrategy;
   protected double totalPrice;

   public AbstractBooking(AbstractFlight var1, Passenger[] var2, AbstractPricingStrategy var3) {
      this.status = BookingStatus.PENDING;
      this.flight = var1;
      this.passengers = var2;
      this.pricingStrategy = var3;
      this.bookingId = this.generateBookingId();
      this.bookingTime = System.currentTimeMillis();
      this.assignedSeats = new Seat[var2.length];
      this.totalPrice = 0.0D;
   }

   protected String generateBookingId() {
      return "BK" + System.currentTimeMillis();
   }

   public boolean createBooking() {
      try {
         double var1 = this.calculateTotalPrice();
         this.status = BookingStatus.CONFIRMED;
         System.out.println("Booking successful. Total price: " + this.totalPrice);
         return true;
      } catch (Exception var3) {
         System.err.println("Booking failed: " + var3.getMessage());
         this.status = BookingStatus.FAİLLED;
         return false;
      }
   }

   public double calculateTotalPrice() {
      this.totalPrice = this.pricingStrategy.calculateFinalPrice(this.flight, this.passengers.length);
      return this.totalPrice;
   }

   public boolean assignSeats() {
      Seat[] var1 = this.flight.getAvailableSeats();
      if (this.passengers.length > var1.length) {
         return false;
      } else {
         for(int var2 = 0; var2 < this.passengers.length; ++var2) {
            this.assignedSeats[var2] = var1[var2];
            var1[var2].reserve();
         }

         return true;
      }
   }

   public String getBookingId() {
      return this.bookingId;
   }

   public AbstractFlight getFlight() {
      return this.flight;
   }

   public Passenger[] getPassengers() {
      return this.passengers;
   }

   public Seat[] getAssignedSeats() {
      return this.assignedSeats;
   }

   public long getBookingTime() {
      return this.bookingTime;
   }

   public BookingStatus getStatus() {
      return this.status;
   }

   public double getTotalPrice() {
      return this.totalPrice;
   }
}
