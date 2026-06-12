import java.util.Scanner;
public class TriangleType{
public static void main(String[]args){
Scanner scan=new Scanner(System.in);
int a=scan.nextInt();
int b=scan.nextInt();
int c=scan.nextInt();
if(a+b>c){
	if(b+c>a){
		if(a+c>b){
			if(a==b&&a==c&&b==c){
				System.out.println("Equilateral");
			}else if(a!=b&&a!=c&&b!=c){
				System.out.println("Scalene");
			}else{
				System.out.println("Isosceles");
			}
		}
		else{
			System.out.println("Invalid");
		}
	}
	else{
		System.out.println("Invalid");
	}}
else{
		System.out.println("Invalid");
	}
}
}
		


