public class ShiftMultiplyDivide {
    public static void main(String[] args) {
        int num = 8;

        System.out.println("Original: " + num);
        System.out.println("Multiply by 2: " + (num << 1)); // left shift
        System.out.println("Divide by 2: " + (num >> 1));   // right shift
    }
}