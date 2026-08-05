public class AlphabeticPyramid2 {
    public static void main(String[] args) {
        for(int i=0;i<4; i++){
            char ch= 'A';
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
