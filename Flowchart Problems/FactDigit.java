import java.util.Scanner;

public class FactDigit {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        long org = n;
        long sum = 0;

        if (n == 0) {
            sum = 1; 
        } else {
            while (n > 0) {
                int digit = n % 10;
                long factorial = 1;
                for (int i = 2; i <= digit; i++) {
                    factorial *= i;
                }
                sum += factorial;
                n /= 10;
            }
        }

        System.out.println(sum == org ? "YES" : "NO");
    }
}