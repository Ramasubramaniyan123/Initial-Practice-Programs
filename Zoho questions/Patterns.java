import java.util.*;

public class Patterns {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int num = 1;
        for (int i = 1;; i++) {
            if (i <= n) {

                int t = num;
                for (int s = n - i; s > 0; s--) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= i; j++) {
                    System.out.print(t + " ");
                    t--;
                }
                num = num + i + 1;

            } else {
                num = num - i;
                break;
            }
            System.out.println();
        }

        for (int i = n; i >= 0; i--) {
            int t = num;
            for (int k = 0; k < n - i; k++) {
                System.out.print(" ");
            }
            for (int j = 0; j < i; j++) {
                System.out.print(t + " ");
                t--;
            }

            num = num - i;
            System.out.println();
        }

    }

}
