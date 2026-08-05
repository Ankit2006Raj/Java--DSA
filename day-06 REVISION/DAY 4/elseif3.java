class elseif3 {
    public static void main(String[] args) {
        float a = 55, b = 65, c = 60;
        float p = ((a + b + c) / 300) * 100;
        System.out.println("overall performance=" + p);

        if (a < 30 || b < 30 || c < 30) {
            System.out.println("fail");
        } else if (p >= 60 && p <= 100) {
            System.out.println("first div");
        } else if (p >= 45 && p <= 59) {
            System.out.println("second div");
        } else if (p >= 33 && p <= 44) {
            System.out.println("third div");
        } else {
            System.out.println("fail");
        }
    }
}
