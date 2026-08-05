public class funcoverdt {
    
    public static int sum(int a, int b) {
        return a + b;
    }

    // func to calc sum of float num
    public static float sum(float a, float b) {
        return a + b ;
    }

    public static void main(String[] args) {
        System.out.println(sum(2, 6));
        System.out.println(sum(2.5f,8.5f));
    }
}

