import java.util.HashSet;

class IntersectionOptimized {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40};
        int[] b = {20, 40, 50};

        HashSet<Integer> set = new HashSet<>();

        for (int x : a)
            set.add(x);

        HashSet<Integer> printed = new HashSet<>();

        for (int x : b) {
            if (set.contains(x) && printed.add(x))
                System.out.print(x + " ");
        }
    }
}