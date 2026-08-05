import java.util.Scanner;

class abc {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);
        System.out.println("Enter the radius");
        float r = ob.nextFloat();
        float area = 3.14f * r * r;
        System.out.println("Area of circle=" + area);
        ob.close();
    }
}
