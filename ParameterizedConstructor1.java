public class ParameterizedConstructor1 {
  public static void main(String[] args) {
    System.out.println("\t -- Parameterized Constructor --\n");

    Shape objC = new Shape(5.0, 3.14, "Circle");
    Shape objR = new Shape(25.2, 45.4, "Rectangle");
    Shape objS = new Shape(6.0, 0.0, "Square");
    Shape objT = new Shape(10.0, 15.5, "Triangle");

    System.out.println("\nArea of " + objC.name + " : " + objC.area());
    System.out.println("Area of " + objS.name + " : " + objS.area());
    System.out.println("Area of " + " : " + objT.area());
    System.out.println("Area of " + " :  " + objR.name + " : " + objR.area());

    System.out.println("\nThank You.");
  }
}
class Shape{
  double dim1, dim2;
  String name;
  Shape(double d1, double d2, String shapeName){
    dim1 = d1;
    dim2 = d2;
    name = shapeName;
    System.out.println("Parametrized Constructor for Shape " + name + " invoked. ");
  }
  double area(){
    if(name.equals("Circle"))
    return (dim2 * dim1 * dim1);
    else if(name.equals("Square"))
    return (dim1 * dim1);
    else if(name.equals("Rectangle"))
    return(dim1 * dim2);
    else if(name.equals("Triangle"))
    return (dim1 * dim2 * 0.5);
    else
    return 0.0;

  }

}
