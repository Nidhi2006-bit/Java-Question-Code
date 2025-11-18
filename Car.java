public class Car {
    String brand;
    double mileage;
    static int wheels = 4;

    Car(String b, double m) {
        brand = b;
        mileage = m;
    }

    void display() {
        System.out.println("Brand: " + brand + ", Mileage: " + mileage + ", Wheels: " + wheels);
    }

    public static void main(String[] args) {
        Car c1 = new Car("Maruti", 18.5);
        c1.display();
    }
}

