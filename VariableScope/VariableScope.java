public class VariableScope
{
	static int x=0;
	static int y=1;//static variable
	public static void main(String[]args)
	{
	int y=12;//local variable
	System.out.println(y);

	System.out.println(x);
	System.out.println(charVar());
	}
	public static int charVar()
	{
	return y;
	}
}