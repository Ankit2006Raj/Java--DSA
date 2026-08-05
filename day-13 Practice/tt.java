class tt {
    int[] table(int x) {
        int[] arr = new int[10];
        for (int i = 0; i < 10; i++) {
            arr[i] = x * (i + 1);
        }
        return arr;
    }

    public static void main(String[] args) {
        tt ob = new tt();
        int[] a = ob.table(5);

        for (int i = 0; i < 10; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
