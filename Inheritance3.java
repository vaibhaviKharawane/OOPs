public class Inheritance3 {
  public static void main(String[] args) {
    System.out.println("\t --Assigning SubClass reference to the SuperClass object --");
    BoxWeight b1 = new BoxWeight();
    b1.setBox(10.5, 20.4, 15.2);
    b1.setWeight(12.5);
    BoxWeight bw = new BoxWeight();
    Box b2;
    b2 = bw;
    b2.setBox(2.5, 3.5, 4.5);
    //b2.setWeight(5.5); //ERROR :cannot find symbol
    System.out.println("\nBox 1 : ");
    b1.showBox();
    b1.showWeight();
    System.out.println("Volume of Box 1 : " + b1.getVolume());
    System.out.println("\nBox 2 :");
    b2.showBox();
    //b2.showWeight(); //ERROR : cannot find symbol
    System.out.println("Volume of Box 2 :" + b2.getVolume());
    System.out.println("\nThank You.");
  }
}
class Box {
  private double w, d, h;
  void setBox(double width, double depth, double height) {
    w = width;
    d = depth;
    h = height;
  }
  void showBox() {
    System.out.printf("Width : %g, depth : %g and height : %g\n", w, d, h);
  }
  double getVolume() {
    return w * d * h;
  }
}
//Total members : 6, Dta members : 3, Members methods : 3
class BoxWeight extends Box {
  private double weight;
  void setWeight(double w){
    weight = w;
  }
  void showWeight() {
    System.out.println("Weight : " + weight);
  }
}
//Total members : 6 + 3 = 9, Data members : 3 + 1 = 4, Members methods : 3 + 2 = 5
