import java.util.Arrays;

class ReverseBrute {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int[] result = new int[arr.length];

        for (int i = 0; i < arr.length; i++)
            result[i] = arr[arr.length - 1 - i];

        System.out.println(Arrays.toString(result));
    }
}