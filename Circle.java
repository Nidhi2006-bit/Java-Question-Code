public class Circle {
    double radius;
    static double PI = 3.14;

    Circle(double r) {
        radius = r;
    }

    void calculate() {
        double area = PI * radius * radius;
        double circumference = 2 * PI * radius;
        System.out.println("Circle Area = " + area);
        System.out.println("Circle Circumference = " + circumference);
    }

    public static void main(String[] args) {
        Circle c1 = new Circle(7);
        c1.calculate();
    }
}
