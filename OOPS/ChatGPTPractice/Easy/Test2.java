package Easy;

class Parent {
    static int i6;

    void method1() {
        System.out.println("Method 1 in parent");
    }
    void method2() {
        System.out.println("Method 2 in parent");
    }   
    void method5() {
        System.out.println("Method 3 in parent");
    }
}

class Child extends Parent {
    static int i6;
    void method3() {
        System.out.println("Method 3 in child");
    }
    void method4() {
        System.out.println("Method 4 in child");
    }
    void method5() {
        System.out.println("Method 5 in child");
    }
}

public class Test2 {
    public static void main(String[] args) {
        Parent p = new Child();
        p.method5();

    }

    
}
