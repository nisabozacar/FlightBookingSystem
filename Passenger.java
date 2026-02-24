class Passenger {
   private final String id;
   private String firstName;
   private String lastName;
   private long birthDate;
   private String passportNumber;
   private String nationality;
   private String contactEmail;
   private String contactPhone;

   private String createRandomNumber() {
      String var1 = "";

      for(int var2 = 0; var2 < 3; ++var2) {
         var1 = var1 + (int)(Math.random() * 10.0D);
      }

      return var1;
   }

   public Passenger(String var1, String var2, long var3, String var5, String var6, String var7, String var8) {
      long var10001 = System.currentTimeMillis();
      this.id = "P" + var10001 + "-" + this.createRandomNumber();
      this.firstName = var1;
      this.lastName = var2;
      this.birthDate = var3;
      this.passportNumber = var5;
      this.nationality = var6;
      this.contactEmail = var7;
      this.contactPhone = var8;
   }

   public boolean validateDetails() {
      return this.firstName != null && !this.firstName.isEmpty() && this.lastName != null && !this.lastName.isEmpty() && this.passportNumber != null && !this.passportNumber.isEmpty() && this.contactEmail != null && !this.contactEmail.isEmpty() && this.contactPhone != null && !this.contactPhone.isEmpty() && this.passportNumber.length() >= 5 && this.contactEmail.contains("@");
   }

   public int getAge() {
      long var1 = System.currentTimeMillis();
      long var3 = var1 - this.birthDate;
      return (int)(var3 / 31536000000L);
   }

   public String getId() {
      return this.id;
   }

   public String getFirstName() {
      return this.firstName;
   }

   public String getLastName() {
      return this.lastName;
   }

   public long getBirthDate() {
      return this.birthDate;
   }

   public String getPassportNumber() {
      return this.passportNumber;
   }

   public String getNationality() {
      return this.nationality;
   }

   public String getContactEmail() {
      return this.contactEmail;
   }

   public String getContactPhone() {
      return this.contactPhone;
   }
}
