import java.util.Scanner;

class vowel2 {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.println("Enter a char");
        String a = ob.nextLine();

        if (a.equals("a") || a.equals("e") || a.equals("i") || a.equals("o") || a.equals("u")
                || a.equals("A") || a.equals("E") || a.equals("I") || a.equals("O") || a.equals("U")) {
            System.out.println(a + " is vowel.");
        } else {
            System.out.println(a + " is consonant.");
        }

        ob.close();
    }
}
