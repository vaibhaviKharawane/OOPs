class StaticMembers1 {
public static void main(String[]args) {
System.out.println("\t -- Static Variables --");
Circle objC1 = new Circle();
objC1.setCircle(5.0f);
Triangle objT1 = new Triangle();
objT1.setTriangle(20.0f, 15.0f);
Circle objC2 = new Circle();
objC2.setCircle(8.0f);
objC2.pi = 3.1415f;
Triangle objT2 = new Triangle();
objT2.setTriangle(5.0f, 6.0f);
System.out.println("\nArea of Circle 1 : " + objC1.getArea());
System.out.println("Area of Circle 2 : " + objC2.getArea());
objT1.area = Triangle.half * objT1.getBase() * objT1.getHeight();
objT2.area = objT2.half * objT2.getBase() * objT2.getHeight();
System.out.println("\nArea of Triangle 1 : " + objT1.area);
System.out.println("Area of Triangle 1 : " + objT2.area);
System.out.println("\nThank you.");
}
}
class Circle {
private float radius;
static float pi = 3.14f;
float area;
void setCircle(float r) {
radius = r;
}

float getArea() {
area = pi * radius * radius;
return area;
}
}
class Triangle {
private float base, height;
static float half = 0.5f;
float area;
void setTriangle(float b, float h) {
base = b;
height = h;
}
float getBase() {
return base;
}
float getHeight() {
return height;
}
}