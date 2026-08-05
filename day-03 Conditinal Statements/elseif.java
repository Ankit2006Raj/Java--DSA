public class elseif {
    public static void main (String args[]){
        int age = 14;
        if (age >= 18) {
            System.out.println("adult : drive , vote, marriage");
        }
        else if(age >13 && age <18){
            System.out.println("teenager : no drive , no vote, no marriage");
        }
        else {
            System.out.println("not adult : no drive , no vote, no marriage");
        }
    }
}
