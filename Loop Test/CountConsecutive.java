import java.util.Scanner;
public class CountConsecutive{
public static void main(String[]args){
Scanner scan=new Scanner(System.in);
int n=scan.nextInt();
int count=0,c=0;
for(int i=1;i<n;i++){
	int j=i,sum=0;
	while(j<n){
	sum=sum+j;
	if(sum<=n){
		if(sum==n){
			count++;
			break;
		}
		
	}
	j++;
	}
}
System.out.println(count);
}
}