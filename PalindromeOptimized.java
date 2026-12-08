class PalindromeOptimized {
    public static void main(String[] args) {
        int n = 12321;
        int divisor = 1;

        while (n / divisor >= 10) {
            divisor = divisor * 10;
        }

        boolean palindrome = true;

        while (n > 0) {
            int first = n / divisor;
            int last = n % 10;

            if (first != last) {
                palindrome = false;
                break;
            }

            n = (n % divisor) / 10;
            divisor = divisor / 100;
        }

        System.out.println(palindrome ? "Palindrome" : "Not Palindrome");
    }
}