public class PracticeApprentice {
    public static void main(String[] args) {
        Apprentice a1 = new Apprentice("Xcelevate", "Ramasubramaniyan");
        a1.display();
    }
}

class Apprentice {
    final String org;
    String name;

    Apprentice(String orgName, String name) {
        this.name = name;
        org = orgName;
    }

    void display() {
        System.out.println("Organization:" + org);
        System.out.println("Name: " + name);
    }

}