public class characterB {
    public static void main (String [] args){
        char a=65;
        for(int line=0; line<=5;line++){
            for(int character=0; character<=line; character++){
                System.out.print((char)(a+character)+" ");
            }
            System.out.println();
        }
    }
    
}
