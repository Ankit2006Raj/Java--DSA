public class AlphabeticPyramid1 {
    public static void main(String[] args) {
        char ch= 'A';
        for(int i=0;i<4; i++){
            for(int k=3;k>i;k--){
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++){
                System.out.print(ch+ " ");
                ch++;
            }
            System.out.println();
        }
    }
    
}
