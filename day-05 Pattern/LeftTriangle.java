public class LeftTriangle {
    public static void main(String[] args) {
        int row = 4; // 1. Yahan 4 kijiye
        for(int i=1; i<=row; i++){
            
            for(int k=3; k>=i; k--){ 
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}