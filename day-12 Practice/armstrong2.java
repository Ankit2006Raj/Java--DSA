class armstrong2 {
    public static void main(String[] args) {
        for (int i = 100; i <= 999; i++) {
            int a = i;
            int s = 0;

            while (a > 0) {
                int r = a % 10;
                s = s + r * r * r;
                a = a / 10;
            }

            if (s == i) {
                System.out.println(i);
            }
        }
    }
}
