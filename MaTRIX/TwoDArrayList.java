package MaTRIX;
import java.util.*;
public class TwoDArrayList {
    public static void main(String args[])
    {
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

        arr.add(new ArrayList<>());
        arr.add(new ArrayList<>());

        arr.get(0).add(1);
        arr.get(0).add(2);
        arr.get(0).add(3);
        arr.get(0).add(4);

        arr.get(1).add(10);
        arr.get(1).add(20);
        arr.get(1).add(30);
        arr.get(1).add(40);

        System.out.println(arr);

        for(ArrayList<Integer> list:arr)
        {
            for(int ele:list)
            {
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}
