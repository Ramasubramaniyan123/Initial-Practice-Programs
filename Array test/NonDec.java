import java.util.Scanner;
public class NonDec{
public static void main(String[]args){
	Scanner scan=new Scanner(System.in);
	int n=scan.nextInt();
	int a[]=new int[n];
	int org[]=new int[n];
	for(int i=0;i<n;i++){
		a[i]=scan.nextInt();
	}
	for(int i=0;i<n;i++){
		org[i]=a[i];
	}
	for(int i=0;i<n;i++){
	   for(int j=i+1;j<n;j++){
		if(a[i]>a[j]){
			int temp=a[j];
			a[j]=a[i];
			a[i]=temp;
			}
			
		}
	}
	
	
	for(int i=0;i<n;i++){
		boolean c=false;
	  if(a[i]==org[i]){
		c=true;
		}
		if(c==false){
		System.out.println("No");
		return;
	}
		
	
	}

System.out.println("Yes");

}}

