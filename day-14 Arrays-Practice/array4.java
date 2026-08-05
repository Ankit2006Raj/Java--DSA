class Demo {
    public static void main(String[] args) {
        int[] arr = {2, 10, 5, 7, 9, 4, 2, 6, 78, 31, 17, 13, 41, 67, 89, 59, 6, 35};
        int s = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                System.out.println(arr[i]);
                s = s + arr[i];
            }
        }

        System.out.println("sum of even elements of array = " + s);
    }
}
