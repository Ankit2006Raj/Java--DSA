import java.util.Scanner;

public class VowelConstant {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.println("Enter the character");
        char ch = ob.next().charAt(0);

        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'
                || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
            System.out.println("vowel character");
        } else {
            System.out.println("consonant character");
        }

        ob.close();
    }
}
