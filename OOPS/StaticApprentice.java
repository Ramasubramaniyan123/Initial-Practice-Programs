// static method and keyword

class Apprentice {
    static String org;
     String name;
     int id;
	Apprentice(String name, int id) {
        this.name = name;
        this.id = id;
    }
    static void display(Apprentice a) {
        System.out.println("Organization: " + org);
        System.out.println("Name: " +a.name);
       System.out.println("ID: " + a.id);
    }
}

class XcelevateApprentice extends Apprentice {
    XcelevateApprentice(String name, int id) {
        super(name, id);
    }

}

public class StaticApprentice {
    public static void main(String[] args) {
        Apprentice.org = "Xcelevate";
        
        XcelevateApprentice xa1 = new XcelevateApprentice("Ramasubramaniyan", 201);
        XcelevateApprentice xa2 = new XcelevateApprentice("Keerthika", 202);
        XcelevateApprentice xa3 = new XcelevateApprentice("Tirupathi", 203);
	XcelevateApprentice xa4 = new XcelevateApprentice("Alsamath", 204);
     	 Apprentice.display(xa1);
        Apprentice.display(xa2);
        Apprentice.display(xa3);
        Apprentice.display(xa4);
    }
}
