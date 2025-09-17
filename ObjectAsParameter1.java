public class ObjectAsParameter1 {
  public static void main(String[] args) {
    System.out.println("\t -- Object as a Parameter, Call-by-Reference --");
    Height d1 = new Height(5, 11.0f);
    System.out.println("Height : ");
    d1.showHeight();
    IncrementHeight.increment(d1);
    System.out.println("\nHeight after incrementation :");
    d1.showHeight();
    DecrementHeight.decrement(d1);
    System.out.println("\nHeight after decrementation :");
    d1.showHeight();
    DecrementHeight.decrement(d1);
    System.out.println("Height after decrementat :");
    d1.showHeight();
    System.out.println("\nThank you.");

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
}
class IncrementHeight {
  static void increment(Height d){
    ++d.inches;
    if(d.inches >= 12.0f){
      ++d.feet;
      d.inches -= 12.0f;
    }
  }
}
class DecrementHeight {
  static void decrement(Height d){
    --d.inches;
    if(d.inches < 0.0f){
      --d.feet;
      d.inches = 11.0f;
    }
  }
}
