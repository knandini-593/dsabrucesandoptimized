class LargestDigitBrute {
    public static void main(String[] args) {
        int n = 5832, temp = n;
        int[] digits = new int[10];
        int count = 0, max = 0;

        while (temp > 0) {
            digits[count++] = temp % 10;
            temp = temp / 10;
        }

        for (int i = 0; i < count; i++) {
            if (digits[i] > max)
                max = digits[i];
        }

        System.out.println("Largest digit: " + max);
    }
}