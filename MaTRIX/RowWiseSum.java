package MaTRIX;
import java.util.*;
public class RowWiseSum {
    public static void main(String args[])
    {
        int [][] matrix = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;

        for(int i=0;i<rows;i++)
        {
            int sum = 0;
            for(int j=0;j<cols;j++)
            {
                sum += matrix[i][j];
            }
            System.out.println("Row "+i+" : "+sum);
        }
    }
}
