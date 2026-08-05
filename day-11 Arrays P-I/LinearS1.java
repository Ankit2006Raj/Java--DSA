public class LinearS1 {

    public static int linearsearch(String[] items, String key) {
        for (int i = 0; i < items.length; i++) {
            if (items[i].equals(key)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String menu[] = { "samosa", "chaat", "jalebi", "kachori", "tea" };
        String key = "chaat";

        int index = linearsearch(menu, key);

        if (index == -1) {
            System.out.println("Item not found");
        } else {
            System.out.println("Item found at index: " + index);
        }
    }
}
