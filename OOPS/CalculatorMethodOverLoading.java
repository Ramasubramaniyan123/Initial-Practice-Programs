//Method overloading
class Calculator {
    int add(int a, int b) {
        return a + b;
    }
    double add(double a, double b) {
        return a + b;
    }
    double add(int a, double b) {
        return a + b;
    }
    double add(double a, int b) {
	return a+b;
    }
}

public class CalculatorMethodOverLoading {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println("Add 2 integers: " + c.add(5, 10));
        System.out.println("Add 2 doubles: " + c.add(5.5, 10.5));
        System.out.println("Add int and double: " + c.add(5, 10.5));
	System.out.println("Add double and int: " + c.add(10.5 ,5));
    }
}
