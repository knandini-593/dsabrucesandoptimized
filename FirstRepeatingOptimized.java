import java.util.HashMap;

class FirstRepeatingOptimized {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 10};
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int x : arr)
            map.put(x, map.getOrDefault(x, 0) + 1);

        for (int x : arr) {
            if (map.get(x) > 1) {
                System.out.println("First repeating: " + x);
                return;
            }
        }

        System.out.println("No repeating element");
    }
}