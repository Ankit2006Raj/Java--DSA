public class Hrhombus {

    public static void hollow_rhombus(int n) {
        int totRows = n;
        int totCols = n;

        for (int i = 1; i <= totRows; i++) {

            // spaces before stars
            for (int j = 1; j <= (n - i); j++) {
                System.out.print(" ");
            }

            // hollow rectangle stars
            for (int j = 1; j <= totCols; j++) {
                if (i == 1 || i == totRows || j == 1 || j == totCols) {
                    // boundary cells
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        hollow_rhombus(5);
    }
}
