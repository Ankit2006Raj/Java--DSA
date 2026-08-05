public class methodscope {
    public static void myMethod() {
        int x = 10;   // method scope
        System.out.println(x);
    }

    public static void main(String[] args) {
        myMethod();
        // System.out.println(x);  // Error: x not accessible here
    }
}
