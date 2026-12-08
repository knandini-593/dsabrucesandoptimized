import java.util.HashMap;

class FrequencyOptimized {
    public static void main(String[] args) {
        int[] arr = {10, 20, 10, 30, 10};
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int x : arr)
            map.put(x, map.getOrDefault(x, 0) + 1);

        int target = 10;
        System.out.println("Frequency: " + map.getOrDefault(target, 0));
    }
}