class MultilevelInheritance2{
  public static void main(String[] args){
    System.out.println("\t-- COnstructors in Multilevel Inheritance --");
    Cylinder cy = new Cylinder();
    Circle ci = new Circle();
    Shape sh = new Shape();
    System.out.println("\nDefault initial values :");
    cy.showCylinder();
    ci.showCircle();
    sh.showShape();

    cy.setCylinder(5.0f, 10.5f);
    ci.setCircle(6.0f);
    sh.setShape("No");
    System.out.println("\nAfter setting new values :");
    cy.showCylinder();
    ci.showCircle();
    sh.showShape();
    System.out.println("\nThank You.");
  }
}
class Shape {
  private String name;
  float d1, d2;
  Shape() {
    name = "Not Defined";
    d1 = d2 = 1.0f;
    System.out.println("\nShape defined.");

  }
  void setShape(String n){
    name = n;
  }
  void showShape() {
    System.out.println("\nShape name :" + name);
    System.out.println("Dimension 1 : " + d1 + ", dimension 2 :" + d2);
  }
}
class Circle extends Shape {
  float a;
  Circle() {
    a = 1.0f;
    setShape("Circle");
    System.out.println("Shape Circle defined.");
  }
  void setCircle(float radius){
    d1 = radius;
  }
  void showCircle() {
    showShape();
    a = 3.14f * d1 * d1;
    System.out.println("Area :" + a);
  }
}
class Cylinder extends Circle{
  float v;
  Cylinder() {
    v = 1.0f;
    setShape("Cylinder");
    System.out.println("Shape Cylinder defined.");
  }
  void setCylinder(float radius, float height){
    setCircle(radius);
    d2 = height;

  }
  void showCylinder() {
    showCircle();
    v = a * d2;
    System.out.println("volume :" + v);
  }
}