public class typeconversion {
    public static void main(String[] args) {
        // Implicit Type Conversion (Widening)
        int intValue = 100;
        double doubleValue = intValue; // int to double
        System.out.println("Implicit Conversion: " + doubleValue);

        // Explicit Type Conversion (Narrowing)
        double anotherDoubleValue = 9.78;
        int anotherIntValue = (int) anotherDoubleValue; // double to int
        System.out.println("Explicit Conversion: " + anotherIntValue);
    }
    
}
