import java.util.Scanner;
public class Matsym{
public static void main(String[]args){
	Scanner scan=new Scanner(System.in);
	int n=scan.nextInt();
	int a[][]=new int[n][n];
	for(int i=0;i<n;i++){
		for(int j=0;j<n;j++){
			a[i][j]=scan.nextInt();
		}
	}
	for(int i=0;i<n;i++){
		for(int j=0;j<n;j++){
			if(a[j][i]!=a[i][j]){
				System.out.println("No");
				return;
			}
				
		}
	}
	System.out.println("Yes");
}
}
	