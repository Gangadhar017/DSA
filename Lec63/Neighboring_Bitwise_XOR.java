package Lec63;


public class Neighboring_Bitwise_XOR {
    public static void main (String[] args ){
            
    }
    public boolean doesValidArrayExist(int[] derived) {
        int xor = 0;
        for (int x : derived) {
            xor ^= x;
        }
        return xor == 0;
    }

}
