class KadaiChicken{
	String type;
	int chicken;
	String masala;
	String taste;
	
}
public class KadaiClass{
public static void main(String[]args){
	KadaiChicken kc1=new KadaiChicken();
	kc1.type="small";
	kc1.chicken=500;
	kc1.masala="Aachi";
	kc1.taste="Spicy";
	KadaiChicken kc2=new KadaiChicken();
	kc2.type="Medium";
	kc2.chicken=1000;
	kc2.masala="Shakthi";
	kc2.taste="Less spicy";
	KadaiChicken kc3=new KadaiChicken();
	kc1.type="Large";
	kc1.chicken=1500;
	kc1.masala="Maharaja";
	kc1.taste="Spicy";
	System.out.println(kc1.type);
	System.out.println(kc2.chicken);
	System.out.println(kc3.masala);
}}
