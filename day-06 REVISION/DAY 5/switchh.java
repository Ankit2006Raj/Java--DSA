class switchh {
    public static void main(String[] args) {
        int a = 10, b = 50, c = 1;

        switch (c) {
            case 1:
                System.out.print("sum=" + (a + b));
                break;
            case 2:
                System.out.print("sub=" + (a - b));
                break;
            case 3:
                System.out.print("mul=" + (a * b));
                break;
            case 4:
                System.out.print("div=" + (a / b));
                break;
            default:
                System.out.print("sorry wrong choice");
        }
    }
}
