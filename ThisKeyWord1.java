public class ThisKeyWord1 {
  public static void main(String[]args){
    System.out.println("\t-- The\"this\"Keyword --\n");
    ThisKeyWord obj1 = new ThisKeyWord();
    ThisKeyWord obj2 = new ThisKeyWord();
    System.out.println("ID of obj1 : " + obj1);
    obj1.showID();
    System.out.println("\nID of obj2 :" + obj2);
    obj2.showID();
    System.out.println("\nThank You.");
  }
}
class ThisKeyWord{
  void showID(){
    System.out.println("Object ID that invoked the method :" + this);
  }
}
