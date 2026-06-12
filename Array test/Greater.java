import java.util.Scanner;
public class Greater{
public static void main(String[]args){
	Scanner scan=new Scanner(System.in);
	int n=scan.nextInt();
	int a[]=new int[n];
	int sum=0;
	for(int i=0;i<n;i++){
		a[i]=scan.nextInt();
		sum+=a[i];
	}
	float avg=(float)(sum/n);
	boolean value=false;
	for(int i=0;i<n;i++){
		if(a[i]>avg){
			System.out.println(a[i]);
			value=true;
		}
	}
	if(value==false){
		System.out.println("-1");
	}
	
}
}