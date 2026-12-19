package MaTRIX;
import java.util.*;
public class MatrixExample {
    public static void main(String args[])
    {
        // int [][] arr = new int[4][4];

        int [][] matrix = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;

        System.out.println("Numbers of rows : "+rows);
        System.out.println("Numbers of cols : "+cols);

        for(int i=0;i<4;i++)
        {
            for(int j=0;j<4;j++)
            {
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println(matrix[0]); // give garbage value;

        System.out.println(Arrays.toString(matrix[0])); // give first row data;
        System.out.println(Arrays.toString(matrix[1])); // give second row data;
        System.out.println(Arrays.toString(matrix[2])); // give third row data;

        //What is Arrays.toString()?

        // Arrays.toString() is a static method of the Arrays class. 
        // It converts an array into a human-readable String.
    }
}
