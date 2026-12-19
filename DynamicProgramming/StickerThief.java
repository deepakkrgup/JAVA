package DynamicProgramming;
import java.util.*;
public class StickerThief {
    static int [] dp;
    public static int loot(int i, int [] arr)
    {
        if(i>=arr.length) return 0;
        if(dp[i]!=-1) return dp[i];

        int pick = arr[i] + loot(i+2, arr);
        int skip = loot(i+1, arr);

        int ans = Math.max(pick, skip);

        dp[i] = ans;

        return ans;
    }
    public static void main(String args[])
    {
        int houseMoney[] = {6, 12, 2, 10, 25};

        dp = new int[5];

        Arrays.fill(dp, -1);

        System.out.println(loot(0, houseMoney));
    }
}
