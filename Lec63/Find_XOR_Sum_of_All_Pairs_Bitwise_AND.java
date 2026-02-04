package Lec63;

public class Find_XOR_Sum_of_All_Pairs_Bitwise_AND {
    public static void main(String[] args) {
        int [] nums1={1,2,3}, nums2={6,5};
        int xor1=Bitwise_XOR(nums1);
        int xor2=Bitwise_XOR(nums2);
        System.out.println(xor1 & xor2);
    }
    public static int Bitwise_XOR(int[] arr) {
        int xor = 0;
        for (int val : arr) {
            xor ^= val;
        }
        return xor;
    }
}
