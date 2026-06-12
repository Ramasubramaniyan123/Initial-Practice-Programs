import java.util.Scanner;
public class Avoid{
	public static void main(String args[]){
	Scanner scan=new Scanner(System.in);
	int n=scan.nextInt();
	int d=scan.nextInt();
	int num=1;
	while(n>0){
		boolean isavoid=true;

		int temp=num;
		while(temp>0){
			int last=temp%10;
			if(last==d){
			isavoid=false;
			    break;
			}
			temp/=10;
		}
		if(isavoid){
			System.out.print(num+" ");
			n--;
		}
		
		num++;
	}
		
	}				
}