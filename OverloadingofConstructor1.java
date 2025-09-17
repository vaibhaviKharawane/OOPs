public class OverloadingofConstructor1 {
  public static void main(String[] args) {
    System.out.println("\t -- Overloading of Constructors --\n");
  }
}
class Shape{
  double dim1, dim2;
  String name;
  Shape(){
    dim1 = dim2 = 1.0;
    name = "Shape not defined.";
    System.out.println("Non-Parameterized Constructor invoked.");

  }
  Shape(String shapeName){
    dim1 = dim2 = 1.0;
    name = shapeName;
    System.out.println("1 Parameter Constructor for Shape " + name + " invoked. ");
  }
  Shape(double d1, String shapeName) {
    dim1 = d1;
    dim2 = 3.1415;
    name = shapeName;
    System.out.println("2 Parameters Constructor for Shape " + name +  "invoked.");
  }
  double area(){
    if(name.equals("Circle"))
    return (dim2 * dim1 * dim1);
    else if(name.equals("Square"))
    return(dim1 * dim1);
    else if(name.equals("Rectangle"))
    return(dim1 * dim2);
    else if(name.equals("Triangle"))
    return (dim1 * dim2 * 0.5);
    else
    return 0.0;
  }
}
