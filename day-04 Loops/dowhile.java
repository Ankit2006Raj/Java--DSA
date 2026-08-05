public class dowhile {
    public static void main(String[] args) {
        int n = 10899;
        int rev = 0;
        do {
            int lastdigit = n % 10;
            rev = (rev * 10) + lastdigit;
            n = n / 10;
        } while (n > 0);
        System.out.println(rev);
    }
    
}
