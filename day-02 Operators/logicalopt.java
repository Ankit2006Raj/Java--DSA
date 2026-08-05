public class logicalopt {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        // AND operator (&&)
        System.out.println("(a > 5 && b < 10) = " + (a > 5 && b < 10));  // true && true = true
        System.out.println("(a < 5 && b < 10) = " + (a < 5 && b < 10));  // false && true = false

        // OR operator (||)
        System.out.println("(a > 5 || b > 10) = " + (a > 5 || b > 10));  // true || false = true
        System.out.println("(a < 5 || b > 10) = " + (a < 5 || b > 10));  // false || false = false

        // NOT operator (!)
        System.out.println("!(a > b) = " + !(a > b));  // !(true) = false
        System.out.println("!(a < b) = " + !(a < b));  // !(false) = true
    }
}
