public class MultilevelInheritance1 {
  public static void main(String[] args) {
    System.out.println("\t-- Multilevel Inheritance --\n");
    Cylinder cy = new Cylinder();
    cy.setCylinder("Cylinder", 5.0f, 10.5f);
    Circle ci = new Circle();
    ci.setCircle("Circle", 6.0f);
    Shape sh = new Shape();
    sh.setShape("No");
    cy.showCylinder();
    ci.showCircle();
    sh.showShape();
    System.out.println("\nThank you.");
  }
}
class Shape {
  private String name;
  float d1, d2;
  void setShape(String n){
    name = n;
    System.out.println(name + " shape defined.");
  }
  void showShape() {
    System.out.println("\nShape name :" + name);
    System.out.println("Dimension 1 : " + d1 + ", dimension 2 :" + d2);

  }
}
class Circle extends Shape {
  float a;
  void setCircle(String name, float radius){
    d1 = radius;
    setShape(name);
  }
  void showCircle() {
    showShape();
    a = 3.14f * d1 * d1;
    System.out.println("Area :" + a);
  }
}
class Cylinder extends Circle{
  float v;
  void setCylinder(String name, float radius, float height){
    setCircle(name, radius);
    d2 = height;
  }
  void showCylinder() {
    showCircle();
    v = a * d2;
    System.out.println("Volume :"+ v);
  }
}
