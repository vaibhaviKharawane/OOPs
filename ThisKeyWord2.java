class ThisKeyWord2{
  public static void main(String[] args) {
    System.out.println("\t -- The \"this\"KeyWord--\n");
    Person stud = new Person(101, " Vaibhavi ", 105.99f);
    Person Staff = new Person("Yashu", 24.5f);
    System.out.println("\nDetails of stud object : " + stud + " are :");
    stud.showDetails();
    System.out.println("\nDetails of Staff object : "+ Staff + "are :");
    Staff.showDetails();
    System.out.println("Thank you.");
  }
}
class Person{
  String name, role;
  float d;
  int i;
  Person(String name, float d){
       this.name = name;
       this.d = d;
       role = "Staff";
       System.out.println(role + " Object initialized.");
  }
  Person(int i, String name, float d){
    this.i = i;
    this.name = name;
     this.d = d;
     role = "Student";
     System.out.println(role + " Object initialized.");
  }
  void showDetails() {
    System.out.println(role + " details using the object " + this + " : ");
    if(this.role == "Staff")
    System.out.println("Name : " + this.name + ", Salary Rs :" + this.d);
    else if(role == "Student")
    System.out.println("Name : " + name + ", Roll No : " + i + ", Percentage :"+ d);
  }
}