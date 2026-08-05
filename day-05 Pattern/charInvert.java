public class charInvert {
    public static void main (String [] args){
        int n=5;
        
        for(int line = 1; line <= n; line++){
            char ch = 'A';
            
            for(int character = 1; character <= n-line+1; character++){
                System.out.print(ch +" ");
                ch++;
            }
            System.out.println();
        }
    }
}