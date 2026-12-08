import java.util.Arrays;

class RemoveDuplicatesBrute {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 3, 4, 4};
        int[] result = new int[arr.length];
        int count = 0;

        for (int x : arr) {
            boolean found = false;

            for (int i = 0; i < count; i++) {
                if (result[i] == x) {
                    found = true;
                    break;
                }
            }

            if (!found)
                result[count++] = x;
        }

        for (int i = 0; i < count; i++)
            System.out.print(result[i] + " ");
    }
}