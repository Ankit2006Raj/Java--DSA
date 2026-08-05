class elseif {
    public static void main(String[] args) {
        int a = 10, b = 5, c = 1;

        if (c == 1) {
            System.out.println("sum=" + (a + b));
        } else if (c == 2) {
            System.out.println("sub=" + (a - b));
        } else if (c == 3) {
            System.out.println("mul=" + (a * b));
        } else if (c == 4) {
            System.out.println("div=" + (a / b));
        } else {
            System.out.println("sorry wrong choice");
        }
    }
}
