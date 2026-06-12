import java.util.Scanner;
public class SumOfDigitRange{
public static void main(String[]args){
	Scanner scan=new Scanner(System.in);
	int n=scan.nextInt();
	int a=scan.nextInt();
	int b=scan.nextInt();
	int sum=0;
	for(int i=a;i<=n;i++){
		int ds=0,temp=i;
		if(i>9){
		while(temp>0){
			ds+=temp%10;
			temp/=10;
		}
		}
		else{
			ds=i;
		}
		if(ds>=a&&ds<=b){
			sum+=i;
		}	
	}
		System.out.println(sum);
	}
}