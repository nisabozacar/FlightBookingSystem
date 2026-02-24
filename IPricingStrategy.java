interface IPricingStrategy {
   double getPriceForClass(ClassType var1);

   double getPriceForDate(long var1);

   boolean applyPromoCode(String var1);
}
