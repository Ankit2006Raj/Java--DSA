public class FuncBasic2 {
    //Reactangle area
    public static int RectangleArea(int lenght , int width){
        return lenght*width;
    }
    public static int SquareArea(int side){
        return side*side;
    }
    public static double TriangleArea(int base, int height){
        return 0.5*base*height;
    }
    public static void main(String[] args) {
        System.out.println("Rectangel Area = " +RectangleArea(10,5));
        System.out.println("Square Area = " +SquareArea(5));
        System.out.println("Triangle Area = " +TriangleArea(10, 8));
    }
    
}
