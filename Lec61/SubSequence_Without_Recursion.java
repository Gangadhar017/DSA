package Lec61;
import java.util.*;

public class SubSequence_Without_Recursion {
    public static void main(String[] args){
        String s = "abc";
        SubSequence(s);
    }
    public static void SubSequence(String s){
        int n = s.length();
        for (int i=0; i<(1<<n);i++){
            Pattern(s,i);

        }
    }
    private static void Pattern(String s ,int i ){
        int idx = 0;
        String ans = "";
        while (i>0){
            if((i&1) == 1){
                ans= ans+s.charAt(idx);
            }
            i>>=1;
            idx++;
        }
    }

//     public static void main(String[] args) {
//         // TODO Auto-generated method stub
//         Scanner scn = new Scanner(System.in);
//         String str = scn.nextLine();
        
//         int n = str.length();
//         int total = (int)Math.pow(2, n);
        
//         for(int i=0; i<total; i++)
//         {
//         	StringBuilder sb = new StringBuilder();
//         	int temp = i;
//         	for(int j=n-1; j>=0; j--)
//         	{
//         		int r = temp & 1;
//         		temp = temp >> 1;
        		
//         		if(r==1)
//         		{
//         			sb.append(str.charAt(j));
//         		}
//         	}
//         	System.out.println(sb.reverse().toString());
//         }
        
//     }
 }