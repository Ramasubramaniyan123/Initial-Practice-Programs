
import java.util.Scanner;
public class PenaultyCalculator{
public static void main(String[]args){
Scanner scan=new Scanner(System.in);
int a=scan.nextInt();
int d=scan.nextInt();
if(d==0){
	System.out.println(a);
}else if(d>=1&&d<=5){
	
	System.out.println(a+100);
}else if(d>=6&&d<=9){
	float i=a*0.02f;
	int tot=(int)i;
	System.out.println(tot+a+500);
}
else{
	float i=a*0.15f;
	int tot=(int)i;
	System.out.println(tot+1000+a);
}
}
}