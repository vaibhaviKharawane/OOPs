public class FInalField1 {
  public static void main(String[] args) {
    System.out.println("\t -- The final field --");
    var c1 = new Cylinder(3.14);
    c1.setDimensions(5.0f,10.0f);
    Traingle t1 = new Traingle();
    t1.setDimensions(5.0f, 10.f)

  }
}
class Cylinder {
  float r, h;
  final float pi;
  Cylinder(double p){
    pi = (float) p;
  }
  void setDimensions(float radius, float height) {
    r = radius;
    h = height;
  }
  float getVolume(){
    return (pi * r * r * h);
  }
}
