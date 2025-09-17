public class Inheritance1 {
  public static void main(String[] args) {
    System.out.println("\t-- Inheritance in Java--\n");
    Cylinder obj = new Cylinder();
    obj.setRadius(5.0f);
    obj.setHeight(10.0f);
    System.out.println("Radius :" + obj.r);
    System.out.println("Area : " + obj.pi * obj.r * obj.r);
    obj.volume();
    System.out.println("\nThank You.");
  }
}
class Circle {
  float r;
  final float pi = 3.14f;
  void setRadius(float radius){
    r=  radius;
  }
}
class Cylinder extends Circle {
  float h;
  void setHeight(float height){
    h = height;
  }
  void volume() {
    float a = pi * r *r;
    float v = a * h;
    System.out.println("Height : " + h);
    System.out.println("Volume : " +v);
  }
}
