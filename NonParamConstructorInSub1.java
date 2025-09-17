public class NonParamConstructorInSub1 {
  public static void main(String[] args) {
    System.out.println("\t -- Non-Parameterized Constructor in Subclass --\n");
    Employee e1 = new Employee();
    System.out.println("\nEmployee  (default) details are :");
    e1.showPerson();
    e1.showEmployee();
    e1.name = "Vaibhavi Kharawane";
    e1.age = 20;
    e1.post = "Jr.Developer";
    e1.ctc = 24.5;
    System.out.println("\nEmployee details, after setting new values, are :");
    e1.showPerson();
    e1.showEmployee();
    System.out.println("\nThank You.");
  }
}
class Person {
  String name;
  int age;
  void showPerson() {
    System.out.println("Name : " + name + ", Age : " +  age + " years old.");
  }
}
//Total members : 3, Data members : 2, Member method : 1
class Employee extends Person {
  String post;
  double ctc;
  Employee() {
    name = "NA";
    age = 0;
    post = "NA";
    ctc = 0.0;
    System.out.println("Constructor of Employee class(SubClass) invoked.");
  }
  void showEmployee() {
    System.out.println("Post : " + post + ", and Annual CTC in Rs : " + ctc + "/-");
  }
}
//Total members  : 3 + 3 = 6, Data members : 2 + 2 = 4, Member methods : 1 + 1 = 2
