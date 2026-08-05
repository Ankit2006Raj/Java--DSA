public class MathMethodsDemo {

    public static void main(String[] args) {

        int a = 20;
        int b = 15;
        int number = -25;

        // Math.min()
        System.out.println("Minimum = " + Math.min(a, b));

        // Math.max()
        System.out.println("Maximum = " + Math.max(a, b));

        // Math.sqrt()
        System.out.println("Square Root of 25 = " + Math.sqrt(25));

        // Math.pow()
        System.out.println("2 raised to the power 5 = " + Math.pow(2, 5));

        // Average (Math.avg() does not exist in Java)
        double average = (a + b) / 2.0;
        System.out.println("Average = " + average);

        // Math.abs()
        System.out.println("Absolute Value of " + number + " = " + Math.abs(number));

        // Extra useful Math methods
        System.out.println("Ceiling of 5.2 = " + Math.ceil(5.2));
        System.out.println("Floor of 5.8 = " + Math.floor(5.8));
        System.out.println("Round of 5.6 = " + Math.round(5.6));
        System.out.println("Random Number = " + Math.random());
    }
}