import java.util.Scanner;
public class AbsoluteDifference{
public static void main(String[]args){
Scanner scan=new Scanner(System.in);
int n=scan.nextInt();

long a=scan.nextInt();
long b=scan.nextInt();
long m1,m2;
if(a>b){
	m1=a;
	m2=b;
}
else{
	m1=b;
	m2=a;
}
for(int i=2;i<n;i++){
	long c=scan.nextInt();
	if(c>m1&&c>m2){
		m1=c;
	}
	if(c<m1&&c<m2)
		m2=c;
	
}
System.out.println(m1-m2);
}
}
