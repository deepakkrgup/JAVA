package ExceptionHandling;
import java.util.*;

public class Demo
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        try
        {
            int result = a/b;
            System.out.println(result);
        }
        catch(ArithmeticException e)
        {
            System.out.println("Division by zero not allowed");
        }
    }
}