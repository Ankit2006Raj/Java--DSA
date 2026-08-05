class SumOfDigit2 {
    public static void main(String[] args) {
        int a = 123;
        int s = 0;

        for (; a > 0; ) {
            int r = a % 10;
            s = s + r;
            a = a / 10;
        }

        System.out.println("Sum of digit " + s);
    }
}
