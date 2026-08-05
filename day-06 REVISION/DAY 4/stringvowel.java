import java.util.Scanner;

class stringvowel {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);

        System.out.println("enter an alphabet:");
        String a = ob.nextLine();

        if (a.equals("a") || a.equals("e") || a.equals("i") || a.equals("o") || a.equals("u")) {
            System.out.println(a + " is vowel.");
        } else {
            System.out.println(a + " is consonant.");
        }

        ob.close();
    }
}
