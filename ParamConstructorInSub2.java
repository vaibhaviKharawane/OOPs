class ParamConstructorInSub2 {
  public static void main(String[]args){
    System.out.println("\t --Non-Parameterized Constructor in Super Class and " + "Parameterized Constructor in Subclass --\n");
    Triangle t = new Triangle(10.5f, 15.2f);
    t.showTriangle();
    System.out.println("\nThank You");
  }
}
class Shape {
  String name;
  private float d1, d2;
  Shape() {
    name = "Not defined";
    d1 = d2 = 1.0f;
    System.out.println("Shape details  initialized.");
  }
  void setDimensions(float dim1, float dim2){
    d1 = dim1;
    d2 = dim2;
  }
  float getD1() {
    return d1;
  }
  float getD2() {
    return d2;
  }
  void showShape() {
    System.out.println("Shape name : " + name);
    System.out.println("Dimension 1 :" + d1 + ", dimension 2 :" + d2);
  }
}
class Triangle extends Shape{
  float a;
  Triangle(float b, float h){
    name = "Triangle";
    setDimensions(b, h);
    System.out.println(name + " shape defined.");
  }
  void showTriangle(){
    a = 0.5f * getD1() *getD2() ;
  showShape();
System.out.println("Area : " + a);
 }
}