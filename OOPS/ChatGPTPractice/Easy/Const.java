package Easy;

class Parent {
    Parent() {
        System.out.println("Parent Constructor called ");
    }
}

class Child extends Parent {
    Child() {
        System.out.println("Child Constructor called");
    }
}

class Const {
    public static void main(String[] args) {
        Child c = new Child();
    }
}
