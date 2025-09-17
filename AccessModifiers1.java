// 7 error in this code because motive is  the program has not be compiles. because we are trying to access the Private members of the class which is outside its scope, the Compiler is generating error and is unable to compile the program.
/*class AccessModifiers1 {
  public static void main(String[] args) {
    System.out.println("\t -- Access Control Mechanism --");
    Cylinder obj = new Cylinder();
    obj.radius = 5.0f;
    obj.height = 10.0f;
    Cylinder.pi = 3.1415f;
    obj.area = Cylinder.pi * obj.radius * obj.radius;
    obj.volume = obj.area * obj.height;
    System.out.println("\nDetails of Cylinder :");
    System.out.println("Area : " + obj.area + ", Volume :" + obj.volume);
    System.out.println("\nThank you.");
    
  }
}
class Cylinder {
  float radius, height;
  private static float pi = 3.14f;
  private float area, volume;

}*/