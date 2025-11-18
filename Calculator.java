public class Calculator {
    static int operationsCount = 0;

    void add() {
        int a = 10, b = 20;
        int result = a + b;
        operationsCount++;
        System.out.println("Addition: " + result + " | Total Ops: " + operationsCount);
    }

    void subtract() {
        int a = 30, b = 15;
        int result = a - b;
        operationsCount++;
        System.out.println("Subtraction: " + result + " | Total Ops: " + operationsCount);
    }

    void multiply() {
        int a = 6, b = 7;
        int result = a * b;
        operationsCount++;
        System.out.println("Multiplication: " + result + " | Total Ops: " + operationsCount);
    }

    void divide() {
        int a = 40, b = 5;
        int result = a / b;
        operationsCount++;
        System.out.println("Division: " + result + " | Total Ops: " + operationsCount);
    }

    public static void main(String[] args) {
        Calculator c = new Calculator();
        c.add();
        c.subtract();
        c.multiply();
        c.divide();
    }
}