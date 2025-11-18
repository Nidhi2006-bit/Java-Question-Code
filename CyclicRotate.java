public class CyclicRotate {
    public static void main(String[] args) {
        int num = 19;   // Binary: 10011
        int bits = 32;  // int size in Java

        int rotated = (num << 2) | (num >>> (bits - 2));

        System.out.println("After Left Rotate by 2: " + rotated);
    }
}
