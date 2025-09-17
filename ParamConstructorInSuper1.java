class ParamConstructorInSuper1 {
  public static void main(String[]args){
    System.out.println("\t --Parameterized Constructors in super and in Subclass --\n");
    Triangle t = new Triangle(10.5f, 15.2f);
    t.showTriangle();
    System.out.println("\nThank You");
  }
}
class Shape {
  String name;
  private float d1, d2;
  Shape(float dim1, float dim2) {
    name = "Not defined";
    d1 = dim1;
    d2 = dim2;
    System.out.println("Shape details initialized.");
  }
  float getD1() {
    return d1;
  }
  float getD2() {
    return d2;
  }
  void showShape() {
    System.out.println("Shape name : " + name);
    System.out.println("Dimension 1 : " + d1 + ", dimension 2 :" + d2);
  }
}
class Triangle extends Shape {
  float a;
  Triangle(float b , float h) {
    super(b, h);
    name = "Traingle";
    System.out.println(name + " shape defined.");

  }
  void showTriangle() {
    a = 0.5f * getD1() * getD2();
    showShape();
    System.out.println("Area :" +a);
  }
}