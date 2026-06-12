package Easy;

class Parent{
    static int i6;
}
class Child extends Parent{

}
public class Test {
    public static void main(String[] args) {
        Parent p=new Parent();
        Child c=new Child();
        p.i6=10;
        c.i6=30;
        System.out.println(p.i6);
        System.out.println(c.i6);
    }

}
