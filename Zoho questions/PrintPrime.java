import java.util.Scanner;

public class PrintPrime {
   public static void main(String[] args) {
      Scanner rr = new Scanner(System.in);
      int n = rr.nextInt();
      int a[] = new int[n];
      for (int i = 0; i < n; i++) {
         a[i] = rr.nextInt();
      }
      for (int i = 0; i < n; i++) {
         int count = 0;
         for (int j = 1; j <= a[i]; j++) {
            if (a[i] % j == 0) {
               count++;

            }
            if (count > 2) {
               break;
            }
         }
         if (count == 2) {
            System.out.println(a[i]);
         }
      }
   }
}
