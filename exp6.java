import java.util.Scanner;

public class exp6 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        double num = scanner.nextDouble();

        System.out.println("Your Number is: " + num);

        if (num > 0) {
            System.out.println("Number is POSITIVE: " + num);
        } else if (num < 0) {
            System.out.println("Number is NEGATIVE: " + num);
        } else {
            System.out.println("Number is ZERO: " + num);
        }

        scanner.close();
    }
}
