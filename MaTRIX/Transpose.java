import java.util.*;
public class Transpose {
    public static void main(String args[])
    {
        int [][] matrix = {{4,5,6,7}, {1,2,3,4}, {7,8,9,5}, {11,12,13,14}};

        // 4, 5, 6, 7
        // 1, 2, 3, 4
        // 7, 8, 9, 5
        // 11, 12, 13, 14

        int rows = matrix.length;
        int cols = matrix[0].length;

        for(int i=0;i<rows;i++)
        {
            for(int j=i+1;j<cols;j++)
            {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }

        // output 
        // 4, 1, 7, 11
        // 5, 2, 8, 12
        // 6, 3, 9, 13
        // 7, 4, 5, 14
    }
}
