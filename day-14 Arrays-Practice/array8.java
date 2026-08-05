class array8 {
    public static void main(String[] args) {
        int[] arr = {5, 7, 9, 12, 15, 27, 29};
        int n = 9;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == n) {
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("Element not found");
        else
            System.out.println("Element found");
    }
}
