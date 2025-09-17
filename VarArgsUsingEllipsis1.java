public class VarArgsUsingEllipsis1 {
    public static void main(String[] args) {
        System.out.println("Varaible Length Arguments :");
        VarArgs obj = new VarArgs();
        int a = 20, b = 40;
        obj.numbers(a, b);
        obj.numbers(2, 4, 6, 8, 10);
        obj.numbers();
        System.out.print("\nEnter number of values you want to input :");
        int size = Integer.parseInt(System.console().readLine());
        int d[] = new int[size];
        System.out.print("Enter " + size + "values :");
        for(int i = 0; i < size; ++i)
        d[i] = Integer.parseInt(System.console().readLine());
        obj.numbers(d);
        System.out.println("Thank you.");
    }
}
class VarArgs {
    void numbers(int...a){
        System.out.println("\nNumber of arguments passed(size of array) :" + a.length);
        if(a.length > 0){
            int sum = 0;
            for(int i = 0; i <a.length; ++i){
                System.out.println("a[" + i + "] : " +a[i]);
                sum += a[i];
            }
            System.out.println("Sum of all " + a.length + "elements : " + sum);
        }
    }
}