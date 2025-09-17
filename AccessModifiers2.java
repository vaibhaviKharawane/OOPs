public class AccessModifiers2 {
  public static void main(String[] args) {
    System.out.println("\t -- Access Control Mechanism --");
    Cylinder obj = new Cylinder();
    obj.radius = 5.0f;
    obj.height = 10.0f;
    System.out.println("\nDetails of Cylinder : ");
    System.out.println("Area :" + obj.getArea() + ", Volume : " + obj.getVolume());
    System.out.println("Thank You.");
  }
}
class Cylinder {
  float radius, height;
  private static float pi = 3.14f;
  private float area, volume;
  float getArea() {
    area = pi * radius * radius;
    return area;
  }
  float getVolume() {
    volume = area * height;
    return volume;
  }
}
