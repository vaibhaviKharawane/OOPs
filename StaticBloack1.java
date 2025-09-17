public class StaticBloack1 {
  private static float pi;
  private float radius;
  public static void main(String[]args){
    System.out.println("\t-- Static Variables and Methods --");
    StaticBloack1 obj1 = new StaticBloack1();
    System.out.print("\nEnter radius of a Circle :");
    obj1.radius = Float.parseFloat(System.console().readLine());
    StaticBloack1 obj2 = new StaticBloack1();
    System.out.print("\nEnter radius of another Circle : ");
    obj2.radius = Float.parseFloat(System.console().readLine());
    System.out.println("\nArea of Circle 1 : " + obj1.area());
    System.out.println("Area of Circle 2 : " + obj2.area());
    System.out.println("Thank You.");
  }
  static {
    pi = 3.14f;
    System.out.println("value of PI initialozed.");
  }
  float area() {
  return pi * radius * radius;
  }
}
