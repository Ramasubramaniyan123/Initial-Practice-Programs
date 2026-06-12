import java.util.Scanner;
public class CheckBoard{
public static void main(String[]args){
Scanner scan=new Scanner(System.in);
int n=scan.nextInt();
if(1<=n&&n<=10){
for(int i=1;i<=n;i++){
for(int j=1;j<=n;j++){
	int t=i+j;
	if(t%2==0){
		System.out.print("X");
	}else{
		System.out.print("O");
	}
	}
System.out.println();
}
}
}
}