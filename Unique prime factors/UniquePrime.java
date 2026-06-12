import java.util.Scanner;

public class UniquePrime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read the number
        int n = scanner.nextInt();

        // Loop from 2 to n
        for (int i = 2; i <= n; i++) {
            // If i divides n
            if (n % i == 0) {
                // Check if i is prime (no smaller divisor)
                int count = 0;
                for (int j = 2; j * j <= i; j++) {
                    if (i % j == 0) {
                        count++;
                    }
                }

                // If prime, print and divide n completely by i
                if (count == 0) {
                    System.out.print(i + " ");
                    while (n % i == 0) {
                        n = n / i;
                    }
                }
            }
        }

        scanner.close();
    }
}
