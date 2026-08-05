public class character1 {
    public static void main (String [] args){
        // char ch = 'A';  <-- Yahan se hata kar loop ke andar daalna hai
        
        for(int line = 1; line <= 5; line++){
            char ch = 'A'; // Har nayi line shuru hone se pehle 'ch' fir se 'A' ban jayega
            
            for(int character = 1; character <= line; character++){
                System.out.print(ch +" ");
                ch++;
            }
            System.out.println();
        }
    }
}