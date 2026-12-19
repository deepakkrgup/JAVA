import java.util.*;
class SnakePattern
{
    public static void main(String args[])
    {
        int [][] matrix = {{3,2,1,4}, {4,5,1,2}, {6,5,4,7},{9,10,8,1}};

        int rows = matrix.length;
        int cols = matrix[0].length;

        for(int i=0;i<rows;i++)
        {
            if(i%2==0)
            {
                for(int j=0;j<cols;j++)
                {
                    System.out.print(matrix[i][j]+" ");
                }
            }
            else
            {
                for(int j=cols-1;j>=0;j--)
                {
                    System.out.print(matrix[i][j]+" ");
                }
            }
            System.out.println();
        }

    }
}