public class blockscope {
    public static void main(String[] args) {
        if (true) {
            int y = 20;   // block scope
            System.out.println(y);
        }
        // System.out.println(y);  // Error: y not accessible here
    }
}
