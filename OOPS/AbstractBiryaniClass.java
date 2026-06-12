

interface Biryani{
		
}
class ChickenBiryani implements Biryani{
	String chickenType;
	boolean hasMasala;
	void cook(){
		System. out.println("Chicken Biryani is cooking with " + chickenType + " and spices.");
	}

	ChickenBiryani(){
		System. out.println("This is an object of the child class: ChickenBiryani");
}


}
class MuttonBiriyani implements Biryani{
	boolean isMutton;
	void cook(){
		System. out.println("Mutton Briyani is cooking");
	}
	MuttonBiriyani() {
	 System. out.println("This is an object of the child class: MuttonBiriyani");
	
}}
public class AbstractBiryaniClass{
	public static void main(String[]args){
		ChickenBiryani cb = new ChickenBiryani();
		cb.rice="Basmathi";
		cb.price=150;
		cb.chickenType="Leg piece";
		cb.hasMasala=true;
		System.out.println("\n--- Chicken Biriyani Details ---");
       		System. out.println("Rice Type: " + cb.rice);
        	System. out.println("Price: " + cb.price);
        	System. out.println("Chicken Type: " + cb.chickenType);
        	System. out.println("Has Masala: " + cb.hasMasala);
		cb.cook();

		MuttonBiriyani mb = new MuttonBiriyani();
		mb.rice="SellaBasmathi";
		mb.price=200;
		mb.isMutton=true;
		System.out.println("\n--- Mutton Biriyani Details ---");
       		System. out.println("Rice Type: " + mb.rice);
        	System. out.println("Price: " + mb.price);
        	System. out.println("Has Masala: " + mb.isMutton);
		mb.cook();

	
		
	
	}
}