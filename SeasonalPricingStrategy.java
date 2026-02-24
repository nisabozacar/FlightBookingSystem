import java.util.Calendar;

class SeasonalPricingStrategy extends AbstractPricingStrategy implements IPricingStrategy {
   private double lowSeasonRate = 0.8D;
   private double highSeasonRate = 1.3D;
   private long[] highSeasonStartDates = new long[]{this.getTimestamp(6, 15), this.getTimestamp(12, 15)};
   private long[] highSeasonEndDates = new long[]{this.getTimestamp(9, 15), this.getTimestamp(1, 15, true)};

   public SeasonalPricingStrategy(double var1, double var3) {
      super(var1, var3);
   }

   private boolean isHighSeason(long var1) {
      for(int var3 = 0; var3 < this.highSeasonStartDates.length; ++var3) {
         if (var1 >= this.highSeasonStartDates[var3] && var1 <= this.highSeasonEndDates[var3]) {
            return true;
         }
      }

      return false;
   }

   public double calculateBasePrice(AbstractFlight var1) {
      return this.isHighSeason(var1.getDepartureTime()) ? super.calculateBasePrice(var1) * this.highSeasonRate : super.calculateBasePrice(var1) * this.lowSeasonRate;
   }

   public double getPriceForClass(ClassType var1) {
      if (var1 == ClassType.FIRST) {
         return this.basePrice * 3.0D;
      } else {
         return var1 == ClassType.BUSINESS ? this.basePrice * 2.0D : this.basePrice;
      }
   }

   public double getPriceForDate(long var1) {
      return this.isHighSeason(var1) ? this.basePrice * this.highSeasonRate : this.basePrice * this.lowSeasonRate;
   }

   public boolean applyPromoCode(String var1) {
      if (var1.equals("SUMMER2023")) {
         this.discountRate += 0.1D;
         return true;
      } else if (var1.equals("WINTER2023")) {
         this.discountRate += 0.15D;
         return true;
      } else {
         return false;
      }
   }

   private long getTimestamp(int var1, int var2, boolean var3) {
      Calendar var4 = Calendar.getInstance();
      int var5 = var4.get(1);
      if (var3) {
         ++var5;
      }

      var4.set(var5, var1 - 1, var2, 0, 0, 0);
      var4.set(14, 0);
      return var4.getTimeInMillis();
   }

   private long getTimestamp(int var1, int var2) {
      return this.getTimestamp(var1, var2, false);
   }
}
