class array6 {
    public static void main(String[] args) {

        int s = 0;
        int[] arr = {10, 5, 7, 9, 4, 2, 6, 78, 31, 17, 13, 41, 67, 89, 59, 6, 35};

        for (int i = 0; i < arr.length; i++) {
            int c = 0;

            if (arr[i] > 1) {
                for (int j = 2; j <= arr[i] / 2; j++) {
                    if (arr[i] % j == 0) {
                        c++;
                        break;
                    }
                }

                if (c == 0) {
                    System.out.println(arr[i]);
                    s = s + arr[i];
                }
            }
        }

        System.out.println("sum of prime elements of array = " + s);
    }
}
