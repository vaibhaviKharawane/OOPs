public class MethodOverloading1 {
    public static void main(String[]args){
        System.out.println("Varaible Length Arguments : ");
        Addition add = new Addition();
        add.add(40);
        int a = add.add(20, 40);
        System.out.println("Addition : " + a);
        add.add("Hello All!", "Good Morning");
        add.add();
        add.add(40, 50.5f);
        System.out.println("Thank you.");
    }
}
class Addition {
    void add() {
        System.out.println("\nThe add()method without any parameters :");
        int n1, n2;
        System.out.print("Enter 2 numbers :");
        n1 = Integer.parseInt(System.console().readLine());
        n2 = Integer.parseInt(System.console().readLine());
        System.out.println("Addition :" + (n1+n2));
    }
    int add(int a, int b){
        System.out.println("\nThe add() method with 2 int parameters :");
        return (a + b);
    }
    void add(double m, double n){
        System.out.println("nThe add() method with 2 double parameters :");
        System.out.println("Addition :" + (m + n));
    } 
    void add(int no){
        System.out.println("\nThe add() method with 1 single int parameter :");
        System.out.println("Addition :" + (no+no));
    }
    void add(int i, float f){
        System.out.println("\nThe add() method with 2 parameters, 1 int and 1 float :");
        System.out.println("Addition :"+ (i + f));
    }
    void add(String s1, String s2){
        System.out.println("\nThe add() method with 2 String parameters :");
        System.out.println("Concatenation :" + (s1 + s2));
    }
}

