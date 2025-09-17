class MethodOverloading2{
    static public void main(String[]args){
        System.out.println("Method Overloading :");
        Shapes obj = new Shapes();
        System.out.println("\nDetails of Rectangle :");
        System.out.println("Area : " + obj.area(20.5, 30.6));
        System.out.println("\nDetails of Triangle :");
        System.out.println("Area :" + obj.area(0.5, 20.5, 30.6));
        System.out.println("\nDetails of Circle :");
        System.out.println("Area :" + obj.area(5.0));
        System.out.println("\nThank You.");

    }
}
class Shapes{
    double area (double r) {  //Area of circle
          double a = 3.14 * r* r;
          return a;
    }
    double area (double l, double b){ //Area of Rectangle
        return (l * b);
    }
    double area(double half, double b, double h)// Area of Triangle
    {
        return (half * b * h);
    }
}
