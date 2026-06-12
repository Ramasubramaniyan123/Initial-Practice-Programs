class FireCrackers{
	String name;
	int price;
	boolean loud;
	boolean certified;
	boolean lightweight;
	String suit;
	FireCrackers(){
	}
	
}
public class Diwali{
	public static void main(String[]args){
		FireCrackers fc1 = new FireCrackers();
		fc1.name="Bijili";
		fc1.price=50;
		fc1.loud=true;
		fc1.certified=true; 
		fc1.lightweight=true;
		fc1.suit="All ages";
		
		FireCrackers fc2=new FireCrackers();
		fc2.name="Rocket";
		fc2.price=200;
		fc2.loud=true;
		fc2.certified=true;
		fc2.lightweight=true;
		fc2.suit="Kids and Adults";
		
		FireCrackers fc3=new FireCrackers();
		fc3.name="Ground Spinner";
		fc3.price=120;
		fc3.loud=false;
		fc3.certified=true;
		fc3.lightweight=true;
		fc3.suit="All people";
		System. out.println("First cracker name: "+fc1.name+" and Price is: "+fc1.price);
		System. out.println("Second cracker is certified: "+fc2.certified);
		System. out.println("Third cracker is light weright: "+fc3.lightweight);
}
}