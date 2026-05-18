import java.util.Scanner;
public class matrixadd
{
        public static void main(String[] args)
        {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the number of rows and columns for first matrix: ");
            int r = sc.nextInt();
            int c = sc.nextInt();
            int[][] arr1 = new int[r][c];
            System.out.println("Enter the first matrix elements: ");
            for(int i = 0; i < r; i++)
            {
                for(int j =0; j< c; j++)
                {
                    arr1[i][j]=sc.nextInt();
                }
            }
            System.out.println("Enter the number of rows and columns for second matrix: ");
            int r1 = sc.nextInt();
            int c1 = sc.nextInt();
            int [][] arr2 = new int[r1][c1];
            System.out.println("Enter the second matrix elements: ");
            for(int i = 0; i < r1; i++)
            {
                for(int j =0; j< c1; j++)
                {
                    arr2[i][j]=sc.nextInt();
                }
            }
            if(r != r1 || c != c1) {
                System.out.println("Matrix addition not possible!");
                return;
            }
            int[][] arr3 = new int[r][c];
            System.out.println("Matrix Addition is : ");
            for(int i =0; i < r; i++)
            {
                for(int j =0; j<c; j++)
                {
                    arr3[i][j] = arr1[i][j]+arr2[i][j];
                    System.out.print(arr3[i][j]+" ");
                }
                System.out.println();
            }

        }
}
