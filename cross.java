// public class cross {
//     public static void main(String args[])
//     {
//         // int n = 5;
//         // for(int i=1;i<=n;i++)
//         // {
//         //     for(int j=1;j<=n;j++)
//         //     {
//         //         if(i==j || j==n+1-i)
//         //         {
//         //             System.out.print("*");
//         //         }
//         //         else
//         //         {
//         //             System.out.print(" ");
//         //         }
//         //     }
//         //     System.out.println();
//         // }

//         int n = 8;
//         int mid = n/2;
//         for(int i=0;i<n;i++)
//         {
//             for(int j=0;j<n;j++)
//             {
//                 if(i==0 || j==0 || i==n-1 || j==n-1)
//                 {
//                     System.out.print("*");
//                 }
//                 else if(i==mid || j==mid)
//                 {
//                     System.out.print("*");
//                 }
                
//                 else
//                 {
//                     System.out.print(" ");
//                 }
//                 // else
//                 // {
//                 //     System.out.print("*");
//                 // }
//             }
//             System.out.println();
//         }
//     }
// }

// class cross {
//     public static void main(String[] args) {
//         // System.out.println("Try programiz.pro");
//         int n = 7;
//         for(int i =1;i<=n;i++)
//         {
//             int m = i;
//             for(int j=i;j<=n-1;j++)
//             {
//                 System.out.print(" ");
//             }
//             while(m>0)
//             {
//                 System.out.print("* ");
//                 m--;
//             }
//             System.out.println();
//         }
//     }
// }