public class Employee1 {
    String name;
    double salary;
    static String organization = "Infosys";

    void compareSalaries() {
        String n1 = "Amit"; double s1 = 50000;
        String n2 = "Rohit"; double s2 = 60000;

        if (s1 > s2) {
            System.out.println(n1 + " has higher salary in " + organization);
        } else if (s2 > s1) {
            System.out.println(n2 + " has higher salary in " + organization);
        } else {
            System.out.println("Both have equal salary in " + organization);
        }
    }
    public static void main(String[] args) {
        Employee1 e = new Employee1();  // 👈 yahan Employee1 hona chahiye
        e.compareSalaries();
    }
}
