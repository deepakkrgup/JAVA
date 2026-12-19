import java.util.*;
public class NumberToBinary {
    public static void toBinary(int n)
    {
        Stack<Integer> st = new Stack<>();

        while(n>=2)
        {
            int rem = n%2;

            st.push(rem);

            n = n/2;
        }

        st.push(n);
        int m = st.size();
        for(int i=0;i<m;i++)
        {
            int x = st.peek();

            System.out.print(x);

            st.pop();
        }
    }
    public static void main (String args[])
    {
        toBinary(8);
    }
}
