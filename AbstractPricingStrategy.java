abstract class AbstractPricingStrategy {
   protected double basePrice;
   protected double taxRate;
   protected double discountRate;

   public AbstractPricingStrategy(double var1, double var3) {
      this.taxRate = var1;
      this.discountRate = var3;
   }

   public double calculateBasePrice(AbstractFlight var1) {
      return var1.getBasePrice();
   }

   public double applyDiscounts(int var1) {
      return this.basePrice * (1.0D - this.discountRate);
   }

   public double applyTaxes(double var1) {
      return var1 * (1.0D + this.taxRate);
   }

   public double calculateFinalPrice(AbstractFlight var1, int var2) {
      this.basePrice = this.calculateBasePrice(var1);
      double var3 = this.applyDiscounts(var2);
      double var5 = this.applyTaxes(var3);
      return var5 * (double)var2;
   }
}
