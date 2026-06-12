import java.util.Scanner;
public class NegativeToZero{
public static void main(String[]args){
	Scanner scan=new Scanner(System.in);
	int n=scan.nextInt();
	int a[]=new int[n];
	for(int i=0;i<n;i++){
		a[i]=scan.nextInt();
	}
	for(int i=0;i<n;i++){
		if(a[i]<0){
			a[i]=0;
		}
	}
	for(int i:a){
		System.out.print(i+" ");
	}
	}
}
	
