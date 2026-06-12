import java.util.Scanner;

public class Binary {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        
        for (int i = 0; i < Math.pow(2, n); i++) {
            int t = n;
            int temp=i;
            while (t > 0) {
                int last = temp % 2;
                arr[t - 1] = last;
                temp /= 2;
                t--;
            }

            for(int num:arr){
                System.out.print(num);
            }
            System.out.println();
            
        }
    }
}
