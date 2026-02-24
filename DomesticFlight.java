class DomesticFlight extends AbstractFlight implements IChangeable {
   private double domesticTaxRate;

   public DomesticFlight(String var1, String var2, String var3, long var4, long var6, double var8, double var10) {
      super(var1, var2, var3, var4, var6, var8);
      this.domesticTaxRate = var10;
   }

   protected Seat[] initializeSeats() {
      Seat[] var1 = new Seat[50];

      int var2;
      for(var2 = 0; var2 < 10; ++var2) {
         var1[var2] = new Seat("D" + (var2 + 1), ClassType.BUSINESS);
      }

      for(var2 = 10; var2 < var1.length; ++var2) {
         var1[var2] = new Seat("D" + (var2 + 1), ClassType.ECONOMY);
      }

      return var1;
   }

   public double calculateDomesticTax() {
      return this.basePrice * this.domesticTaxRate;
   }

   public boolean change(ChangeRequest var1) {
      if (this.isChangeAllowed()) {
         this.departureTime = var1.getNewDepartureTime();
         this.arrivalTime = var1.getNewArrivalTime();
         System.out.println("Changes handled succesfully!");
         return true;
      } else {
         System.out.println("Changes didn't allowed");
         return false;
      }
   }

   public double calculateChangeFee() {
      return this.basePrice * 0.1D;
   }

   public boolean isChangeAllowed() {
      return (this.departureTime - System.currentTimeMillis()) / 3600000L >= 24L;
   }

   public double getDomesticTaxRate() {
      return this.domesticTaxRate;
   }
}
