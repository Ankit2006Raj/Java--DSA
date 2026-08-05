class continue6{
    public static void main(String[] args) {
        int a = 10;
        int i = 1;

        while (i <= 10) {
            if (a == 10) {
                i++;
                continue;
            }
            System.out.println(i);
            i++;
        }

        System.out.println(i);
    }
}
