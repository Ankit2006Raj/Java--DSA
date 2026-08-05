public class SerachIn2DArr {

    public static void main(String[] args) {

        int arr[][]={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        int key=8;

        for(int i=0;i<3;i++){

            for(int j=0;j<3;j++){

                if(arr[i][j]==key){

                    System.out.println("Found at Row "+i+" Column "+j);

                }

            }

        }

    }
}