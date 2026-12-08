class SumDigitsBrute {
    public static void main(String[] args) {
        int n = 1234, sum = 0;
        String s = String.valueOf(n);

        for (int i = 0; i < s.length(); i++) {
            sum += s.charAt(i) - '0';
        }

        System.out.println("Sum: " + sum);
    }
}