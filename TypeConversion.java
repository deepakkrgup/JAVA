public class TypeConversion {
    public static void main(String args[])
    {
        byte b = 127;
        int a = 256;
        a = b;
        // b = a;  it gives error because a is int which store 4byte but byte take only 1 byte;
        //error: possible lossy conversion from int to byte
        System.out.println(a);

        // implicit type conversion 
        // Implicit conversion is automatic type conversion done by the compiler
        // when converting a smaller data type to a larger data type. 

        byte b1 = 12;
        int a1 = b1;
        System.out.println(a1);
        // order of implicit conversion :- byte → short → int → long → float → double


        // explicit type conversion

        //Explicit conversion is type conversion done manually by the programmer
        //using type casting, usually from a larger data type to a smaller one.
        // data loss possible
        // also called narrowing conversion

        int x = 257;
        byte y = (byte)x;

        System.out.println(y);

        double d = 10.76;
        int i = (int)d;
        System.out.println(i);
    }
}
