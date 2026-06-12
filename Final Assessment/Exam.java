import java.util.Scanner;
public class Exam{
public static void main(String[]args){
Scanner scan=new Scanner (System.in);
	int t=scan.nextInt();
	int p=scan.nextInt();
	int g=scan.nextInt();
	if(t>=35&&p>=20){
		System.out.println("Pass");}
	else if(g==1&&t>=33&&p>=18){
		System.out.println("Pass with Grace");
	}
	else{
		System.out.println("Fail");
	}
}
}