import java.util.Scanner;

class PasswordDoWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final String correctPassword = "Java123";
        String enteredPassword;

        do {
            System.out.print("Enter password: ");
            enteredPassword = scanner.nextLine();
        } while (!enteredPassword.equals(correctPassword));

        System.out.println("Access Granted!");
        scanner.close();
    }
}
