//Write a program to print default values of instance variables in a class.
public class exp7 {

    int intV;
    double doubleV;
    boolean booleanV;
    char charV;
    String stringV;

    public void printDefaults() {
        System.out.println("Default int value: " + intV);
        System.out.println("Default double value: " + doubleV);
        System.out.println("Default boolean value: " + booleanV);
        System.out.println("Default char value: [" + charV + "]");
        System.out.println("Default String value: " + stringV);
    }

    public static void main(String[] args) {
        exp7 obj = new exp7();
        obj.printDefaults();
    }
}
