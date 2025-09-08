//4. Write a program to swap two numbers without using a third variable.
public class exp4 {
    public static void main(String[] args) {
        int a=5;
        int b=40;
        System.out.println("The value of a: " + a + " The value of b: " + b );
        
        a=a+b;
        b=a-b;
        a=a-b;
        
        System.out.println("The value of a: " + a + " The value of b: " + b );

    }
}
