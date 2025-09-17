public class ImplicitConstructor1 {
  public static void main(String[]args){
    System.out.println("\t--Implicit Constructor --");
    //Implicit invocation of constructor
    ImplicitConstructor obj = new ImplicitConstructor();
    System.out.println("\nObject of classinitialized via implicit constructor.");
    System.out.println("Default initial values :");
    obj.showData();
    obj.i = 15;
    obj.c = 'J';
    obj.d = 3.14;
    obj.b = true;
    obj.s = "Java String";
    System.out.println("\nAfter assigning new values to the instance variables :");
    obj.showData();
    System.out.println("\nThank You.");
    }  
}
class ImplicitConstructor{
    int i;
    char c;
    double d;
    boolean b;
    String s;
    void showData(){
        System.out.println("int i :" + i);
        System.out.println("char c:" + c);
        System.out.println("double d :" +d);
        System.out.println("boolean b :" + b);
        System.out.println("String s:" +s);
    }
}
