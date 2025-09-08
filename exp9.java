public class exp9 {
     public static void main(String[] args) {
        int num = 50;
        Integer obj = num; 

        System.out.println("Autoboxed Integer: " + obj);

        int newNum = obj; 
        System.out.println("Unboxed int: " + newNum);
        System.out.println("Unboxed int: " + newNum);
    }
}
