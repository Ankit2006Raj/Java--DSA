class Ifage {
    public static void main(String[] args) {
        int age = 15;

        if (age < 18) {
            System.out.println("person can vote after " + (18 - age) + " year");
        } else {
            System.out.println("person can vote");
        }
    }
}
