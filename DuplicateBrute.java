public class DuplicateBrute {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40};
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    found = true;
                    break;
                }
            }
        }

        System.out.println(found ? "Duplicates found" : "No duplicates");
    }
} 
