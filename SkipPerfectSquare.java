public class SkipPerfectSquare {
    public static void main(String[] args) {
        System.out.println("Numbers from 1 to 50 (excluding perfect squares):");
        for (int i = 1; i <= 50; i++) {
            int sqrt = (int) Math.sqrt(i);
            if (sqrt * sqrt == i) {
                continue; // skip perfect square
            }
            System.out.print(i + " ");
        }
    }
}
