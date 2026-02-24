class ChangeRequest {
   private final String bookingId;
   private long newDepartureTime;
   private long newArrivalTime;
   private String[] newSeatNumbers;

   public ChangeRequest(String var1, long var2, long var4, String[] var6) {
      this.bookingId = var1;
      this.newDepartureTime = var2;
      this.newArrivalTime = var4;
      this.newSeatNumbers = var6;
   }

   public String getBookingId() {
      return this.bookingId;
   }

   public long getNewDepartureTime() {
      return this.newDepartureTime;
   }

   public long getNewArrivalTime() {
      return this.newArrivalTime;
   }

   public String[] getNewSeatNumbers() {
      return this.newSeatNumbers;
   }
}
