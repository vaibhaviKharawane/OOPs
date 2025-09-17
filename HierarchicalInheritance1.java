class HierarchicalInheritance1 {
  public static void main(String[]args){
    System.out.println("\t--Hierarchical Inheritance --\n");
    Circle c = new Circle();
    Triangle t = new Triangle();
    t.showTriangle("Triangle", 6.5f, 7.5f);
    c.setCircle("Circle", 5.0f);
    System.out.println("\nDetails of shapes are:");
    c.showCircle();
    t.showTriangle();
    System.out.println("\nThank You.");

  }
}
class Shape {
  private String name;
  float d1, d2;
  void setShape(String n){
    name = n;
  }
  void showShape() {
    System.out.println("\nShape name :" + name);
    System.out.println("Dimension 1 :" + d1 +", dimension 2 : " + d2);
  }
}
class Circle extends Shape {
  float a;
  void setCircle(String n, float radius){
    setShape(n);
    d1 = radius;
    System.out.println(n + "defined");
  }
  void showCircle() {
    showShape();
    a = 3.14f * d1 * d1;
    System.out.println("Area :" + a);
  }
}
//Total members : 5 + 3 = 8, data members : 3 + 1 = 4, Member methods : 2 + 2 = 4
class Triangle extends Shape{
  float ar;
  void showTriangle(String n, float b, float h){
    setShape(n);
    d1 = b;
    d2 = h;
    System.out.println(n + "defined.");
  }
  void showTriangle() {
    showShape();
    ar = 0.5f * d1 * d2;
    System.out.println("Area :" + ar);
  }
}
//Total memebers : 5 + 3 = 8, Data members : 3 + 1 = 4, member methods : 2 + 2 = 4