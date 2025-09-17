public class MultipleObjects1 {
    public static void main(String[] args) {
        System.out.println("Class and Object : ");
        Student s1 ;
        s1 = new Student();
        s1.rollNo = 16;
        s1.name = "Yashu";
        s1.totalMarks = 486.8;

        Student s2 = new Student();
        s2.rollNo = 104;
        s2.name = "Samruddhi";
        s2.totalMarks = 499.9;

        Student s3 = new Student();
        System.out.println("Enter a student 's details :");
        System.out.print("Roll No : ");
        s3.rollNo = Integer.parseInt(System.console().readLine());
        System.out.print("Name : ");
        s3.name = System.console().readLine();
        System.out.print("Total Marks : ");
        s3.totalMarks = Double.parseDouble(System.console().readLine());

    }
    }
    class Student{
        int rollNo;
        String name;
        double totalMarks;
    }

