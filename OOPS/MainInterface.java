interface Xcelevate {
	void display();
	public String name = "Ram";
}

interface Ycelevate {
	void show();
	static void greet() {
		System.out.println("Welcome to Ycelevate");
	}
}
interface Zcelevate  {
	private void print(){
		System.out.println("Hello from Zcelevate method");
	};
}

class Apprentice implements Xcelevate, Ycelevate, Zcelevate {
	public void display() {
		System.out.println("Hello from Xcelevate");
	}
	public void show() {
		System.out.println("Hello from Ycelevate");
	}
}

public class MainInterface {
	public static void main(String[]args){
		Apprentice a=new Apprentice();
		System.out.println(a.name);
		a.display();
		a.show();
		a.print();
		
	}
}