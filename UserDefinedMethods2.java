import java.util.Scanner;

class UserDefinedMethods2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Methods with parameters and return value:");

        Circle c1 = new Circle();
        Triangle t1 = new Triangle();

        // Hardcoded values
        c1.setRadius(5.0);
        t1.setDimensions(25.5, 30.0);

        Circle c2 = new Circle();
        Triangle t2 = new Triangle();

        System.out.print("\nEnter radius of a circle: ");
        double radius = sc.nextDouble();
        c2.setRadius(radius);

        System.out.print("\nEnter base of the triangle: ");
        double base = sc.nextDouble();
        System.out.print("Enter height of the triangle: ");
        double height = sc.nextDouble();
        t2.setDimensions(base, height);

        // Display results
        System.out.println("\nCircle 1 details are:");
        System.out.println("Area: " + c1.getArea());

        System.out.println("\nCircle 2 details are:");
        System.out.println("Area: " + c2.getArea());

        System.out.println("\nTriangle 1 details are:");
        System.out.println("Area: " + t1.getArea());

        System.out.println("\nTriangle 2 details are:");
        System.out.println("Area: " + t2.getArea());

        System.out.println("\nThank you.");

        sc.close();
    }
}

class Circle {
    double pi = 3.14;
    double r;

    void setRadius(double rad) {
        r = rad;
    }

    double getArea() {
        return pi * r * r;
    }
}

class Triangle {
    double b, h;

    void setDimensions(double base, double height) {
        b = base;
        h = height;
    }

    double getArea() {
        return 0.5 * b * h;
    }

    public void showTriangle() {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'showTriangle'");
    }
}
