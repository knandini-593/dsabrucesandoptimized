class ArmstrongOptimized {
    public static void main(String[] args) {
        int n = 153, temp = n, count = 0, sum = 0;

        do {
            count++;
            temp /= 10;
        } while (temp > 0);

        temp = n;

        do {
            int digit = temp % 10;
            int power = 1;

            for (int i = 1; i <= count; i++)
                power *= digit;

            sum += power;
            temp /= 10;
        } while (temp > 0);

        System.out.println(sum == n ? "Armstrong" : "Not Armstrong");
    }
}