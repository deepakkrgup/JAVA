package MaTRIX;

public class Diagonal {
    public static void main(String args[])
    {
        int [][] matrix = {
            {1,2,3},
            {5,6,7},
            {9,10,11}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;

        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++)
            {
                if(i==j)
                {
                    System.out.print(matrix[i][j]+" ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
