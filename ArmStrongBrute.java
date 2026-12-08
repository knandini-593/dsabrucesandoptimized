public class ArmStrongBrute {
    public static void main(String[] args) {
        int n = 153, temp = n, count = 0, sum = 0;
        int[] digits = new int[10];

        while (temp > 0) {
            digits[count++] = temp % 10;
            temp /= 10;
        }

        for (int i = 0; i < count; i++) {
            int power = 1;
            for (int j = 0; j < count; j++)
                power *= digits[i];

            sum += power;
        }

        System.out.println(sum == n ? "Armstrong" : "Not Armstrong");
    }
} 
