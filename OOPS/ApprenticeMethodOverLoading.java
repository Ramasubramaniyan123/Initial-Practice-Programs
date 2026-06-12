//Method overloading

class Apprentice {
	int id;
	String name;
	String email;
	String [] hobbies;
	Apprentice(int id,String name,String email,String[] hobbies){
		this.id=id;
		this.name=name;
		this.email=email;
		this.hobbies=hobbies;
	}
	Apprentice(int id,String name,String email){
		this.id=id;
		this.name=name;
		this.email=email;
		this.hobbies=new String[0];
	}
	void display(){
		System.out.println("ID: "+id);
		System.out.println("Name: "+name);
		System.out.println("Email: "+email);
		System.out.println("Hobbies: ");
		for( String hobby:hobbies){
			System.out.print(hobby +" ");
		} 
		System.out.println();
	}
}
public class ApprenticeMethodOverLoading{
	public static void main(String[]args){
		Apprentice a1=new Apprentice(2521,"Ramasubramaniyan","ramasubramaniyan.2521@xcelevate.org",new String[]{"Cricket","Chess","Coding"});
		Apprentice a2=new Apprentice(2514,"Keerthika","keerthika.2514@xcelevate.org");
		a1.display();
		a2.display();
	}
}
		
	