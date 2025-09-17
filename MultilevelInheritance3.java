public class MultilevelInheritance3 {
  public static void main(String[] args){
    System.out.println("\t -- Constructors in Multilevel Inheritance --");
    BoxShipment bs = new BoxShipment(10.2, 12.3, 8.4, 15.0, 10.0);
    System.out.println("\nBox details are :");
    bs.showBox();
    bs.showVolume();
    bs.showWeight();
    bs.showShipment();
    System.out.println("\nThank You!.");
  }
}
class Box{
  double w, d, h;
  Box(double width, double depth, double height) {
    w = width;
    d = depth;
    h = height;
    System.out.println("\nBox dimension set.");
  }
  void showBox() {
    System.out.printf("Width : %g, depth : %g and height : %g\n", w, d, h);
  }
}
class BoxWeight extends Box {
  double weight;
  BoxWeight(double wi, double de, double he, double we){
    super (wi, de, he);
    weight = we;
    System.out.println("Box weight set.");
  }
  void showWeight() {
    System.out.println("Weight :" + weight);
  }
}
class BoxShipment extends BoxWeight {
  private double cost;
  BoxShipment(double w, double d, double h, double we, double c){
    super(w, d, h, we);
    cost = c;
    System.out.println("Shipment amount set.");
  }
  void showShipment() {
    System.out.println("Shipment cost per Kg, Rs :" + cost);
    System.out.println("Total shipment cost for" + weight+ "kg, Rs :" + (cost * weight));
  }
  void showVolume() {
    System.out.println("Volume of the Box : " + (w * d * h));
  }
}