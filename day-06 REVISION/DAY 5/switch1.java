class switch1 {
    public static void main(String[] args) {
        int a = 10, b = 5;
        char c = '%';

        switch (c) {
            case '+':
                System.out.print("sum=" + (a + b));
                break;
            case '-':
                System.out.print("sub=" + (a - b));
                break;
            case '*':
                System.out.print("mul=" + (a * b));
                break;
            case '/':
                System.out.print("div=" + (a / b));
                break;
            case '%':
                System.out.print("mod=" + (a % b));
                break;
            default:
                System.out.print("sorry wrong choice");
        }
    }
}
