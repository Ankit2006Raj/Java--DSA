class elseif4 {
    public static void main(String[] args) {
        int a = 30, b = 40, c = 20;

        if (a > b && a > c) {
            System.out.println("a");
        } else if (b > a && b > c) {
            System.out.println("b");
        } else {
            System.out.println("c");
        }
    }
}
