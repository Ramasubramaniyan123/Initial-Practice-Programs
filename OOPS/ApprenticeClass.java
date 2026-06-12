// Constructors with arguments 

class Apprentice {
    String org;
    String name;
    int id;

    Apprentice(String org, String name, int id) {
        this.org = org;
        this.name = name;
        this.id = id;
    }

    void displayOrgDetails() {
        System.out.println("Organization: " + this.org);
        System.out.println("Name: " + this.name);
        System.out.println("ID: " + this.id);
    }
}

class XcelevateApprentice extends Apprentice {
    XcelevateApprentice(String org, String name, int id) {
        super(org, name, id);
    }

    void displayXcelevateApprenticeDetails() {
        System.out.println("Organization: " + super.org);
        System.out.println("Name: " + this.name);
        System.out.println("ID: " + this.id);
    }
}

public class ApprenticeClass {
    public static void main(String[] args) {
        Apprentice a = new Apprentice("DefaultOrg", "Suresh", 101);
        XcelevateApprentice xa1 = new XcelevateApprentice("Xcelevate", "Ramasubramaniyan", 201);
        XcelevateApprentice xa2 = new XcelevateApprentice("Xcelevate", "Keerthika", 202);
	XcelevateApprentice xa3 = new XcelevateApprentice("Xcelevate", "Tirupathi", 203);
	System.out.println("=== Apprentice Details ===");
        a.displayOrgDetails();
	System.out.println("\nXcelevate Apprentice 1 Details");
        xa1.displayXcelevateApprenticeDetails();
	System.out.println("\nXcelevate Apprentice 2 Details");
        xa2.displayXcelevateApprenticeDetails();
	System.out.println("\nXcelevate Apprentice 3 Details");
	xa3.displayXcelevateApprenticeDetails();
    }
}
