public class exp14 {
    public static void main(String[] args) {
        int num = 42;

        String binary = Integer.toBinaryString(num);
        String hex = Integer.toHexString(num);

        System.out.println("Binary representation of 42: " + binary);
        System.out.println("Hexadecimal representation of 42: " + hex);
    }
}
