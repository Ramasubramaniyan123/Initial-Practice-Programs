import java.util.Scanner;
public class Toe{
	public static void main(String[]args){
	Scanner scan=new Scanner(System.in);
	int n=scan.nextInt();
	int a[][]=new int[n][n];
	for(int i=0;i<n;i++){
	for(int j=0;j<n;j++){
	a[i][j]=scan.nextInt();
	}
	}	
	boolean istoe=true;
	for(int i=0;i<n-1;i++){
		for(int j=0;j<n-1;j++){
			if(a[i][j]!=a[i+1][j+1]){
			istoe=false;
			break;
			}
			
	}
			if(!istoe){
			break;
			}
	}
	
	
	
	
	System.out.println(istoe?"Yes":"No");
}
}
			
	
		
	
	
	