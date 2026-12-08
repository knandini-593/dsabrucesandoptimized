class SecondLargestOptimized {
    public static void main(String[] args) {
        int[] arr = {10, 50, 20, 40, 50};
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int x : arr) {
            if (x > largest) {
                second = largest;
                largest = x;
            } else if (x > second && x != largest) {
                second = x;
            }
        }

        if (second == Integer.MIN_VALUE)
            System.out.println("No second largest");
        else
            System.out.println("Second largest: " + second);
    }
}