
//Grid
import java.util.Scanner;

public class Grid {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for (int i = 1; i <= n; i++) {
            int num=i;
            for (int j = num; j <= n; j++) {
                System.out.print(j);
            }
            for (int k = 1; k < i; k++) {
                System.out.print(k);
            }
            System.out.println();
        }

    }

}
