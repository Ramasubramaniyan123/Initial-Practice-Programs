class HumanBody{
	String name;
	HumanBody(String name){
		this.name=name;
	}
	class Eye{
		String colour;
		Eye(String colour){
			this.colour=colour;
		}
		void detailEye(){
		System.out.println(name +"'s eye colour is "+colour);
		}
	}
	
}
public class Human{
	public static void main(String[]args){
		HumanBody h=new HumanBody("Ramasubramaniyan");
		HumanBody.Eye e=h.new Eye("Black");
		e.detailEye();
	}

}