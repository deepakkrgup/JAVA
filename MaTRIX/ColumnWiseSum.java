package MaTRIX;
import java.util.*;
public class ColumnWiseSum {
    public static void main(String rags[])
    {
        int [][] matrix = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;

        for(int i=0;i<cols;i++)
        {
            int sum = 0;
            for(int j=0;j<rows;j++)
            {
                sum += matrix[j][i];
            }
            System.out.println("Column "+i+" : "+sum);
        }
    }
}
