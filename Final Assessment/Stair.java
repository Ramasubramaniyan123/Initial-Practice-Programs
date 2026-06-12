import java.util.Scanner;
public class Stair{
	public static void main(String[]args){
	Scanner scan=new Scanner(System.in);
	int n=scan.nextInt();
	int num=1;
	for(int i=1;i<=n;i++){
	System.out.print(num+" " );
	num=num+i+1;
	}
	}
	}	