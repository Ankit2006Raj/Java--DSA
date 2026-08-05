import java.util.Scanner;
class election{
    public static void main(String args[]){
	    Scanner ob = new Scanner(System.in);
		System.out.print("Enter year:");
		int year=ob.nextInt();
		if(year%5==4)
			{
		    System.out.println("Lok Sabha election year");
		    }
		else
		{
	        int a=4-(year%5);
			System.out.println("Next election year after "+a+" year.");
	        
		}		
	    
		
		
	}
}