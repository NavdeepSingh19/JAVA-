//3. Write a program to swap two numbers using a third variable.
public class exp3 {
    public static void main(String[] args) {
        int a=1;
        int b=2;
       

        System.out.println("Value of a : " + a +" , Value of b : "+ b );
        
        
        int temp =a;
        a=b;
        b=temp;
        
        System.out.println("Value of a : " + a +" , Value of b : "+ b );
    }
}
