package OPERATORS;

public class BitManipulation {
    public static void main(String args[])
    {
        /*Bit manipulation means directly working with the individual bits
        of a number using special operators.*/

        /*Bit manipulation ka matlab hai number ke individual 0 aur 1 bits ke
        saath directly operations karna.*/
        
        // Get Bit :- Get a partcular bit 

        int a = 8; // binary form of 8 = 1000;

        //Q. I want the 2 pos of bit
        // logic is (a & (1 << i)) where i is pos;

        int getbit = a & (1 << 3);

        // getbit gives non-zero value means bit is 1 otherwise 0;

        if(getbit != 0)
        {
            System.out.println("Bit is : 1");
        }
        else
        {
            System.out.println("Bit is : 0");
        }

        // Set Bit :- Set means changing a bit from 0 to 1.
        // logic :- n | (1 << i); where i is pos.
        int b = 8; // binary form of 8 = 1000;

        //Q. I want to set 2nd bit of 8 like 1100;

        int bitMask = 1 << 2;

        // Bit Mask :- A bit mask is a number whose bits are used to select or manipulate particular bits.

        int newNum = b | bitMask;

        System.out.println(newNum);

        // Clear Bit :- Clear means changing a bit from 1 to 0.
        // logic :- n = n & ~(1 << i); where i is position.

        int c = 5;
        int newNum2 = c & ~(1 << 2);

        System.out.println(newNum2);
    }
}
