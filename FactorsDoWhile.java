import java.util.Scanner;

class FactorsDoWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int divisor = 1;
        System.out.println("Factors of " + number + ":");

        do {
            if (number % divisor == 0) {
                System.out.print(divisor + " ");
            }
            divisor++;
        } while (divisor <= number);

        scanner.close();
    }
}
