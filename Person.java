public class Person {
    String name;
    int age;
    static String country = "India";

    void checkVotingEligibility() {
        String n = "Ravi";
        int a = 17;
        name = n; age = a;

        if (age >= 18)
            System.out.println(name + " from " + country + " is Eligible to vote.");
        else
            System.out.println(name + " from " + country + " is NOT Eligible to vote.");
    }

    public static void main(String[] args) {
        Person p = new Person();
        p.checkVotingEligibility();
    }
}
