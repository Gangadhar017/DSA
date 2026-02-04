package Lec63;

public class Minimize_XOR {
    public static void main(String[] args) {
        int num1= 24;
        int num2= 7;
    }
    // public static int find_x(int num1, int num2) {
    //     int setBits = Integer.bitCount(num2);
    //     int result = 0;

    //     // Set bits from the left
    //     for (int i = 31; i >= 0 && setBits > 0; i--) {
    //         if ((num1 & (1 << i)) != 0) {
    //             result |= (1 << i);
    //             setBits--;
    //         }
    //     }

    //     // If there are still bits to set, set them from the right
    //     for (int i = 0; i < 32 && setBits > 0; i++) {
    //         if ((result & (1 << i)) == 0) {
    //             result |= (1 << i);
    //             setBits--;
    //         }
    //     }

    //     return result;
    // }
    public static int find_x(int num1, int num2) {
    int set_bit = Integer.bitCount(num2);
    int x = 0;

    // First loop: match bits of num1 from MSB to LSB
    for (int i = 30; i >= 0; i--) {
        int mask = (1 << i);

        if ((num1 & mask) != 0) {
            x = x | mask;   // set bit
            set_bit--;

            if (set_bit == 0) {
                return x;
            }
        }
    }

    // Second loop: fill remaining bits from LSB
    for (int i = 0; i <= 30; i++) {
        int mask = (1 << i);

        if ((x & mask) == 0) {
            x = x | mask;   // set bit
            set_bit--;

            if (set_bit == 0) {
                return x;
            }
        }
    }

    return x;
}

}
