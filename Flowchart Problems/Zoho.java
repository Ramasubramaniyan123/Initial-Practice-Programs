import java.util.*;
public class Zoho{
	public static void main(String[]args){
	Scanner r=new Scanner(System.in);
	int n=r.nextInt();
	int a[][]=new int[n][n];
	for(int i=0;i<n;i++){
	for(int j=0;j<n;j++){
		a[i][j]=r.nextInt();
	}
	}
	int sum=0;
	for(int i=0;i<n;i++){
	for(int j=0;j<n;j++){
		if(i==j){
			sum+=a[i][j];
		}
	}
	}
	System.out.println(sum);
	}
}