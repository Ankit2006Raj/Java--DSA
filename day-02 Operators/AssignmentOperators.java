public class AssignmentOperators {
    public static void main(String[] args) {
        int a = 10;   // simple assignment
        int b = 3;

        System.out.println("Initial a = " + a);

        a += b;  // a = a + b
        System.out.println("a += b : " + a);

        a -= b;  // a = a - b
        System.out.println("a -= b : " + a);

        a *= b;  // a = a * b
        System.out.println("a *= b : " + a);

        a /= b;  // a = a / b
        System.out.println("a /= b : " + a);

        a %= b;  // a = a % b
        System.out.println("a %= b : " + a);
    }
}
