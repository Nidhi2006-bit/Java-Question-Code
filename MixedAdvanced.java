import java.util.Scanner;

class MixedAdvanced {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // 1. Check if power of 4 using shift operators
        boolean isPowerOf4 = (number > 0) && ((number & (number - 1)) == 0) && ((number & 0xAAAAAAAA) == 0);
        System.out.println(number + " is a power of 4: " + isPowerOf4);

        // 2. Toggle 3rd bit (0-based index)
        int toggled = number ^ (1 << 2);
        System.out.println("After toggling 3rd bit: " + toggled);

        // 3. & 4. Multiplication table with continue & break
        System.out.println("Multiplication Table of " + number + ":");
        for (int i = 1; i <= 20; i++) {
            int product = number * i;
            if (product % 5 == 0) {
                continue; // skip multiples of 5
            }
            if (product == 48) {
                break; // stop at multiple of 48
            }
            System.out.println(number + " x " + i + " = " + product);
        }

        scanner.close();
    }
}
