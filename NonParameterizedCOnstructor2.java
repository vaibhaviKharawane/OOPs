public class NonParameterizedCOnstructor2 {
    public static void main(String[] args) {
        System.out.println("\t -- Non-Parameterized Constructor --\n");
        Shape objC = new Shape();
        objC.setData(5.0, 0, "Circle");
        Shape objR = new Shape();
        objR.setData(25.2, 45.4,"Rectangle");
        Shape objS = new Shape();
        objS.setData(6.0, 0, "Square");
        Shape objT = new Shape();
        objT.setData(10.0, 15.5, "Traingle");

        System.out.println("\nArea of " + objC.name + " : " + objC.area());
        System.out.println("Area of " + objS.name + " : " + objS.area());
        System.out.println("Area of" + objT.name + " : " + objT.area());
        System.out.println("Area of" + objR.name + " : " + objR.area());

        System.out.println("\nThank You.");
    }
}
class Shape{
    double dim1, dim2, dim3;
    String name;
    Shape(){
        dim1 = 1.0;
        dim2 = 3.14;
        dim3 = 0.5;
        name = "Not defined.";
        System.out.println("Non-parameterized constructor invoked.");
    }
    void setDta(double d1, String shapeName){
        dim1 = d1;
        name = shapeName;
    }
    void setData(double d1, double d2, String shapeName){
        dim1 = d1;
        dim2 = d2;
        name = shapeName;
    }
    double area(){
        if (name.equals("Circle"))
        return (dim2 * dim1 * dim1);
        else if(name.equals("Square"))
        return (dim1 * dim1);
        else if(name.equals("Rectangle"))
        return (dim1 *dim2);
        else if(name.equals("Triangle"))
        return(dim1 * dim2 * dim3);
        else
              return 0.0;
        
    }
}