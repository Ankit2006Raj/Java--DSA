public class SumofdigitsWhile {
    public static void main(String[]args){
        int a=123;
        int s=0;
        while(a>0)
        {
            int r=a%10;
            s=s+r;
            System.out.println(s);
            a=a/10;
        }
        System.out.println("Sum of digits = "+s);
    }
}