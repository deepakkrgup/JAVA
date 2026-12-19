package Collections;
import java.util.*;
public class StackOpr {
    public static void main(String args[])
    {
        Stack<Integer> st = new Stack<>();

        System.out.println("Stack is Empty : "+st.isEmpty());

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);

        System.out.println(st);

        System.out.println("Stack is Empty : "+st.isEmpty());

        int x = st.peek();

        System.out.println("Top element deleted from stack : "+x);
        st.pop();
        System.out.println(st);

        System.out.println(st.search(10)); // it count from top and return an integer

        System.out.println(st.size());  // return number of element

        System.out.println(st.get(0));  // get element using index

        System.out.println(st);
        st.set(1, 40); // chnage element;

        System.out.println(st);

        st.remove(1); // remove element using index;

        System.out.println(st);
    }
}
