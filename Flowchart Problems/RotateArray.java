import java.util.Scanner;

public class RotateArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read array of fixed size N = 5 (as per test cases)
        int N = 5;
        int[] arr = new int[N];
        boolean[] visited = new boolean[N];

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        // Read gap value K
        int K = sc.nextInt();

        int count = 0;
        int index = K;

        while (count < N) {
            System.out.println(arr[index]);
            visited[index] = true;
            count++;
            int steps = 0;
            while (steps < K) {
                index = (index + 1) % N;
                if (!visited[index]) {
                    steps++;
                }
            }
        }
    }
}
