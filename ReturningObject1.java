public class ReturningObject1 {
  public static void main(String[] args) {
    System.out.println("\t-- Returning Object from method, Returning Reference--");
    Height h1 = new Height(5, 11.0f);
    System.out.println("Height 1: ");
    h1.showHeight();
    Height h2 = new Height(5, 8.0f);
    System.out.println("Height 2 : ");
    h2.showHeight();;
    Height h3 = h1.compare(h2);
    System.out.println("\nGreater height among the 2:");
    h3.showHeight();
    System.out.println("\nThank You.");
  }
}
class Height {
  int feet;
  float inches;
  Height(int f, float i){
    feet = f;
    inches = i;
    System.out.println("\nHeight object initialized.");
  }
  void showHeight(){
    System.out.println("Feet : " + feet + ", inches : " + inches);
  }
  Height compare(Height obj2){
    if(feet > obj2.feet)
    return this;
    else if(feet == obj2.feet && inches > obj2.inches)
    return this;
    else
    return obj2;
  }
}
