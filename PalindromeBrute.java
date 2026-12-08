class PalindromeBrute {
    public static void main(String[] args) {
        int n = 121, temp = n, reverse = 0;

        while (temp > 0) {
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp = temp / 10;
        }

        if (n == reverse)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}