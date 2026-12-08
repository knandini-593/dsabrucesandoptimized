import java.util.Arrays;

class MergeBrute {
    public static void main(String[] args) {
        int[] a = {1, 3, 5};
        int[] b = {2, 4, 6};
        int[] result = new int[a.length + b.length];

        for (int i = 0; i < a.length; i++)
            result[i] = a[i];

        for (int i = 0; i < b.length; i++)
            result[a.length + i] = b[i];

        Arrays.sort(result);
        System.out.println(Arrays.toString(result));
    }
}