// package Lec62;
// import java.util.*;


// public class Preparing_Olympiad {

//     public static void  main (String [] args){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int l = sc.nextInt();
//         int r = sc.nextInt();
//         int x = sc.nextInt();
//         int[] c = new int[n];
//         for(int i = 0 ; i<c.length ; i++){
//             c[i] = sc.nextInt();
//         }
//         public static int Number_Way(int [] c , int l , int r, int x){
//             int c = c.length;
//             for (int i = 3 ; i<(1<<n) ; i++){
//                 if(Fast_Count_SetBit(i)>=2){

//                 }
//             }
//         }
//         public static boolean isitPossible(int [] c , int i , int l , int r , int x){
//             int min = Integer.MAX_VALUE;
//             int max = Integer.MIN_VALUE;
//             int sum = 0 ;
//             int idx = 0 ;
//             while(i>0){
//                 if((i&1) == 1){
//                     sum += c[idx];
//                     min = Math.min(min , c[i]);
//                     max = Math.max(max , c[i]);
//                 }
//                 i>>=1;
//                 idx++;
//             }
//             return (sum >= l && sum <= r && (max - min) >= x);
//         }
//         public static int Fast_count_SetBit(int ){
//             int ans = 0 ;
//             while(n>0){
//                 ans++;
//                 n = n & (n-1);
                
//             }
//             return ans;
//         }

//     }
// } 
package Lec62;
import java.util.*;

public class Preparing_Olympiad {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int l = sc.nextInt();
        int r = sc.nextInt();
        int x = sc.nextInt();

        int[] c = new int[n];
        for(int i = 0; i < n; i++){
            c[i] = sc.nextInt();
        }

        int ans = Number_Way(c, l, r, x);
        System.out.println(ans);
    }

    public static int Number_Way(int[] c, int l, int r, int x){
        int n = c.length;
        int ans = 0;

        for (int mask = 0; mask < (1 << n); mask++){
            if (Fast_Count_SetBit(mask) >= 2) {
                if (isitPossible(c, mask, l, r, x)) {
                    ans++;
                }
            }
        }
        return ans;
    }

    public static boolean isitPossible(int[] c, int mask, int l, int r, int x){
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int sum = 0;
        int idx = 0;

        while(mask > 0){
            if((mask & 1) == 1){
                sum += c[idx];
                min = Math.min(min, c[idx]);
                max = Math.max(max, c[idx]);
            }
            mask >>= 1;
            idx++;
        }

        return (sum >= l && sum <= r && (max - min) >= x);
    }

    public static int Fast_Count_SetBit(int n){
        int ans = 0;
        while(n > 0){
            ans++;
            n = n & (n - 1);
        }
        return ans;
    }
}
// package Lec62;
// import java.util.*;

// public class Preparing_Olympiad {

//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();
//         int l = sc.nextInt();
//         int r = sc.nextInt();
//         int x = sc.nextInt();

//         int[] c = new int[n];
//         for(int i = 0 ; i < c.length ; i++){
//             c[i] = sc.nextInt();
//         }

//         // ❌ Java does not allow methods inside main
//         // public static int Number_Way(int [] c , int l , int r, int x){

//         int ans = Number_Way(c, l, r, x);
//         System.out.println(ans);
//     }

//     // ❌ Method must be outside main
//     public static int Number_Way(int [] c , int l , int r, int x){

//         // ❌ int c = c.length;   // variable name conflict
//         int n = c.length;

//         int ans = 0;

//         // ❌ for (int i = 3 ; i<(1<<n) ; i++){
//         for (int i = 0 ; i < (1 << n) ; i++){

//             // ❌ Fast_Count_SetBit(i) method name mismatch
//             if(Fast_Count_SetBit(i) >= 2){

//                 if(isitPossible(c, i, l, r, x)){
//                     ans++;
//                 }
//             }
//         }
//         return ans;
//     }

//     public static boolean isitPossible(int [] c , int i , int l , int r , int x){
//         int min = Integer.MAX_VALUE;
//         int max = Integer.MIN_VALUE;
//         int sum = 0 ;
//         int idx = 0 ;

//         while(i > 0){
//             if((i & 1) == 1){
//                 sum += c[idx];

//                 // ❌ min = Math.min(min , c[i]);
//                 min = Math.min(min , c[idx]);

//                 // ❌ max = Math.max(max , c[i]);
//                 max = Math.max(max , c[idx]);
//             }
//             i >>= 1;
//             idx++;
//         }

//         return (sum >= l && sum <= r && (max - min) >= x);
//     }

//     // ❌ public static int Fast_count_SetBit(int ){
//     public static int Fast_Count_SetBit(int n){

//         int ans = 0 ;
//         while(n > 0){
//             ans++;
//             n = n & (n - 1);
//         }
//         return ans;
//     }
// }
