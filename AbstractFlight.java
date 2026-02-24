import java.util.ArrayList;

abstract class AbstractFlight {
   protected String flightNumber;
   protected String origin;
   protected String destination;
   protected long departureTime;
   protected long arrivalTime;
   protected FlightStatus status;
   protected Seat[] seats;
   protected double basePrice;

   public AbstractFlight(String var1, String var2, String var3, long var4, long var6, double var8) {
      this.status = FlightStatus.SCHEDULED;
      this.flightNumber = var1;
      this.origin = var2;
      this.destination = var3;
      this.departureTime = var4;
      this.arrivalTime = var6;
      this.basePrice = var8;
      this.seats = this.initializeSeats();
   }

   protected abstract Seat[] initializeSeats();

   public long calculateDuration() {
      return (this.arrivalTime - this.departureTime) / 60000L;
   }

   public Seat[] getAvailableSeats() {
      ArrayList var1 = new ArrayList();

      for(int var2 = 0; var2 < this.seats.length; ++var2) {
         if (this.seats[var2].isAvailable()) {
            var1.add(this.seats[var2]);
         }
      }

      return (Seat[])var1.toArray(new Seat[0]);
   }

   public void setStatus(FlightStatus var1) {
      this.status = var1;
   }

   public String getFlightNumber() {
      return this.flightNumber;
   }

   public String getOrigin() {
      return this.origin;
   }

   public String getDestination() {
      return this.destination;
   }

   public long getDepartureTime() {
      return this.departureTime;
   }

   public long getArrivalTime() {
      return this.arrivalTime;
   }

   public FlightStatus getStatus() {
      return this.status;
   }

   public Seat[] getSeats() {
      return this.seats;
   }

   public double getBasePrice() {
      return this.basePrice;
   }
}
