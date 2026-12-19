package OPERATORS;

class Bitwise
{
    public static void main(String args[])
    {
        int a = 8;
        int b = 7;

        int c = a | b; // bitwise or operator;
        System.out.println(c);

        int d = a & b; // bitwise and operator;
        System.out.println(d);

        int e = a ^ b; // bitwise xor operator;
        System.out.println(e);

        int f = 4 << 1; // left shift operator;
        System.out.println(f);

        int g = 6 >> 1; // Right shift operator;
        System.out.println(g);

    }
}