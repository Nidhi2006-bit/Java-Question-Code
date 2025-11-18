public class Employee {
    int empId;
    double salary;
    static String companyName = "ABC Pvt Ltd";

    Employee(int id, double sal) {
        empId = id;
        salary = sal;
    }

    void display() {
        System.out.println("Company: " + companyName + ", EmpId: " + empId + ", Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(101, 30000);
        Employee e2 = new Employee(102, 40000);

        e1.display();
        e2.display();
    }
}
