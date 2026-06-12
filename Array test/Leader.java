import java.util.Scanner;
public class Leader {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }

        int[] leaders = new int[n];
        int count = 0;

        int maxFromRight = a[n - 1];
        leaders[count++] = maxFromRight;

        for(int i = n - 2; i >= 0; i--) {
            if(a[i] >= maxFromRight) {
                maxFromRight = a[i];
                leaders[count++] = a[i];
            }
        }

        for(int i = count - 1; i >= 0; i--) {
            System.out.println(leaders[i]);
        }
    }
}
