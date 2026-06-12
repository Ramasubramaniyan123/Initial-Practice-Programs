import java.util.Scanner;
public class WageCalculator{
public static void main(String[]args){
Scanner scan=new Scanner(System.in);
int a=scan.nextInt();
char b=scan.next().charAt(0);
int c=scan.nextInt();
if(a>=18&&a<30){
	if(b=='F'){
		System.out.println(c*750);
	}
	else{
		System.out.println(c*700);
	}
}
else if(a>=30&&a<=40){
	if(b=='F'){
		System.out.println(c*850);
	}
	else{
		System.out.println(c*800);
	}

}
else{
	System.out.println("0");
}
}
}