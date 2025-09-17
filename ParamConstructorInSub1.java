class ParamContsructorInSub1 {
  public static void main(String[] args) {
    System.out.println("\t-- parameterized Constructor in Subclass --\n");
    Traingle t = new Traingle();
    t.showTraingle();
    System.out.println("\nThank You");
  }
}
class Shape {
  String name;
  float d1, d2;
  void showShape() {
    System.out.println("Shape name :" + name);
    System.out.println("Dimansion 1 :" + d1 + ", Dimension 2 :" + d2);
  }
}
class traingle extends Shape {
  float a;
  void Traingle(float b, float h){
    name = "Traingle";
    d1 = b;
    d2 = h;
    System.out.println(name + "shape defined.");
  }
  void showTraingle() {
    a = 0.5f * d1 * d2;
    showShape();
    System.out.println("Area :" + a);
  }
}