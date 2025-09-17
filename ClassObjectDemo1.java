class ClassObjectDemo1 {
    public static void main(String[]args){
        System.out.println("Class and Object :");
        Student s;
        s = new Student();
        s.rollNo = 16;
        s.name = "Vaibhavi";
        s.totalMarks = 495.8;
        System.out.println("\nStudent details are :");
        System.out.println("ROll No : " + s.rollNo);
        System.out.println("Name : " + s.name);
        System.out.println("Total Marks : " + s.totalMarks);
        double per = (s.totalMarks / 500.0) * 100.0;
        System.out.println("Percentage : " + per);
        System.out.println("Thank You.");

        
    }
}
    class Student{
        int rollNo;
        String name;
        double totalMarks;
    
}