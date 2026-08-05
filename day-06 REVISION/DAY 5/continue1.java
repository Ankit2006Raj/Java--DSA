class continue1 {
    public static void main(String[] args) {
        int a = 10;
        int i;

        for (i = 1; i <= 10; i++) {
            if (a == 10)
                continue;
            System.out.println(i);
        }

        System.out.println(i);
    }
}
