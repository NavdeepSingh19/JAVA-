public class exp13 {
    static int staticVar = 100; // Shared across all objects
    int instanceVar = 200;      // Unique to each object

    public static void main(String[] args) {
        exp13 obj1 = new exp13();
        exp13 obj2 = new exp13();

        obj1.instanceVar = 300;
        obj2.staticVar = 400;

        System.out.println("obj1 - instanceVar: " + obj1.instanceVar);
        System.out.println("obj2 - instanceVar: " + obj2.instanceVar);
        System.out.println("obj1 - staticVar: " + obj1.staticVar);
        System.out.println("obj2 - staticVar: " + obj2.staticVar);
    }
}
