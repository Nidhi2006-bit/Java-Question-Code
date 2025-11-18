class CountSetBits {
    public static void main(String[] args) {
        int num = 29;   // Binary: 11101
        int count = 0;

        while (num > 0) {
            count += (num & 1); // last bit check karo
            num >>= 1;          // right shift
        }

        System.out.println("Number of set bits: " + count);
    }
}
