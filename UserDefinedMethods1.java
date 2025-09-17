public class UserDefinedMethods1 {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.id = 1001;
        e1.name = "yashu";
        e1.ctc = 28.5;
        Employee e2 = new Employee();
        e2.id = 1002;
        e2.name = "Paresh";
        e2.ctc = 30.2;
        System.out.println("\nEmployee 1 details are:");
        e1.showDetails();
        System.out.println("\nEmployee 2 details are :");
        e2.showDetails();
        System.out.println("\nThank you.");

       }
}
    class Employee {
        int id;
        String name;
        double ctc;
        void showDetails() {
            System.out.printf("ID : %d, Name : %s and package(CTC) in Lakh Rs : %.2f/-.\n", id, name, ctc);
        }
    }
