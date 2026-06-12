class App{
	String org="Default";
	String name;
	int id;
	
	App(){
	System. out.println("I am an apprentice");
	System.out.println("Org is :"+this.org);
	
}}
class XA extends App{
	XA(){
		String org="Xcelevate";
		System.out.println("I am a Xcelevate Apprentice");
		System.out.println("XA org is :"+super.org);
		}
}
public class Apprentice{
	public static void main(String []args){
		App a = new App();
		XA xa=new XA();
		XA xa2=new XA();
		System.out.println(a.org);
		System.out.println(xa.org);
		System.out.println(xa2.org);
	}
}
