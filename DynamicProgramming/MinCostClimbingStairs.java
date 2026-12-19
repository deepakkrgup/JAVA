package DynamicProgramming;
import java.util.*;
public class MinCostClimbingStairs {
    static int [] dp;

    public static result(int i, int [] arr)
    {
        if(i>=arr.length) return 0;

        if(dp[i]!=-1) return dp[i];

        int ans = arr[i] + Math.min(result(i+1, arr), result(i+2, arr));
        int ans = Math.min()
    }
    public static void main(String args[])
    {
        int [] arr = {10, 15, 20};

        dp = new int[3];

        Arrays.fill(dp, -1);

        System.out.println(Math.min(result(0, arr), result(1, arr)));
    }
}
