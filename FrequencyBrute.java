class FrequencyBrute {
    public static void main(String[] args) {
        int[] arr = {10, 20, 10, 30, 10};
        int target = 10, count = 0;

        for (int x : arr) {
            if (x == target)
                count++;
        }

        System.out.println("Frequency: " + count);
    }
}