package Collections;
import java.util.HashMap;
public class MyHashMap {
    public static void main(String args[])
    {
        HashMap<String, String> myhashmap = new HashMap<>();

        myhashmap.put("Bihar", "Patna");
        myhashmap.put("Assam", "Dispur");
        myhashmap.put("Goa", "Panji");

        System.out.println("Size of myhashmap : "+myhashmap.size());
        System.out.println(myhashmap);

        System.out.println(myhashmap.get("Assam"));

        // Use the keySet() method if you only want the keys
        System.out.println("Only keys of myhashmap: ");
        for(String i:myhashmap.keySet())
        {
            System.out.println(i);
        }

        // use the values() method if you only want the values
        System.out.println("Only values of myhashmap: ");
        for(String i:myhashmap.values())
        {
            System.out.println(i);
        }


        // frequency count using HASHMAP;

        String str = "Programming";

        HashMap<Character, Integer> freq = new HashMap<>();

        int n = str.length();

        for(int i=0;i<n;i++)
        {
            freq.put(str.charAt(i), freq.getOrDefault(str.charAt(i), 0)+ 1);
        }

        System.out.println(freq);
    }
}
