public class Pen {
    String color, type;
    static String manufacturer = "Reynolds";

    Pen(String c, String t) {
        color = c;
        type = t;
    }

    void display() {
        System.out.println("Color: " + color + ", Type: " + type + ", Manufacturer: " + manufacturer);
    }

    public static void main(String[] args) {
        Pen p1 = new Pen("Blue", "Gel");
        p1.display();
    }
}
