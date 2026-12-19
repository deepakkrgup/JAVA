public class FourthLargestElement {
    public static void main(String args[])
    {
        int [] arr = {1, 18, 12, 9, 4, 7};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        int third = Integer.MIN_VALUE;
        int fourth = Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i] > first)
            {
                fourth = third;
                third = second; 
                second = first;
                first = arr[i];
            }
            else if(arr[i]>second && arr[i] < first)
            {
                fourth = third;
                third = second;
                second = arr[i];
            }
            else if(arr[i] > third && arr[i] < second)
            {
                fourth = third;
                third = arr[i];
            }
            else if(arr[i] > fourth && arr[i] < third)
            {
                fourth = arr[i];
            }
        }

        System.out.println("4th Largest Element : "+fourth);
    }
}
