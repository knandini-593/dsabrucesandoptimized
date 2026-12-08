import java.util.Arrays;

class SecondLargestBrute {
    public static void main(String[] args) {
        int[] arr = {10, 50, 20, 40, 50};
        Arrays.sort(arr);

        int largest = arr[arr.length - 1];
        int i = arr.length - 2;

        while (i >= 0 && arr[i] == largest)
            i--;

        if (i >= 0)
            System.out.println("Second largest: " + arr[i]);
        else
            System.out.println("No second largest");
    }
}