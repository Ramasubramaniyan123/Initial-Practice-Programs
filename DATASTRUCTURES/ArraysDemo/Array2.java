import java.util.Scanner;
class Array2{
public static void main(String[]args){
Scanner scan=new Scanner(System.in);
int [][]a=new int[3][];
a[0]=new int[2];
a[1]=new int[3];
a[2]=new int[]{18,25};
for(int i=0;i<3-1;i++){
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