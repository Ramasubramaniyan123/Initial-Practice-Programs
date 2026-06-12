import java.util.Scanner;

interface Xcelevate {
    static void display() {
        System.out.println("Hello from Xcelevate");
    };
}

interface Ycelevate extends Xcelevate {
    Scanner scanner = new Scanner(System.in);

    default void show() {
        Xcelevate.display();
        System.out.println("Hello from Ycelevate");
    };

    default int addNumber() {
        return add();
    }

    private int add() {
        System.out.print("Enter first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter second number: ");
        int b = scanner.nextInt();
        return a + b;
    };
}

public class Calculator implements Ycelevate {
    public static void main(String[] args) {
        Calculator y = new Calculator();
        y.show();
        System.out.println("Sum: " + y.addNumber());
    }
}
