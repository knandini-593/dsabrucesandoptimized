import java.util.Arrays;

class MoveZerosBrute {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        int[] result = new int[arr.length];
        int index = 0;

        for (int x : arr) {
            if (x != 0)
                result[index++] = x;
        }

        System.out.println(Arrays.toString(result));
    }
}