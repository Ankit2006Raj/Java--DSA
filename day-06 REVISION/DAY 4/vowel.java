import java.util.Scanner;

class vowel {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.println("enter the alphabet character :");
        char ch = ob.next().charAt(0);

        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'
                || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
            System.out.println("alphabet is vowel");
        } else {
            System.out.println("alphabet is consonant");
        }

        ob.close();
    }
}
