package Lec61;

public class Single_Number_III {
    public static void main(String[] args) {
        int[] arr={1,2,1,3,3,2,5};
    }
    public static int [] Single_Number(int[] arr) {
        int xor = 0;
        for(int i = 0 ; i<arr.length;i++){
            xor = xor ^ arr[i];

        }
        int mask = (xor & (-1 * xor));// (xor & (~(xor-1))) also works
        int a = 0;
        for(int i = 0 ; i<arr.length;i++){
            if((arr[i] & mask) != 0){
                a = a ^ arr[i];
            }
        }
        int b = xor ^ a;
        return new int[]{a,b};
        
    }
    
}
