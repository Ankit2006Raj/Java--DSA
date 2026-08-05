class armstrong {
    public static void main(String[] args) {
        int a = 153;
        int temp = a;
        int s = 0;

        while (a > 0) {
            int r = a % 10;
            s = s + r * r * r;
            a = a / 10;
        }

        if (s == temp) {
            System.out.println(temp + " is an Armstrong number");
        } else {
            System.out.println(temp + " is not an Armstrong number");
        }
    }
}
