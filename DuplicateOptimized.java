import java.util.HashSet;

class DuplicateOptimized {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40};
        HashSet<Integer> set = new HashSet<>();
        boolean found = false;

        for (int x : arr) {
            if (set.contains(x)) {
                found = true;
                break;
            }
            set.add(x);
        }

        System.out.println(found ? "Duplicates found" : "No duplicates");
    }
}