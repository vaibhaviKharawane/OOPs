class StaticMembers2 {
  public static void main(String[] args) {
    System.out.println("\t-- Static Variables and  Methods --");
    Circle.setRadius(5.0f);
    System.out.println("\nDetails of the Circle :");
    Circle objC = new Circle();
    System.out.println("\nArea of Circle : " + objC.getArea());
    objC.setRadius(7.5f);
    System.out.println("\nDetails of another Circle : " + Circle.getArea());
    System.out.println("\nThank you");
  }
}
class Circle {
  private static float radius, pi = 3.14f;
  static void setPI(float pi) {
    Circle.pi = pi;
  }
  static void setRadius(float r){
    radius = r;
  }
  static float getArea() {
    return pi * radius * radius;
  }
}