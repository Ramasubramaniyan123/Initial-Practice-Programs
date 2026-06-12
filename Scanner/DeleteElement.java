// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class DeleteElement {
    public static void main(String[] args) {
     Scanner scan = new Scanner(System.in);
    int n = scan.nextInt();
    int[] a = new int[n]; 
    int m = scan.nextInt();

    for (int i = 0; i < n; i++) {
        a[i] = scan.nextInt();
    }

    for (int i = 0; i < n; i++) {
        System.out.println(a[i]);
    }

       
    }
}