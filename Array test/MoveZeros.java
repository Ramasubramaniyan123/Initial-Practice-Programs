import java.util.Scanner;
public class MoveZeros {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] a = new int[n];
        for(int m = 0; m < n; m++) {
            a[m] = scan.nextInt();
        }

        int index = 0;
        for(int i = 0; i < n; i++) {
            if(a[i] != 0) {
                a[index++] = a[i];
            }
        }
        while(index < n) {
            a[index++] = 0;
        }

        for(int z = 0; z < n; z++) {
            System.out.println(a[z]);
        }
    }
}
