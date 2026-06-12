import java.util.Scanner;

public class NumberDiamond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for (int i = N; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            int spaces = (N - i) * 2 - 1;

            for (int j = 0; j <= spaces; j++) {
                System.out.print(" ");
            }

            for (int j = i-1; j >= 1; j--) {

                System.out.print(j);
            }
            System.out.println();
        }

        for (int i = 2; i <= N; i++) {
           for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            int spaces = (N - i) * 2 - 1;

            for (int j = 0; j <= spaces; j++) {
                System.out.print(" ");
            }

            for (int j = i; j >= 1; j--) {

                System.out.print(j);
            }
            System.out.println();
        }
    }
}
