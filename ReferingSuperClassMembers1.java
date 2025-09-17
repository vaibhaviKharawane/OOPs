public class ReferingSuperClassMembers1 {
  public static void main(String[] args) {
    System.out.println("\t --The \"Super\" Keyword to refer to superClass mambers --\n");
    Car c1 = new Car("Audi", "A6", "Petrol", 74.99f, 97.59f);
    Car c2 = new Car("Lamborghini", "Aventador", "Petrol",344.99f, 500.59f);
    System.out.println("\nDetails of Car 1 :");
    c1.showDetails();
    System.out.println("\nDetails of Car 2 :");
    c2.showDetails();
    System.out.println("\nThank you.");

  }
}
class Vehicle {
  private String co, mo;
  float pr;
  Vehicle(String c, String mo){
    co =c;
    this.mo = mo;
    System.out.println(("Vehicle details set."));
  }
  void showDetails() {
    System.out.println("Company :" + co +", Model :" + mo);
  }
}
class Car extends Vehicle {
  private String type;
  float pr;
  Car(String c, String m, String t, float ex, float or) {
    super(c, m);
    type = t;
    super.pr = ex;
    pr = or;
    System.out.println("Car details set.");
  }
  void showDetails() {
    super.showDetails();
    System.out.println("Type :" + type);
    System.out.println("Ex-Showroom Price (in Lakh) Rs:" + super.pr);
    System.out.println("on-Road price (in Lakh)Rs: " + pr);
  }
}