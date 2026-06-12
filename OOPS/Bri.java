class Biriyani{
	String rice;
	int price;
	void cook_briyani(){
		System. out.println("Briyani is cooking");
	}
	Biriyani(){
		System. out.println("This is an object of the parent class: Biriyani");
	}
	
}
class ChickenBiriyani extends Biriyani{
	String chickentype;
	boolean hasMasala;
	void cook_briyani(){
		System. out.println("Chicken Briyani is cooking");
	}

	ChickenBiriyani(){
		super();
		System. out.println("This is an object of the child class: ChickenBiriyani");
}


}
class MuttonBiriyani extends ChickenBiriyani{
	boolean ismutton;
	void cook_briyani(){
		System. out.println("Mutton Briyani is cooking");
	}
	MuttonBiriyani() {
	super();
	 System. out.println("This is an object of the child class: MuttonBiriyani");
	
}}
public class Bri{
	public static void main(String[]args){
		MuttonBiriyani mb=new MuttonBiriyani();
		mb.rice="Basmathi";
		mb.price=120;
        	mb.ismutton = true;
		mb.chickentype="Leg piece";
		mb.hasMasala=true;
		System.out.println("\n--- Biriyani Details ---");
       		System. out.println("Rice Type: " + mb.rice);
        	System. out.println("Price: " + mb.price);
        	System. out.println("Chicken Type: " + mb.chickentype);
        	System. out.println("Has Masala: " + mb.hasMasala);
        	System. out.println("Is Mutton: " + mb.ismutton);
		mb.cook_briyani();
	
		
	
	}
}