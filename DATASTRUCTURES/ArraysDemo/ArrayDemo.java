class ArrayDemo{
public static void main(String[]args){
	int[][] twoDim={{1,2},{2,3},{3,4}};
	
	for(int [] num:twoDim){
		for(int value:num){
			System.out.print(value+" ");
		}
		System.out.println();
	}
	}
}