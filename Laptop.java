public class Laptop {
    String brand;
    int ram;
    static String os = "Windows";

    Laptop(String b, int r) {
        brand = b;
        ram = r;
    }

    void display() {
        System.out.println("Brand: " + brand + ", RAM: " + ram + "GB, OS: " + os);
    }

    public static void main(String[] args) {
        Laptop l1 = new Laptop("Dell", 16);
        l1.display();
    }
}
