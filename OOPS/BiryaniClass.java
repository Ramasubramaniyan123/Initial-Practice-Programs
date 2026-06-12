//Constructors without arguments

class Biryani{
	String rice;
	int price;
	void cook(){
		System. out.println("Briyani is cooking");
	}
	Biryani(){
		System. out.println("This is an object of the parent class: Biriyani");
	}
	
}
class ChickenBiryani extends Biryani{
	String chickenType;
	boolean hasMasala;
	void cook(){
		System. out.println("Chicken Briyani is cooking");
	}

	ChickenBiryani(){
		super();
		System. out.println("This is an object of the child class: ChickenBiriyani");
}


}
class MuttonBiriyani extends ChickenBiryani{
	boolean isMutton;
	void cook(){
		System. out.println("Mutton Briyani is cooking");
	}
	MuttonBiriyani() {
	super();
	 System. out.println("This is an object of the child class: MuttonBiriyani");
	
}}
public class BiryaniClass{
	public static void main(String[]args){
		MuttonBiriyani mb=new MuttonBiriyani();
		mb.rice="Basmathi";
		mb.price=120;
        	mb.isMutton = true;
		mb.chickenType="Leg piece";
		mb.hasMasala=true;
		System.out.println("\n--- Biriyani Details ---");
       		System. out.println("Rice Type: " + mb.rice);
        	System. out.println("Price: " + mb.price);
        	System. out.println("Chicken Type: " + mb.chickenType);
        	System. out.println("Has Masala: " + mb.hasMasala);
        	System. out.println("Is Mutton: " + mb.isMutton);
		mb.cook();
	
		
	
	}
}