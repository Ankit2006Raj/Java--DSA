class sumdigit1 {
    public static void main(String[] args) {
        int a = 123;
        int s = 0;

        for (int i = a; i > 0; i = i / 10) {
            int r = i % 10;
            s = s + r;
        }

        System.out.println("Sum of digit " + s);
    }
}
