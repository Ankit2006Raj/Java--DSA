public class charInvert1 {
    public static void main (String [] args){
        int n=5;
        char ch = 'A';
        
        for(int line = 1; line <= n; line++){
            for(int character = 1; character <= n-line+1; character++){
                System.out.print(ch +" ");
                ch++;
            }
            System.out.println();
        }
    }
}