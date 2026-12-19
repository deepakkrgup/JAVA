import java.util.*;
public class PascaleTraingle {
    public static void main(String args[])
    {
        int n = 5;

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for(int i=1;i<=n;i++)
        {
            ans.add(new ArrayList<>());
            for(int j=1;j<=i;j++)
            {
                if(j==1 || j==i)
                {
                    ans.get(i-1).add(1);
                }
                else
                {
                    int sum = ans.get(i-2).get(j-2) + ans.get(i-2).get(j-1);
                    ans.get(i-1).add(sum);
                }
            }
        }

        System.out.println(ans);
    }
}
