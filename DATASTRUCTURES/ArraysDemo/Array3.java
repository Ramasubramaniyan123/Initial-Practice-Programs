import java.util.Scanner;
class Array3{
public static void main(String[]args){
Scanner scan=new Scanner(System.in);
int [][]a=new int[3][3];
for(int i=0;i<a.length;i++){
	for(int j=0;j<a[i].length;j++){
		a[i][j]=scan.nextInt();
	}
}
for(int [] num:a){
		for(int value:num){
			System.out.print(value+" ");
		}
		System.out.println();
}
}
}